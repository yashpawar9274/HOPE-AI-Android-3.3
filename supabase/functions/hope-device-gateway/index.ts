import {
  corsHeaders,
  jsonResponse,
  memoryDatabaseClient,
  readJsonObject,
  verifiedUser,
} from "../_shared/auth.ts";
import {
  issueDeviceSession,
  type VerifiedDevice,
  verifiedDevice,
} from "../_shared/device_auth.ts";
import {
  type DevicePlatform,
  isUuid,
  normalizePairingCode,
  parsePermissionScopes,
  stableJson,
  validateDeviceAction,
  validateDisplayName,
} from "./policy.ts";

const DEVICE_CHALLENGE_LIFETIME_MS = 5 * 60 * 1000;
const COMMAND_LIFETIME_MS = 10 * 60 * 1000;
const MAX_ACTIVE_COMMANDS_PER_DEVICE = 100;
const ANDROID_SCOPES = ["COMMAND_RECEIVE", "TASK_SYNC"];
const encoder = new TextEncoder();

function isObject(value: unknown): value is Record<string, unknown> {
  return typeof value === "object" && value !== null && !Array.isArray(value);
}

type DeviceCommandRow = {
  command_id: string;
  source_device_id: string;
  idempotency_key: string;
  created_at: string;
  action: Record<string, unknown>;
  expires_at: string;
};

type DeviceListRow = {
  device_id: string;
  display_name: string;
  platform: DevicePlatform;
  permission_scopes: string[];
  created_at: string;
  last_seen_at: string | null;
  revoked_at: string | null;
};

function parseDeviceCommandRows(value: unknown): DeviceCommandRow[] | null {
  if (!Array.isArray(value)) return null;
  const rows: DeviceCommandRow[] = [];
  for (const item of value) {
    if (
      !isObject(item) ||
      typeof item.command_id !== "string" ||
      typeof item.source_device_id !== "string" ||
      typeof item.idempotency_key !== "string" ||
      typeof item.created_at !== "string" ||
      !isObject(item.action) ||
      typeof item.expires_at !== "string"
    ) return null;
    rows.push({
      command_id: item.command_id,
      source_device_id: item.source_device_id,
      idempotency_key: item.idempotency_key,
      created_at: item.created_at,
      action: item.action,
      expires_at: item.expires_at,
    });
  }
  return rows;
}

function randomPairingCode(): string {
  const alphabet = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
  const random = crypto.getRandomValues(new Uint8Array(10));
  return Array.from(random, (value) => alphabet[value & 31]).join("");
}

function randomSecret(): string {
  const random = crypto.getRandomValues(new Uint8Array(32));
  let binary = "";
  for (const byte of random) binary += String.fromCharCode(byte);
  return btoa(binary).replace(/\+/g, "-").replace(/\//g, "_").replace(
    /=+$/g,
    "",
  );
}

async function sha256Hex(value: string): Promise<string> {
  const digest = await crypto.subtle.digest("SHA-256", encoder.encode(value));
  return Array.from(
    new Uint8Array(digest),
    (byte) => byte.toString(16).padStart(2, "0"),
  ).join("");
}

function errorMessage(error: unknown): string {
  return error instanceof Error ? error.message : "unknown_error";
}

function parseDevicePlatform(value: unknown): DevicePlatform | null {
  return value === "ANDROID" || value === "WINDOWS" ? value : null;
}

async function createPairingChallenge(
  payload: Record<string, unknown>,
): Promise<Response> {
  const platform = parseDevicePlatform(payload.platform);
  const displayName = typeof payload.displayName === "string"
    ? payload.displayName.trim()
    : "";
  if (platform !== "WINDOWS" || !validateDisplayName(displayName)) {
    return jsonResponse(
      { error: "A valid Windows device name is required." },
      400,
    );
  }

  const database = memoryDatabaseClient();
  for (let attempt = 0; attempt < 3; attempt++) {
    const code = randomPairingCode();
    const claimSecret = randomSecret();
    const expiresAt = new Date(Date.now() + DEVICE_CHALLENGE_LIFETIME_MS)
      .toISOString();
    const { data: challenge, error } = await database
      .from("hope_device_pairing_challenges")
      .insert({
        code_hash: await sha256Hex(code),
        claim_secret_hash: await sha256Hex(claimSecret),
        display_name: displayName,
        platform,
        expires_at: expiresAt,
      })
      .select("challenge_id,expires_at")
      .single();
    if (!error && challenge) {
      return jsonResponse({
        challengeId: challenge.challenge_id,
        code,
        claimSecret,
        expiresAt: challenge.expires_at,
      }, 201);
    }
    if (!error?.code?.startsWith("23")) {
      console.error("device_pairing_challenge_create_failed", {
        code: error?.code,
      });
      return jsonResponse(
        { error: "A pairing request could not be created." },
        502,
      );
    }
  }
  return jsonResponse({
    error: "A unique pairing request could not be created. Retry once.",
  }, 503);
}

