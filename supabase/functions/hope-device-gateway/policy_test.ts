import {
  isVerifiedCommandResult,
  normalizePairingCode,
  parsePermissionScopes,
  validateDeviceAction,
} from "./policy.ts";

declare const Deno: {
  test(name: string, fn: () => void): void;
};

Deno.test("pairing codes normalize separators but reject ambiguous characters", () => {
  if (normalizePairingCode("abcd-efgh-23") !== "ABCDEFGH23") {
    throw new Error("Pairing code normalization failed.");
  }
  if (normalizePairingCode("ABCD-IOGH-23") !== null) {
    throw new Error("Ambiguous pairing code characters must be rejected.");
  }
});

Deno.test("permission scopes allow only unique known scopes", () => {
  if (parsePermissionScopes(["AI_TEXT", "TASK_SYNC"])?.length !== 2) {
    throw new Error("Known scopes should be accepted.");
  }
  if (
    parsePermissionScopes(["AI_TEXT", "AI_TEXT"]) !== null ||
    parsePermissionScopes(["SUPABASE_SERVICE_ROLE"]) !== null
  ) {
    throw new Error("Invalid permission scopes must be rejected.");
  }
});

Deno.test("Windows app commands are allowlisted and reject extra arguments", () => {
  const allowed = validateDeviceAction(
    { type: "open_permitted_app", args: { appId: "notepad" } },
    "WINDOWS",
    1_000,
  );
  if (allowed?.args.appId !== "notepad") {
    throw new Error("Allowlisted app was rejected.");
  }

  if (
    validateDeviceAction(
      { type: "open_permitted_app", args: { appId: "powershell.exe" } },
      "WINDOWS",
      1_000,
    ) !== null
  ) throw new Error("Non-allowlisted app was accepted.");

  if (
    validateDeviceAction(
      { type: "lock_desktop", args: { command: "anything" } },
      "WINDOWS",
      1_000,
    ) !== null
  ) throw new Error("Unexpected command arguments were accepted.");
});

Deno.test("Android alarms must be future-dated and task fields are bounded", () => {
  if (
    validateDeviceAction(
      { type: "schedule_alarm", args: { atEpochMillis: 999, label: "Alarm" } },
      "ANDROID",
      1_000,
    ) !== null
  ) throw new Error("Past alarm time was accepted.");

  if (
    validateDeviceAction(
      {
        type: "upsert_task",
        args: {
          taskId: "00000000-0000-4000-8000-000000000001",
          title: "Website",
          description: "",
          priority: "HIGH",
          deadlineAtEpochMillis: null,
        },
      },
      "ANDROID",
      1_000,
    ) === null
  ) throw new Error("Valid task upsert was rejected.");
});

Deno.test("success results require explicit verification evidence", () => {
  if (
    !isVerifiedCommandResult({
      verified: true,
      detailCode: "file-open-readback",
      completedAtEpochMillis: 1_001,
    })
  ) throw new Error("Valid verification evidence was rejected.");

  if (
    isVerifiedCommandResult({
      verified: true,
      detailCode: "",
      completedAtEpochMillis: 1_001,
    })
  ) throw new Error("Missing verification detail was accepted.");
});
