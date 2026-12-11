export type InboundWhatsAppMessage = {
  phoneNumberId: string;
  providerMessageId: string;
  senderId: string;
  senderDisplayName: string | null;
  messageType: string;
  messageText: string | null;
  receivedAt: string;
};

function isObject(value: unknown): value is Record<string, unknown> {
  return typeof value === "object" && value !== null && !Array.isArray(value);
}

function boundedString(value: unknown, maximum: number): string | null {
  if (typeof value !== "string") return null;
  const cleaned = value.replace(/[\u0000-\u0008\u000b\u000c\u000e-\u001f\u007f]/g, "").trim();
  return cleaned.length > 0 && cleaned.length <= maximum ? cleaned : null;
}

export function constantTimeStringEqual(first: string, second: string): boolean {
  const firstBytes = new TextEncoder().encode(first);
  const secondBytes = new TextEncoder().encode(second);
  let difference = firstBytes.length ^ secondBytes.length;
  const maximum = Math.max(firstBytes.length, secondBytes.length);
  for (let index = 0; index < maximum; index += 1) {
    difference |= (firstBytes[index] ?? 0) ^ (secondBytes[index] ?? 0);
  }
  return difference === 0;
}

export function extractInboundMessages(payload: unknown): InboundWhatsAppMessage[] | null {
  if (!isObject(payload) || payload.object !== "whatsapp_business_account" ||
    !Array.isArray(payload.entry) || payload.entry.length > 100) return null;

  const messages: InboundWhatsAppMessage[] = [];
  for (const entry of payload.entry) {
    if (!isObject(entry) || !Array.isArray(entry.changes) || entry.changes.length > 100) return null;
    for (const change of entry.changes) {
      if (!isObject(change) || change.field !== "messages" || !isObject(change.value)) continue;
      const value = change.value;
      const metadata = isObject(value.metadata) ? value.metadata : null;
      const phoneNumberId = boundedString(metadata?.phone_number_id, 64);
      if (!phoneNumberId || !/^\d{5,64}$/.test(phoneNumberId)) continue;
      const contacts = Array.isArray(value.contacts) ? value.contacts : [];
      const names = new Map<string, string>();
      for (const contact of contacts) {
        if (!isObject(contact)) continue;
        const waId = boundedString(contact.wa_id, 32);
        const profile = isObject(contact.profile) ? contact.profile : null;
        const name = boundedString(profile?.name, 160);
        if (waId && name) names.set(waId, name);
      }
      if (!Array.isArray(value.messages) || value.messages.length > 100) continue;

      for (const message of value.messages) {
        if (!isObject(message)) continue;
        const providerMessageId = boundedString(message.id, 512);
        const senderId = boundedString(message.from, 32);
        const messageType = boundedString(message.type, 32)?.toLowerCase();
        const timestamp = typeof message.timestamp === "string" && /^\d{1,12}$/.test(message.timestamp)
          ? Number(message.timestamp)
          : NaN;
        if (!providerMessageId || !senderId || !/^\d{5,32}$/.test(senderId) ||
          !messageType || !/^[a-z0-9_]{1,32}$/.test(messageType) ||
          !Number.isSafeInteger(timestamp) || timestamp <= 0) continue;

        const textObject = isObject(message.text) ? message.text : null;
        const messageText = textObject ? boundedString(textObject.body, 10_000) : null;
        messages.push({
          phoneNumberId,
          providerMessageId,
          senderId,
          senderDisplayName: names.get(senderId) ?? null,
          messageType,
          messageText,
          receivedAt: new Date(timestamp * 1000).toISOString(),
        });
      }
    }
  }
  return messages;
}

export async function verifyMetaSignature(
  body: Uint8Array,
  signatureHeader: string | null,
  appSecret: string,
): Promise<boolean> {
  const match = /^sha256=([0-9a-f]{64})$/i.exec(signatureHeader ?? "");
  if (!match || appSecret.length === 0) return false;
  const key = await crypto.subtle.importKey(
    "raw",
    new TextEncoder().encode(appSecret),
    { name: "HMAC", hash: "SHA-256" },
    false,
    ["sign"],
  );
  const digest = new Uint8Array(await crypto.subtle.sign("HMAC", key, body));
  const expected = Array.from(digest, (byte) => byte.toString(16).padStart(2, "0")).join("");
  let difference = expected.length ^ match[1].length;
  for (let index = 0; index < expected.length; index += 1) {
    difference |= expected.charCodeAt(index) ^ match[1].toLowerCase().charCodeAt(index);
  }
  return difference === 0;
}

export function canSendApprovedBusinessDraft(draft: {
  mode: unknown;
  draft_state: unknown;
  approval_required: unknown;
  draft_text: unknown;
  business_profile_id: unknown;
  business_message_id: unknown;
}): boolean {
  return draft.mode === "business" &&
    draft.draft_state === "approved" &&
    draft.approval_required === true &&
    typeof draft.draft_text === "string" &&
    draft.draft_text.trim().length > 0 &&
    draft.draft_text.length <= 4_000 &&
    typeof draft.business_profile_id === "string" &&
    typeof draft.business_message_id === "string";
}