async function approvePairing(
  userId: string,
  payload: Record<string, unknown>,
): Promise<Response> {
  const code = normalizePairingCode(payload.code);
  const scopes = parsePermissionScopes(payload.permissionScopes);
  if (!code || !scopes) {
    return jsonResponse({
      error: "Pairing code or permission selection is invalid.",
    }, 400);
  }

  const { data, error } = await memoryDatabaseClient().rpc(
    "approve_hope_device_pairing",
    {
      requested_code_hash: await sha256Hex(code),
      owner_user_id: userId,
      granted_scopes: scopes,
    },
  );
  if (error) {
    if (error.message.includes("pairing_rate_limited")) {
      return jsonResponse({
        error: "Too many pairing attempts. Wait one minute and try again.",
      }, 429);
    }
    if (error.message.includes("pairing_unavailable")) {
      return jsonResponse({
        error: "That pairing request is invalid, expired, or already approved.",
      }, 404);
    }
    console.error("device_pairing_approval_failed", { code: error.code });
    return jsonResponse(
      { error: "The pairing request could not be approved." },
      502,
    );
  }

  const device = Array.isArray(data) ? data[0] : null;
  if (!isObject(device) || typeof device.approved_device_id !== "string") {
    return jsonResponse({
      error: "The pairing service returned an invalid approval result.",
    }, 502);
  }
  return jsonResponse({
    deviceId: device.approved_device_id,
    platform: device.approved_platform,
  });
}

async function pairingStatus(
  payload: Record<string, unknown>,
): Promise<Response> {
  const secret = payload.claimSecret;
  if (typeof secret !== "string" || !/^[A-Za-z0-9_-]{40,64}$/.test(secret)) {
    return jsonResponse({ error: "Pairing claim secret is invalid." }, 400);
  }
  const { data, error } = await memoryDatabaseClient()
    .from("hope_device_pairing_challenges")
    .select("challenge_id,expires_at,approved_user_id,approved_device_id")
    .eq("claim_secret_hash", await sha256Hex(secret))
    .maybeSingle();
  if (error) {
    return jsonResponse({ error: "Pairing status could not be checked." }, 502);
  }
  if (!data) {
    return jsonResponse({ error: "Pairing request was not found." }, 404);
  }
  if (!data.approved_device_id && Date.parse(data.expires_at) <= Date.now()) {
    return jsonResponse({
      error: "Pairing request expired. Start a new pairing request.",
    }, 410);
  }
  return jsonResponse({
    approved: Boolean(data.approved_device_id),
    deviceId: data.approved_device_id ?? null,
    expiresAt: data.expires_at,
  });
}

async function refreshDeviceSession(
  payload: Record<string, unknown>,
): Promise<Response> {
  const secret = payload.claimSecret;
  if (typeof secret !== "string" || !/^[A-Za-z0-9_-]{40,64}$/.test(secret)) {
    return jsonResponse({ error: "Device credential is invalid." }, 400);
  }
  const database = memoryDatabaseClient();
  const { data: pairing, error: pairingError } = await database
    .from("hope_device_pairing_challenges")
    .select("approved_user_id,approved_device_id")
    .eq("claim_secret_hash", await sha256Hex(secret))
    .maybeSingle();
  if (pairingError) {
    return jsonResponse(
      { error: "Device credential could not be checked." },
      502,
    );
  }
  if (!pairing?.approved_user_id || !pairing.approved_device_id) {
    return jsonResponse(
      { error: "Device pairing has not been approved." },
      403,
    );
  }

  const { data: device, error: deviceError } = await database
    .from("hope_devices")
    .select("device_id,user_id,token_version,permission_scopes,revoked_at")
    .eq("user_id", pairing.approved_user_id)
    .eq("device_id", pairing.approved_device_id)
    .is("revoked_at", null)
    .maybeSingle();
  if (deviceError) {
    return jsonResponse(
      { error: "Device authorization could not be checked." },
      502,
    );
  }
  if (!device) {
    return jsonResponse({ error: "This device has been revoked." }, 403);
  }

  const token = await issueDeviceSession(
    device.user_id,
    device.device_id,
    device.token_version,
  );
  return jsonResponse({
    accessToken: token,
    expiresInSeconds: 15 * 60,
    deviceId: device.device_id,
    userId: device.user_id,
    permissionScopes: device.permission_scopes,
  });
}

