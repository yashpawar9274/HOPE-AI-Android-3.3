import { jsonResponse, memoryDatabaseClient, verifiedUser } from "../_shared/auth.ts";
import {
  canSendApprovedBusinessDraft,
  constantTimeStringEqual,
  extractInboundMessages,
  verifyMetaSignature,
} from "./policy.ts";

const deno = (globalThis as typeof globalThis & {
  Deno: {
    serve: (handler: (request: Request) => Promise<Response>) => void;
    env: { get: (name: string) => string | undefined };
  };
}).Deno;

const MAX_WEBHOOK_BYTES = 1_000_000;

function textResponse(text: string, status = 200): Response {
  return new Response(text, { status, headers: { "Content-Type": "text/plain; charset=utf-8" } });
}

async function readBoundedBody(request: Request, maximumBytes: number): Promise<Uint8Array | null> {
  const contentLength = request.headers.get("Content-Length");
  if (contentLength && /^\d+$/.test(contentLength) && Number(contentLength) > maximumBytes) {
    return null;
  }
  if (!request.body) return new Uint8Array();
  const reader = request.body.getReader();
  const chunks: Uint8Array[] = [];
  let totalBytes = 0;
  while (true) {
    const { done, value } = await reader.read();
    if (done) break;
    totalBytes += value.byteLength;
    if (totalBytes > maximumBytes) {
      await reader.cancel();
      return null;
    }
    chunks.push(value);
  }
  const body = new Uint8Array(totalBytes);
  let offset = 0;
  for (const chunk of chunks) {
    body.set(chunk, offset);
    offset += chunk.byteLength;
  }
  return body;
}

