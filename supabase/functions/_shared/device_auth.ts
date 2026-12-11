import { memoryDatabaseClient } from "./auth.ts";

declare const Deno: {
  env: { get(name: string): string | undefined };
};

const DEVICE_ISSUER = "hope-device-gateway";
const DEVICE_AUDIENCE = "hope-device";
const DEVICE_SESSION_SECONDS = 15 * 60;

export type VerifiedDevice = {
  userId: string;
  deviceId: string;
  permissionScopes: string[];
};

function sessionSecret(): Uint8Array {
  const secret = Deno.env.get("HOPE_DEVICE_SESSION_SECRET") ?? "";
  const encoded = new TextEncoder().encode(secret);
  if (encoded.length < 32) {
    throw new Error(
      "HOPE_DEVICE_SESSION_SECRET must contain at least 32 bytes.",
    );
  }
  return encoded;
}

function base64UrlEncode(data: Uint8Array): string {
  let binary = "";
  for (const byte of data) binary += String.fromCharCode(byte);
  return btoa(binary).replace(/=/g, "").replace(/\+/g, "-").replace(/\//g, "_");
}

function base64UrlDecode(value: string): Uint8Array {
  const base64 = value.replace(/-/g, "+").replace(/_/g, "/");
  const padded = base64.padEnd(base64.length + (4 - base64.length % 4) % 4, "=");
  const binary = atob(padded);
  return Uint8Array.from(binary, (character) => character.charCodeAt(0));
}

async function hmacSha256(secret: Uint8Array, value: string): Promise<Uint8Array> {
  const rawKey = new ArrayBuffer(secret.byteLength);
  new Uint8Array(rawKey).set(secret);
  const key = await crypto.subtle.importKey(
    "raw",
    rawKey,
    { name: "HMAC", hash: "SHA-256" },
    false,
    ["sign"],
  );
  const message = new TextEncoder().encode(value);
  const rawMessage = new ArrayBuffer(message.byteLength);
  new Uint8Array(rawMessage).set(message);
  return new Uint8Array(
    await crypto.subtle.sign("HMAC", key, rawMessage),
  );
}

function sameBytes(left: Uint8Array, right: Uint8Array): boolean {
  if (left.length !== right.length) return false;
  let difference = 0;
  for (let index = 0; index < left.length; index++) {
    difference |= left[index] ^ right[index];
  }
  return difference === 0;
}

export async function issueDeviceSession(
  userId: string,
  deviceId: string,
  tokenVersion: number,
): Promise<string> {
  const now = Math.floor(Date.now() / 1000);
  const header = base64UrlEncode(new TextEncoder().encode(JSON.stringify({
    alg: "HS256",
    typ: "JWT",
  })));
  const payload = base64UrlEncode(new TextEncoder().encode(JSON.stringify({
    iss: DEVICE_ISSUER,
    aud: DEVICE_AUDIENCE,
    sub: deviceId,
    uid: userId,
    iat: now,
    exp: now + DEVICE_SESSION_SECONDS,
    token_version: tokenVersion,
  })));
  const signingInput = `${header}.${payload}`;
  const signature = base64UrlEncode(await hmacSha256(sessionSecret(), signingInput));
  return `${signingInput}.${signature}`;
}

export async function verifiedDevice(
  request: Request,
): Promise<VerifiedDevice | null> {
  const authorization = request.headers.get("Authorization") ?? "";
  const match = /^Device\s+([^\s]+)$/i.exec(authorization);
  if (!match) return null;

  const parts = match[1].split(".");
  if (parts.length !== 3) return null;

  let claims: Record<string, unknown>;
  try {
    const headerBytes = base64UrlDecode(parts[0]);
    const header = JSON.parse(new TextDecoder().decode(headerBytes));
    if (header.alg !== "HS256" || header.typ !== "JWT") return null;

    const signingInput = `${parts[0]}.${parts[1]}`;
    const signature = base64UrlDecode(parts[2]);
    const expectedSignature = await hmacSha256(sessionSecret(), signingInput);
    if (!sameBytes(signature, expectedSignature)) return null;

    claims = JSON.parse(new TextDecoder().decode(base64UrlDecode(parts[1])));
  } catch {
    return null;
  }

  const now = Math.floor(Date.now() / 1000);
  if (
    claims.iss !== DEVICE_ISSUER ||
    claims.aud !== DEVICE_AUDIENCE ||
    typeof claims.sub !== "string" ||
    typeof claims.uid !== "string" ||
    typeof claims.iat !== "number" ||
    typeof claims.exp !== "number" ||
    typeof claims.token_version !== "number" ||
    !Number.isSafeInteger(claims.token_version) ||
    !Number.isSafeInteger(claims.iat) ||
    !Number.isSafeInteger(claims.exp) ||
    claims.iat > now ||
    claims.exp <= now
  ) return null;

  const { data: device, error } = await memoryDatabaseClient()
    .from("hope_devices")
    .select("user_id,device_id,permission_scopes,token_version,revoked_at")
    .eq("user_id", claims.uid)
    .eq("device_id", claims.sub)
    .is("revoked_at", null)
    .maybeSingle();
  if (error) {
    throw new Error("Device session authorization could not be checked.");
  }
  if (!device || device.token_version !== claims.token_version) return null;
  if (
    !Array.isArray(device.permission_scopes) ||
    !device.permission_scopes.every((scope: unknown) =>
      typeof scope === "string"
    )
  ) throw new Error("Device permission data is invalid.");

  return {
    userId: device.user_id,
    deviceId: device.device_id,
    permissionScopes: device.permission_scopes,
  };
}