async function registerAndroidDevice(
  userId: string,
  payload: Record<string, unknown>,
): Promise<Response> {
  const deviceId = payload.deviceId;
  const displayName = typeof payload.displayName === "string"
    ? payload.displayName.trim()
    : "";
  if (!isUuid(deviceId) || !validateDisplayName(displayName)) {
    return jsonResponse({ error: "Android device identity is invalid." }, 400);
  }

  const database = memoryDatabaseClient();
  const { data: existing, error: existingError } = await database
    .from("hope_devices")
    .select("user_id,platform,revoked_at,token_version")
    .eq("device_id", deviceId)
    .maybeSingle();
  if (existingError) {
    return jsonResponse(
      { error: "Device registration could not be checked." },
      502,
    );
  }
  if (
    existing && (existing.user_id !== userId || existing.platform !== "ANDROID")
  ) {
    return jsonResponse({
      error: "This device identity belongs to another account or platform.",
    }, 409);
  }

  const { error } = await database.from("hope_devices").upsert({
    user_id: userId,
    device_id: deviceId,
    display_name: displayName,
    platform: "ANDROID",
    permission_scopes: ANDROID_SCOPES,
    token_version: existing ? existing.token_version + 1 : 1,
    last_seen_at: new Date().toISOString(),
    revoked_at: null,
  }, { onConflict: "device_id" });
  if (error) {
    return jsonResponse(
      { error: "Android device could not be registered." },
      502,
    );
  }

  const { error: auditError } = await database.from("hope_device_audit_events")
    .insert({
      user_id: userId,
      device_id: deviceId,
      event_type: "device.android_registered",
      details: { displayName },
    });
  if (auditError) {
    return jsonResponse({
      error:
        "Android device was registered, but its audit record could not be written.",
    }, 502);
  }
  return jsonResponse({ deviceId, registered: true });
}

async function listDevices(userId: string): Promise<Response> {
  const { data, error } = await memoryDatabaseClient()
    .from("hope_devices")
    .select(
      "device_id,display_name,platform,permission_scopes,created_at,last_seen_at,revoked_at",
    )
    .eq("user_id", userId)
    .order("created_at", { ascending: true })
    .limit(50);
  if (error) {
    return jsonResponse({ error: "Paired devices could not be loaded." }, 502);
  }
  const now = Date.now();
  const devices = (data ?? []) as DeviceListRow[];
  return jsonResponse({
    devices: devices.map((device) => ({
      deviceId: device.device_id,
      displayName: device.display_name,
      platform: device.platform,
      permissionScopes: device.permission_scopes,
      createdAt: device.created_at,
      lastSeenAt: device.last_seen_at,
      revokedAt: device.revoked_at,
      presence: device.revoked_at
        ? "REVOKED"
        : device.last_seen_at && now - Date.parse(device.last_seen_at) < 120_000
        ? "ONLINE"
        : "OFFLINE",
    })),
  });
}

async function revokeDevice(
  userId: string,
  payload: Record<string, unknown>,
): Promise<Response> {
  if (!isUuid(payload.deviceId)) {
    return jsonResponse({ error: "Device ID is invalid." }, 400);
  }
  const { data, error } = await memoryDatabaseClient().rpc(
    "revoke_hope_device",
    {
      owner_user_id: userId,
      target_device_id: payload.deviceId,
    },
  );
  if (error) {
    return jsonResponse({ error: "Device could not be revoked safely." }, 502);
  }
  if (data !== true) {
    return jsonResponse({ error: "Active device was not found." }, 404);
  }
  return jsonResponse({ revoked: true });
}

async function requireDevice(
  request: Request,
  requiredScope: string,
): Promise<
  { device: VerifiedDevice; error?: never } | {
    error: Response;
    device?: never;
  }
