const PAIRING_CODE_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
const UUID_PATTERN =
  /^[0-9a-f]{8}-[0-9a-f]{4}-[1-8][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$/i;
const ALLOWED_SCOPES = new Set([
  "AI_TEXT",
  "COMMAND_SEND",
  "COMMAND_RECEIVE",
  "TASK_SYNC",
  "MEMORY_READ",
]);

export type DevicePlatform = "ANDROID" | "WINDOWS";
export type DeviceAction = {
  type: string;
  args: Record<string, unknown>;
};

function isPlainObject(value: unknown): value is Record<string, unknown> {
  if (typeof value !== "object" || value === null || Array.isArray(value)) {
    return false;
  }
  const prototype = Object.getPrototypeOf(value);
  return prototype === Object.prototype || prototype === null;
}

function hasExactKeys(
  value: Record<string, unknown>,
  expected: string[],
): boolean {
  const actual = Object.keys(value).sort();
  return actual.length === expected.length &&
    actual.every((key, index) => key === [...expected].sort()[index]);
}

export function normalizePairingCode(value: unknown): string | null {
  if (typeof value !== "string") return null;
  const normalized = value.replace(/[\s-]/g, "").toUpperCase();
  if (
    normalized.length !== 10 ||
    [...normalized].some((character) =>
      !PAIRING_CODE_ALPHABET.includes(character)
    )
  ) return null;
  return normalized;
}

export function isUuid(value: unknown): value is string {
  return typeof value === "string" && UUID_PATTERN.test(value);
}

export function validateDisplayName(value: unknown): value is string {
  return typeof value === "string" && value.trim().length > 0 &&
    value.trim().length <= 120 && !/[\u0000-\u001f\u007f]/.test(value);
}

export function parsePermissionScopes(value: unknown): string[] | null {
  if (
    !Array.isArray(value) || value.length > ALLOWED_SCOPES.size ||
    !value.every((scope): scope is string =>
      typeof scope === "string" && ALLOWED_SCOPES.has(scope)
    )
  ) return null;
  if (new Set(value).size !== value.length) return null;
  return value;
}

export function validateDeviceAction(
  value: unknown,
  destinationPlatform: DevicePlatform,
  nowEpochMillis: number,
): DeviceAction | null {
  if (
    !isPlainObject(value) || !hasExactKeys(value, ["type", "args"]) ||
    typeof value.type !== "string" || !isPlainObject(value.args)
  ) return null;
  const args = value.args;
  switch (value.type) {
    case "open_permitted_app":
      return destinationPlatform === "WINDOWS" &&
          hasExactKeys(args, ["appId"]) &&
          typeof args.appId === "string" &&
          ["notepad", "calculator", "explorer"].includes(args.appId)
        ? { type: value.type, args: { appId: args.appId } }
        : null;
    case "find_permitted_files":
      return destinationPlatform === "WINDOWS" &&
          hasExactKeys(args, ["rootId", "query"]) &&
          (args.rootId === "documents" || args.rootId === "downloads") &&
          typeof args.query === "string" &&
          args.query.trim().length > 0 &&
          args.query.length <= 120
        ? {
          type: value.type,
          args: { rootId: args.rootId, query: args.query.trim() },
        }
        : null;
    case "lock_desktop":
    case "display_desktop_task_status":
      return destinationPlatform === "WINDOWS" &&
          hasExactKeys(args, [])
        ? { type: value.type, args: {} }
        : null;
    case "create_timer":
      return destinationPlatform === "ANDROID" &&
          hasExactKeys(args, ["durationSeconds", "label"]) &&
          Number.isInteger(args.durationSeconds) &&
          Number(args.durationSeconds) >= 1 &&
          Number(args.durationSeconds) <= 86_400 &&
          typeof args.label === "string" &&
          args.label.length <= 80
        ? {
          type: value.type,
          args: { durationSeconds: args.durationSeconds, label: args.label },
        }
        : null;
    case "schedule_alarm":
      return destinationPlatform === "ANDROID" &&
          hasExactKeys(args, ["atEpochMillis", "label"]) &&
          Number.isSafeInteger(args.atEpochMillis) &&
          Number(args.atEpochMillis) > nowEpochMillis &&
          Number(args.atEpochMillis) <=
            nowEpochMillis + 366 * 24 * 60 * 60 * 1000 &&
          typeof args.label === "string" &&
          args.label.trim().length > 0 &&
          args.label.length <= 80
        ? {
          type: value.type,
          args: { atEpochMillis: args.atEpochMillis, label: args.label.trim() },
        }
        : null;
    case "display_mobile_task_status":
      return destinationPlatform === "ANDROID" &&
          hasExactKeys(args, [])
        ? { type: value.type, args: {} }
        : null;
    case "upsert_task":
      return destinationPlatform === "ANDROID" &&
          hasExactKeys(args, [
            "taskId",
            "title",
            "description",
            "priority",
            "deadlineAtEpochMillis",
          ]) &&
          isUuid(args.taskId) &&
          typeof args.title === "string" &&
          args.title.trim().length > 0 &&
          args.title.length <= 200 &&
          typeof args.description === "string" &&
          args.description.length <= 4_000 &&
          ["CRITICAL", "HIGH", "MEDIUM", "LOW"].includes(
            String(args.priority),
          ) &&
          (args.deadlineAtEpochMillis === null ||
            (Number.isSafeInteger(args.deadlineAtEpochMillis) &&
              Number(args.deadlineAtEpochMillis) > nowEpochMillis))
        ? {
          type: value.type,
          args: {
            taskId: args.taskId,
            title: args.title.trim(),
            description: args.description,
            priority: args.priority,
            deadlineAtEpochMillis: args.deadlineAtEpochMillis,
          },
        }
        : null;
    default:
      return null;
  }
}

export function isVerifiedCommandResult(
  value: unknown,
): value is Record<string, unknown> {
  return isPlainObject(value) &&
    value.verified === true &&
    typeof value.detailCode === "string" &&
    value.detailCode.length > 0 &&
    Number.isSafeInteger(value.completedAtEpochMillis) &&
    Number(value.completedAtEpochMillis) > 0;
}

export function stableJson(value: unknown): string {
  if (Array.isArray(value)) return `[${value.map(stableJson).join(",")}]`;
  if (isPlainObject(value)) {
    return `{${
      Object.keys(value).sort().map((key) =>
        `${JSON.stringify(key)}:${stableJson(value[key])}`
      ).join(",")
    }}`;
  }
  return JSON.stringify(value) ?? "null";
}