function isUuid(value: unknown): value is string {
  return typeof value === "string" &&
    /^[0-9a-f]{8}-[0-9a-f]{4}-[1-8][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$/i.test(value);
}

async function markDraftFailed(
  database: ReturnType<typeof memoryDatabaseClient>,
  userId: string,
  draftId: string,
): Promise<boolean> {
  try {
    const { error } = await database.from("hope_reply_drafts")
      .update({ draft_state: "failed" })
      .eq("id", draftId)
      .eq("user_id", userId)
      .eq("draft_state", "sending");
    if (error) console.error("meta_send_failure_status_update_failed");
    return !error;
  } catch {
    console.error("meta_send_failure_status_update_failed");
    return false;
  }
}

async function handleVerification(request: Request): Promise<Response> {
  const mode = new URL(request.url).searchParams.get("hub.mode");
  const token = new URL(request.url).searchParams.get("hub.verify_token");
  const challenge = new URL(request.url).searchParams.get("hub.challenge");
  const expected = deno.env.get("META_WEBHOOK_VERIFY_TOKEN");
  if (!expected || !challenge) return textResponse("Webhook verification is not configured.", 503);
  if (mode !== "subscribe" || !token || !constantTimeStringEqual(token, expected) || challenge.length > 256) {
    return textResponse("Webhook verification failed.", 403);
  }
  return textResponse(challenge);
}

async function ingestWebhook(request: Request): Promise<Response> {
  const appSecret = deno.env.get("META_APP_SECRET");
  if (!appSecret) return jsonResponse({ error: "WhatsApp webhook is not configured." }, 503);

  let rawBody: Uint8Array | null;
  try {
    rawBody = await readBoundedBody(request, MAX_WEBHOOK_BYTES);
  } catch {
    return jsonResponse({ error: "Webhook payload could not be read." }, 400);
  }
  if (!rawBody) {
    return jsonResponse({ error: "Webhook payload is empty or too large." }, 413);
  }
  if (rawBody.length === 0) return jsonResponse({ error: "Webhook payload is empty or too large." }, 413);
  if (!await verifyMetaSignature(rawBody, request.headers.get("X-Hub-Signature-256"), appSecret)) {
    return jsonResponse({ error: "Webhook signature is invalid." }, 401);
  }

  let payload: unknown;
  try {
    payload = JSON.parse(new TextDecoder("utf-8", { fatal: true }).decode(rawBody));
  } catch {
    return jsonResponse({ error: "Webhook JSON is invalid." }, 400);
  }
  const messages = extractInboundMessages(payload);
  if (!messages) return jsonResponse({ error: "Webhook envelope is invalid." }, 400);
  if (messages.length === 0) return jsonResponse({ accepted: true, stored: 0 });

  try {
    const database = memoryDatabaseClient();
    const profileCache = new Map<string, { id: string; user_id: string } | null>();
    let stored = 0;
    for (const message of messages) {
      let profile = profileCache.get(message.phoneNumberId);
      if (profile === undefined) {
        const { data, error } = await database
          .from("hope_business_profiles")
          .select("id,user_id")
          .eq("meta_phone_number_id", message.phoneNumberId)
          .maybeSingle();
        if (error) {
          console.error("meta_profile_lookup_failed");
          return jsonResponse({ error: "Business connection could not be checked." }, 502);
        }
        profile = data;
        profileCache.set(message.phoneNumberId, profile);
      }
      if (!profile) continue;

      const { data, error } = await database
        .from("hope_business_messages")
        .upsert({
          user_id: profile.user_id,
          business_profile_id: profile.id,
          provider_message_id: message.providerMessageId,
          sender_business_scoped_id: message.senderId,
          message_type: message.messageType,
          message_text: message.messageText,
          provider_status: "received",
          received_at: message.receivedAt,
        }, {
          onConflict: "user_id,business_profile_id,provider_message_id",
          ignoreDuplicates: true,
        })
        .select("id");
      if (error) {
        console.error("meta_message_ingest_failed", { messageType: message.messageType });
        return jsonResponse({ error: "Business message could not be stored." }, 502);
      }
      stored += data?.length ?? 0;
    }
    return jsonResponse({ accepted: true, stored });
  } catch (error) {
    console.error("meta_webhook_unavailable", { error: error instanceof Error ? error.name : "unknown" });
    return jsonResponse({ error: "WhatsApp webhook processing is unavailable." }, 503);
  }
}

async function sendApprovedReply(request: Request): Promise<Response> {
  let user: Awaited<ReturnType<typeof verifiedUser>>;
  try {
    user = await verifiedUser(request);
  } catch (error) {
    console.error("meta_send_auth_unavailable", { error: error instanceof Error ? error.name : "unknown" });
    return jsonResponse({ error: "Account authentication could not be verified." }, 503);
  }
  if (!user) return jsonResponse({ error: "Authentication required." }, 401);
  let rawPayload: Uint8Array | null;
  try {
    rawPayload = await readBoundedBody(request, 4_096);
  } catch {
    return jsonResponse({ error: "Request payload could not be read." }, 400);
  }
  if (!rawPayload) return jsonResponse({ error: "Request payload is too large." }, 413);
  let payload: unknown;
  try {
    payload = JSON.parse(new TextDecoder("utf-8", { fatal: true }).decode(rawPayload));
  } catch {
    return jsonResponse({ error: "Invalid JSON request." }, 400);
  }
  if (!payload || typeof payload !== "object" || Array.isArray(payload)) {
    return jsonResponse({ error: "Invalid JSON request." }, 400);
  }
  const draftId = (payload as Record<string, unknown>).draftId;
  if (!isUuid(draftId)) return jsonResponse({ error: "A valid reply draft ID is required." }, 400);

  const accessToken = deno.env.get("META_ACCESS_TOKEN");
  const graphVersion = deno.env.get("META_GRAPH_API_VERSION");
  if (!accessToken || !graphVersion || !/^v\d{1,3}\.\d{1,2}$/.test(graphVersion)) {
    return jsonResponse({ error: "WhatsApp sending is not configured." }, 503);
  }
  try {
    const database = memoryDatabaseClient();
    const { data: draft, error: draftError } = await database
      .from("hope_reply_drafts")
      .select("id,mode,draft_state,approval_required,draft_text,business_profile_id,business_message_id")
      .eq("id", draftId)
      .eq("user_id", user.id)
      .maybeSingle();
    if (draftError) return jsonResponse({ error: "Reply approval could not be checked." }, 502);
    if (!draft || !canSendApprovedBusinessDraft(draft)) {
      return jsonResponse({ error: "Only an explicitly approved, linked business draft can be sent." }, 409);
    }

    const [{ data: profile, error: profileError }, { data: message, error: messageError }] =
      await Promise.all([
        database.from("hope_business_profiles")
          .select("meta_phone_number_id")
          .eq("id", draft.business_profile_id)
          .eq("user_id", user.id)
          .maybeSingle(),
        database.from("hope_business_messages")
          .select("sender_business_scoped_id")
          .eq("id", draft.business_message_id)
          .eq("business_profile_id", draft.business_profile_id)
          .eq("user_id", user.id)
          .maybeSingle(),
      ]);
    if (profileError || messageError) {
      return jsonResponse({ error: "Business recipient could not be verified." }, 502);
    }
    if (!profile?.meta_phone_number_id || !message?.sender_business_scoped_id) {
      return jsonResponse({ error: "Business connection or recipient is unavailable." }, 409);
    }

    const { data: claimed, error: claimError } = await database
      .from("hope_reply_drafts")
      .update({ draft_state: "sending" })
      .eq("id", draft.id)
      .eq("user_id", user.id)
      .eq("draft_state", "approved")
      .eq("approval_required", true)
      .eq("draft_text", draft.draft_text)
      .eq("business_profile_id", draft.business_profile_id)
      .eq("business_message_id", draft.business_message_id)
      .select("id")
      .maybeSingle();
    if (claimError) return jsonResponse({ error: "Reply draft could not be claimed safely." }, 502);
    if (!claimed) return jsonResponse({ error: "Reply draft is already being sent or is no longer approved." }, 409);

    let providerResponse: Response;
    try {
      providerResponse = await fetch(
        `https://graph.facebook.com/${graphVersion}/${profile.meta_phone_number_id}/messages`,
        {
          method: "POST",
          headers: {
            "Authorization": `Bearer ${accessToken}`,
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            messaging_product: "whatsapp",
            recipient_type: "individual",
            to: message.sender_business_scoped_id,
            type: "text",
            text: { preview_url: false, body: draft.draft_text },
          }),
          signal: AbortSignal.timeout(12_000),
        },
      );
    } catch (error) {
      const stateUpdated = await markDraftFailed(database, user.id, draft.id);
      console.error("meta_send_request_failed", { error: error instanceof Error ? error.name : "unknown" });
      return jsonResponse({
        error: stateUpdated
          ? "WhatsApp did not confirm the send; this draft will not be retried automatically."
          : "WhatsApp did not confirm the send, and the draft status needs operator review.",
      }, 502);
    }

    if (!providerResponse.ok) {
      const stateUpdated = await markDraftFailed(database, user.id, draft.id);
      console.error("meta_send_rejected", { status: providerResponse.status });
      return jsonResponse({
        error: stateUpdated
          ? "WhatsApp rejected the approved message; this draft will not be retried automatically."
          : "WhatsApp rejected the message, but the draft status needs operator review.",
      }, 502);
    }

    const { error: sentError } = await database.from("hope_reply_drafts")
      .update({ draft_state: "sent", sent_at: new Date().toISOString() })
      .eq("id", draft.id)
      .eq("user_id", user.id)
      .eq("draft_state", "sending");
    if (sentError) {
      console.error("meta_send_status_update_failed");
      return jsonResponse({ error: "WhatsApp accepted the message, but HOPE could not record its status." }, 502);
    }
    return jsonResponse({ sent: true });
  } catch (error) {
    console.error("meta_send_unavailable", { error: error instanceof Error ? error.name : "unknown" });
    return jsonResponse({ error: "WhatsApp sending is unavailable." }, 503);
  }
}

deno.serve(async (request: Request): Promise<Response> => {
  if (request.method === "GET") return await handleVerification(request);
  if (request.method === "POST" && new URL(request.url).searchParams.get("operation") === "send_approved_reply") {
    return await sendApprovedReply(request);
  }
  if (request.method === "POST") return await ingestWebhook(request);
  return jsonResponse({ error: "Method not allowed." }, 405);
});