> {
  const device = await verifiedDevice(request);
  if (!device) {
    return {
      error: jsonResponse({ error: "Valid device session required." }, 401),
    };
  }
  if (!device.permissionScopes.includes(requiredScope)) {
    return {
      error: jsonResponse({
        error: "This device is not authorized for that operation.",
      }, 403),
    };
  }
  return { device };
}

async function heartbeat(device: VerifiedDevice): Promise<Response> {
  const { error } = await memoryDatabaseClient()
    .from("hope_devices")
    .update({ last_seen_at: new Date().toISOString() })
    .eq("user_id", device.userId)
    .eq("device_id", device.deviceId)
    .is("revoked_at", null);
  if (error) {
    return jsonResponse(
      { error: "Device presence could not be updated." },
      502,
    );
  }
  return jsonResponse({ alive: true, serverTime: new Date().toISOString() });
}

async function createCommand(
  device: VerifiedDevice,
  payload: Record<string, unknown>,
): Promise<Response> {
  if (!isUuid(payload.destinationDeviceId) || !isUuid(payload.idempotencyKey)) {
    return jsonResponse(
      { error: "Destination or idempotency key is invalid." },
      400,
    );
  }
  const database = memoryDatabaseClient();
  const { data: source, error: sourceError } = await database
    .from("hope_devices")
    .select("platform,revoked_at,permission_scopes")
    .eq("user_id", device.userId)
    .eq("device_id", device.deviceId)
    .maybeSingle();
  if (sourceError) {
    return jsonResponse({ error: "Source device could not be checked." }, 502);
  }
  if (
    !source || source.revoked_at ||
    !source.permission_scopes.includes("COMMAND_SEND")
  ) {
    return jsonResponse({ error: "Source device cannot send commands." }, 403);
  }

  const { data: destination, error: destinationError } = await database
    .from("hope_devices")
    .select("platform,revoked_at,permission_scopes")
    .eq("user_id", device.userId)
    .eq("device_id", payload.destinationDeviceId)
    .maybeSingle();
  if (destinationError) {
    return jsonResponse(
      { error: "Destination device could not be checked." },
      502,
    );
  }
  if (
    !destination || destination.revoked_at ||
    !destination.permission_scopes.includes("COMMAND_RECEIVE")
  ) {
    return jsonResponse(
      { error: "Destination is unavailable for commands." },
      404,
    );
  }

  const now = Date.now();
  const action = validateDeviceAction(
    payload.action,
    destination.platform,
    now,
  );
  if (!action) {
    return jsonResponse({
      error: "Command action or arguments are unsupported.",
    }, 400);
  }

  const { count, error: countError } = await database.from(
    "hope_device_commands",
  )
    .select("command_id", { count: "exact", head: true })
    .eq("user_id", device.userId)
    .eq("source_device_id", device.deviceId)
    .in("status", ["QUEUED", "ACKNOWLEDGED", "RUNNING"])
    .gt("expires_at", new Date(now).toISOString());
  if (countError) {
    return jsonResponse(
      { error: "Command capacity could not be checked." },
      502,
    );
  }
  if ((count ?? 0) >= MAX_ACTIVE_COMMANDS_PER_DEVICE) {
    return jsonResponse({
      error: "Too many active commands. Retry after they finish.",
    }, 429);
  }

  const expiresAt = new Date(now + COMMAND_LIFETIME_MS).toISOString();
  const { data: command, error: insertError } = await database
    .from("hope_device_commands")
    .insert({
      user_id: device.userId,
      source_device_id: device.deviceId,
      destination_device_id: payload.destinationDeviceId,
      idempotency_key: payload.idempotencyKey,
      action,
      expires_at: expiresAt,
    })
    .select("command_id,created_at,expires_at,status")
    .single();
  if (insertError) {
    const { data: duplicate, error: duplicateError } = await database
      .from("hope_device_commands")
      .select(
        "command_id,destination_device_id,idempotency_key,action,created_at,expires_at,status",
      )
      .eq("user_id", device.userId)
      .eq("source_device_id", device.deviceId)
      .eq("idempotency_key", payload.idempotencyKey)
      .maybeSingle();
    if (duplicateError) {
      return jsonResponse({
        error: "Command idempotency could not be checked.",
      }, 502);
    }
    if (
      !duplicate ||
      duplicate.destination_device_id !== payload.destinationDeviceId ||
      stableJson(duplicate.action) !== stableJson(action)
    ) {
      return jsonResponse({
        error: "Command could not be queued with that idempotency key.",
      }, 409);
    }
    return jsonResponse({
      commandId: duplicate.command_id,
      createdAt: duplicate.created_at,
      expiresAt: duplicate.expires_at,
      status: duplicate.status,
      replayed: true,
    });
  }
  if (!command) {
    return jsonResponse({ error: "Command could not be queued." }, 502);
  }

  await database.from("hope_device_audit_events").insert({
    user_id: device.userId,
    device_id: device.deviceId,
    command_id: command.command_id,
    event_type: "command.queued",
    details: {
      destinationDeviceId: payload.destinationDeviceId,
      actionType: action.type,
    },
  });
  return jsonResponse({
    commandId: command.command_id,
    createdAt: command.created_at,
    expiresAt: command.expires_at,
    status: command.status,
    replayed: false,
  }, 201);
}

async function pollCommands(device: VerifiedDevice): Promise<Response> {
  if (!device.permissionScopes.includes("COMMAND_RECEIVE")) {
    return jsonResponse({
      error: "This device is not authorized to receive commands.",
    }, 403);
  }
  const { data, error } = await memoryDatabaseClient().rpc(
    "claim_hope_device_commands",
    {
      owner_user_id: device.userId,
      receiver_device_id: device.deviceId,
      max_results: 10,
    },
  );
  if (error) {
    return jsonResponse(
      { error: "Pending commands could not be loaded." },
      502,
    );
  }
  const commands = parseDeviceCommandRows(data);
  if (!commands) {
    return jsonResponse({ error: "Command queue returned invalid data." }, 502);
  }
  return jsonResponse({
    commands: commands.map((command) => ({
      commandId: command.command_id,
      sourceDeviceId: command.source_device_id,
      idempotencyKey: command.idempotency_key,
      createdAt: command.created_at,
      action: command.action,
      expiresAt: command.expires_at,
      status: "ACKNOWLEDGED",
    })),
  });
}

async function pollAndroidCommands(
  userId: string,
  payload: Record<string, unknown>,
): Promise<Response> {
  if (!isUuid(payload.deviceId)) {
    return jsonResponse({ error: "Android device ID is invalid." }, 400);
  }
  const database = memoryDatabaseClient();
  const { data: device, error } = await database
    .from("hope_devices")
    .select("device_id,permission_scopes,revoked_at,platform")
    .eq("user_id", userId)
    .eq("device_id", payload.deviceId)
    .maybeSingle();
  if (error) {
    return jsonResponse({ error: "Android device could not be checked." }, 502);
  }
  if (
    !device || device.platform !== "ANDROID" || device.revoked_at ||
    !device.permission_scopes.includes("COMMAND_RECEIVE")
  ) {
    return jsonResponse({
      error: "Android device is not registered for command delivery.",
    }, 403);
  }
  const result = await database.rpc("claim_hope_device_commands", {
    owner_user_id: userId,
    receiver_device_id: device.device_id,
    max_results: 10,
  });
  if (result.error) {
    return jsonResponse(
      { error: "Pending commands could not be loaded." },
      502,
    );
  }
  const commands = parseDeviceCommandRows(result.data);
  if (!commands) {
    return jsonResponse({ error: "Command queue returned invalid data." }, 502);
  }
  return jsonResponse({
    commands: commands.map((command) => ({
      commandId: command.command_id,
      sourceDeviceId: command.source_device_id,
      idempotencyKey: command.idempotency_key,
      createdAt: command.created_at,
      action: command.action,
      expiresAt: command.expires_at,
      status: "ACKNOWLEDGED",
    })),
  });
}

async function completeAndroidCommand(
  userId: string,
  payload: Record<string, unknown>,
): Promise<Response> {
  if (!isUuid(payload.deviceId)) {
    return jsonResponse({ error: "Android device ID is invalid." }, 400);
  }
  const { data: device, error } = await memoryDatabaseClient()
    .from("hope_devices")
    .select("platform,revoked_at")
    .eq("user_id", userId)
    .eq("device_id", payload.deviceId)
    .maybeSingle();
  if (error) {
    return jsonResponse({ error: "Android device could not be checked." }, 502);
  }
  if (!device || device.platform !== "ANDROID" || device.revoked_at) {
    return jsonResponse({ error: "Active Android device was not found." }, 403);
  }
  return await completeCommand(userId, payload.deviceId, payload);
}

async function completeCommand(
  userId: string,
  deviceId: string,
  payload: Record<string, unknown>,
): Promise<Response> {
  if (
    !isUuid(payload.commandId) || !isObject(payload.result) ||
    typeof payload.status !== "string"
  ) return jsonResponse({ error: "Command result envelope is invalid." }, 400);

  const status = payload.status;
  const result = payload.result;
  if (
    status === "VERIFIED" && (
      result.verified !== true ||
      typeof result.detailCode !== "string" ||
      result.detailCode.length < 1 ||
      !Number.isSafeInteger(result.completedAtEpochMillis) ||
      Number(result.completedAtEpochMillis) <= 0
    )
  ) {
    return jsonResponse({
      error: "Verified results require timestamped verification evidence.",
    }, 400);
  }
  if (status !== "VERIFIED" && result.verified !== false) {
    return jsonResponse({
      error: "Unsuccessful results must explicitly report verified=false.",
    }, 400);
  }

  const { data, error } = await memoryDatabaseClient().rpc(
    "complete_hope_device_command",
    {
      owner_user_id: userId,
      receiver_device_id: deviceId,
      target_command_id: payload.commandId,
      final_status: status,
      final_result: result,
    },
  );
  if (error) {
    if (error.message.includes("command_not_found")) {
      return jsonResponse(
        { error: "Command was not found for this device." },
        404,
      );
    }
    if (error.message.includes("command_not_executable")) {
      return jsonResponse({
        error: "Command is already complete or was not acknowledged.",
      }, 409);
    }
    if (error.message.includes("verification_evidence_missing")) {
      return jsonResponse(
        { error: "Verified result evidence is incomplete." },
        400,
      );
    }
    return jsonResponse(
      { error: "Command result could not be recorded." },
      502,
    );
  }
  return jsonResponse({
    recorded: data === true,
    status: data === true ? status : "EXPIRED",
  });
}

async function handleDeviceGatewayRequest(request: Request): Promise<Response> {
  if (request.method === "OPTIONS") {
    return new Response("ok", { headers: corsHeaders });
  }
  if (request.method !== "POST") {
    return jsonResponse({ error: "Method not allowed." }, 405);
  }

  try {
    const payload = await readJsonObject(request, 32_000);
    if (!payload || typeof payload.operation !== "string") {
      return jsonResponse({ error: "Invalid or oversized JSON request." }, 400);
    }

    if (payload.operation === "create_pairing_challenge") {
      return await createPairingChallenge(payload);
    }

    if (payload.operation === "pairing_status") {
      return await pairingStatus(payload);
    }
    if (payload.operation === "refresh_device_session") {
      return await refreshDeviceSession(payload);
    }

    const user = await verifiedUser(request);
    if (user) {
      switch (payload.operation) {
        case "approve_pairing":
          return await approvePairing(user.id, payload);
        case "register_android_device":
          return await registerAndroidDevice(user.id, payload);
        case "list_devices":
          return await listDevices(user.id);
        case "revoke_device":
          return await revokeDevice(user.id, payload);
        case "poll_android_commands":
          return await pollAndroidCommands(user.id, payload);
        case "complete_android_command":
          return await completeAndroidCommand(user.id, payload);
        default:
          break;
      }
    }

    const device = await verifiedDevice(request);
    if (device) {
      switch (payload.operation) {
        case "heartbeat":
          return await heartbeat(device);
        case "list_devices":
          if (!device.permissionScopes.includes("COMMAND_SEND")) {
            return jsonResponse({
              error: "This device is not authorized to list paired devices.",
            }, 403);
          }
          return await listDevices(device.userId);
        case "create_command": {
          if (!device.permissionScopes.includes("COMMAND_SEND")) {
            return jsonResponse({
              error: "This device is not authorized to send commands.",
            }, 403);
          }
          return await createCommand(device, payload);
        }
        case "poll_commands":
          return await pollCommands(device);
        case "complete_command":
          return await completeCommand(device.userId, device.deviceId, payload);
        default:
          break;
      }
    }

    return jsonResponse({
      error: "Authentication or operation is not authorized.",
    }, 401);
  } catch (error) {
    console.error("hope_device_gateway_request_failed", {
      message: errorMessage(error),
    });
    return jsonResponse({
      error: "The device service could not complete this request.",
    }, 500);
  }
}

(globalThis as typeof globalThis & {
  Deno: { serve(handler: typeof handleDeviceGatewayRequest): void };
}).Deno.serve(handleDeviceGatewayRequest);
