# HOPE Cross-Platform Ecosystem Architecture

**Audit date:** 2026-12-07  
**Scope:** source-level audit of the existing Android app, Gradle setup, Gemini paths, Supabase Edge Functions and migrations, Mem0 integration, task manager, and Cloud Agent runtime.

## Executive summary

HOPE-V3 is an established Android application, not a blank project. It already has Gemini Live and text-generation paths, four personas, account-scoped local tasks, Supabase-backed memory with server-side Mem0, and a Firebase-authenticated Cloud Agent control plane. Those pieces should be retained and adapted, not replaced.

The workspace now contains a Windows Compose Desktop shell, shared Kotlin Multiplatform contracts, source implementations for an authenticated device control plane, desktop Gemini text/memory access, and Android-approved pairing/command review. The control plane is not deployed or live-tested, and cross-device task synchronization is still absent. The Android app remains a single `:app` module using Kotlin, XML layouts, and ViewBinding—not Jetpack Compose. The Cloud Agent runtime is a separate Kotlin/JVM project and is not included in the root Gradle build.

## Existing architecture verified in source

| Area | Existing implementation | Cross-platform implication |
|---|---|---|
| Android | `:app`, Android Gradle Plugin 8.7.2, Kotlin 2.2.21, Gradle 8.9, JDK 21; `minSdk 26`, `compileSdk 34`; XML/ViewBinding screens | Keep the current application and its native Android services intact. Compose is not currently the Android UI architecture. |
| Gemini Live | `GeminiLiveWebSocket` uses OkHttp, Android `Base64`/`Log`, Android JSON/model classes, and a client API key in the WebSocket URL | It cannot be reused as a desktop JVM class unchanged. Do not copy its API key transport to Windows. A server-authorized Live session/proxy is a prerequisite for secure Windows Live access. |
| Gemini text | Android `AiRouter` sends online text directly through `GeminiTextGeneration` using a user-configured API key. A Firebase-token-authenticated `hope-ai-gateway` also exists and keeps its Gemini key server-side, but it is a non-streaming endpoint and is not the Android router's current transport. | Do not copy direct-key Android transport to Windows. Reuse/extend the server gateway for Windows text. Add Live support server-side before claiming Windows Live is available. |
| Personas | HOPE, ULTRON, EDITH, and FRIDAY profiles and voice names exist in Android code/preferences. | Extract stable persona IDs and portable profile data; keep voice/audio behavior in platform adapters. |
| Memory and Mem0 | `CloudMemoryRepository` calls `hope-memory`; the function verifies Firebase ID tokens, scopes records by UID, and invokes Mem0 using a server secret. | Reuse the authenticated memory API and Mem0 service. Do not call Mem0 directly from either client. |
| Tasks and reminders | Android task data is Room-backed and scoped by Firebase UID. Android reminders use its native WorkManager path. | The task engine is not yet a shared cloud source of truth. Add a server-side sync API and preserve Room as the Android offline cache. Desktop reminders and Windows notifications need separate native adapters. |
| Cloud Agent | `hope-agent-gateway`, RLS-protected tables, an independent Kotlin/JVM ADK worker, idempotency, task events, expirations, and an Android approval/verification bridge exist in source. | Reuse its consent, task, audit, and allowlist patterns. Existing device tools are limited (documented as device-context read and bounded brightness change); it is not Windows pairing or two-way device execution. |
| Device control plane | New source includes Firebase-approved Windows pairing, scoped device sessions, revocation, HTTPS command polling, allowlisted command validation, audit records, and command result reporting. Database access is mediated by the Edge Function with forced RLS on service-owned tables. | Apply migrations and deploy functions before use. Validate the SQL and authorization flows against a non-production Supabase project. |
| Supabase Realtime | Device commands currently use durable HTTPS polling; private Realtime channels are not implemented. | Polling avoids treating channel delivery as authority. Presence is only as current as the last device request. |
| Desktop | The `:desktop` Compose app now supports device pairing, server-authorized Gemini text, read-only memory search, Android timer/task command submission, incoming command review, and allowlisted Windows app/file/lock operations. Credentials use DPAPI. No shared task sync, Live voice, or validated installer exists yet. | Continue the separate Windows/JVM app and native adapters without moving Android code into it. |

## Implementation status in this workspace

- `:shared-core` is now a Kotlin Multiplatform module with Android and JVM targets. Android consumes it for the shared persona catalog; the Windows shell consumes its portable contracts.
- Common contracts cover persona profiles, conversation/AI requests, task/schedule data, memory access, pairing/device metadata, typed command actions and risk/permission policy, sync mutations, and audit events.
- Typed command validation rejects mismatched owners/destinations, expired or overlong command windows, unexpected permissions/risk labels, invalid arguments, and arbitrary executable paths. The Windows dispatch gate checks local permission grants, high-risk confirmation, and verified results before accepting success.
- The desktop text and memory screens call authenticated Edge Functions using short-lived device sessions and server-side provider credentials. Pairing is approved from Android; all incoming Windows commands require a local user review before dispatch.
- Windows native actions are limited to allowlisted app launch, bounded file search under Documents/Downloads, and workstation lock. The desktop can send timer/task-create commands to a registered Android device, which reviews them before executing.
- Shared cloud task sync and revision/conflict handling are not implemented. Android tasks remain local Room records except for the explicit external-task command flow.
- Supabase functions/migrations are source-only. The Android build, desktop compile/tests, Deno policy tests, and Edge Function type checks pass; live Supabase, physical device, and Windows action verification have not been performed.
- The app Updates screen and changelog describe this as **in progress**, not a completed ecosystem.

### Files created and modified

Created:

- `shared-core/build.gradle.kts`
- `shared-core/src/commonMain/kotlin/com/hope/shared/persona/PersonaProfile.kt`
- `shared-core/src/commonMain/kotlin/com/hope/shared/ai/ConversationContracts.kt`
- `shared-core/src/commonMain/kotlin/com/hope/shared/task/TaskContracts.kt`
- `shared-core/src/commonMain/kotlin/com/hope/shared/device/DeviceContracts.kt`
- `shared-core/src/commonMain/kotlin/com/hope/shared/memory/MemoryContracts.kt`
- `shared-core/src/commonMain/kotlin/com/hope/shared/audit/AuditEvent.kt`
- `shared-core/src/commonTest/kotlin/com/hope/shared/persona/PersonaCatalogTest.kt`
- `shared-core/src/commonTest/kotlin/com/hope/shared/device/DeviceCommandPolicyTest.kt`
- `desktop/build.gradle.kts`
- `desktop/src/main/kotlin/com/hope/desktop/Main.kt`
- `desktop/src/main/kotlin/com/hope/desktop/platform/WindowsActionAdapter.kt`
- `desktop/src/main/kotlin/com/hope/desktop/platform/DesktopDeviceClient.kt`
- `desktop/src/main/kotlin/com/hope/desktop/platform/WindowsCredentialVault.kt`
- `desktop/src/main/kotlin/com/hope/desktop/platform/WindowsNativeActionPort.kt`
- `app/src/main/java/com/jarvis/assistant/data/device/DeviceControlRepository.kt`
- `app/src/main/java/com/jarvis/assistant/ui/device/AndroidDeviceActivity.kt`
- `supabase/functions/hope-device-gateway/`
- `supabase/functions/_shared/device_auth.ts`
- `supabase/migrations/202612070001_hope_device_control_plane.sql`
- `supabase/migrations/202612070002_hope_command_envelope.sql`
- `desktop/src/test/kotlin/com/hope/desktop/platform/WindowsActionAdapterTest.kt`

Modified:

- `settings.gradle.kts`, root `build.gradle.kts`, `app/build.gradle.kts`
- `app/src/main/java/com/jarvis/assistant/ai/PersonaEngine.kt`
- `app/src/main/java/com/jarvis/assistant/ui/home/UpdatesFragment.kt`
- `README.md`, `docs/README.md`, `CHANGELOG.md`

Validation run for this foundation:

```powershell
.\gradlew.bat :desktop:test :desktop:compileKotlin :app:compileDebugKotlin
deno test supabase/functions/hope-device-gateway/policy_test.ts
deno check supabase/functions/hope-device-gateway/index.ts supabase/functions/hope-ai-gateway/index.ts supabase/functions/hope-memory/index.ts
```

These commands passed in this workspace. The Compose UI and Windows native actions were not exercised interactively. The debug APK and Windows x64 uber-JAR were built. The Supabase CLI/PostgreSQL and WiX are unavailable; SQL execution, migrations, deployment, MSI packaging, and live backend/device tests remain unverified.

Run the desktop shell with `.\gradlew.bat :desktop:run`. The Windows-targeted uber JAR is written to `desktop/build/compose/jars/`. Building an MSI/EXE installer requires Windows packaging prerequisites (including WiX) and has not been validated here.

## Target architecture

```text
Android :app                         Windows :desktop
Room / WorkManager / Android APIs   Compose Desktop / tray / DPAPI / Windows APIs
             \                       /
              \                     /
                 :shared-core
  portable contracts, personas, task/schedule models,
  command allowlist, permission requests, sync metadata
                         |
          Firebase-authenticated Supabase Edge Functions
       ┌─────────────────┼────────────────────┐
       │                 │                    │
  Gemini gateway    Memory + Mem0       Device control plane
  (server secrets)  (existing)          RLS + HTTPS command polling
```

### Shared Kotlin core

The initial Kotlin Multiplatform module is in place. Its common source stays free of Android, Windows, Compose, network-client, and secret-storage APIs. Continue adding portable contracts here:

- Stable persona identifiers and portable persona metadata.
- Conversation/request and AI-provider contracts.
- Task, schedule, reminder, and sync-version models.
- Device/session and command envelopes.
- Allowlisted action types, argument validation, permission requirements, result verification, and audit events.

Android Room entities, WorkManager, audio capture, notification access, and Android permissions remain in `:app`. Windows process, file, notification, tray, and credential operations remain in `:desktop`. Shared command validation is defense in depth; the server and each destination must independently validate a command.

### Device pairing and command protocol

The backend is authoritative for device ownership and command state. The intended flow is:

1. An authenticated, already trusted device starts pairing. The backend creates a short-lived, single-use pairing challenge.
2. The new device claims the challenge. The owner approves the device and sees its platform/name before it becomes active.
3. The server issues a revocable, device-scoped session and stores only a credential verifier where feasible. Desktop secrets are stored using Windows-protected credential storage; Android credentials remain in Android-protected storage.
4. A source submits a typed command with user ID derived server-side, source/destination device IDs, idempotency key, validated arguments, required permission, and expiry.
5. The destination independently checks account, session, expiry, allowlist, permissions, and confirmation requirements; it acknowledges before/after execution and returns a read-back-verified result.
6. Revocation invalidates sessions and outstanding commands. Expired, duplicate, unauthorized, or unsupported requests fail closed and are audited.

Initial action IDs are finite and typed (for example `open_permitted_app`, `find_permitted_files`, `lock_desktop`, `create_timer`, `schedule_alarm`, and task upsert/status actions). No incoming action may contain shell text, arbitrary executable paths, scripts, or unrestricted file paths. Sensitive, destructive, external-communication, or irreversible actions require local confirmation.

Supabase Realtime private channels may carry notifications after the authorization and RLS model is established. Durable command state, expiry, acknowledgement, idempotency, and audit records remain in database rows and server-validated Edge Function operations; a channel event by itself never authorizes execution.

### Gemini and memory

- Preserve Android's current Gemini Live implementation while keeping its native lifecycle and audio code platform-specific. Current Android text and Live paths use locally configured Gemini API keys; that is an existing client-key exposure risk called out in the project README and is not a pattern to copy to Windows.
- Windows must not embed a Gemini API key or service-role key. Reuse the server-key-backed `hope-ai-gateway` for text and add an authenticated server-side Live session/proxy path before enabling desktop Live audio.
- Keep `hope-memory` and its Mem0/Supabase calls server-side. Both clients use authenticated user-scoped operations and explicit memory consent.
- Persona IDs and prompt/profile data can be shared; generated voice, audio formats, microphone capture, and playback are platform-specific.

## Security boundaries

- Derive account identity from verified Firebase authentication or a narrowly scoped, short-lived device session; never accept a client-supplied owner UID as authority.
- Keep Supabase service-role, Firebase signing, Mem0, and Gemini provider secrets on the server.
- Keep normal user-owned records behind RLS. If a server uses service-role access, validate ownership and operation scope before every database call.
- Make device enrollment, pairing, revocation, and sensitive actions explicit and auditable.
- Validate exact argument schemas, allowed app identifiers, allowed filesystem roots, permission scope, expiry, and idempotency on both server and receiving device.
- Report `SUCCESS` only after destination-side verification; distinguish submitted, accepted, executed, and verified states.

## Known gaps and rollout order

1. Extend shared contracts and add an actual shared sync repository while keeping Android Room and WorkManager behavior intact.
2. Wire Firebase/device authentication and server-authorized Gemini text/Live access into desktop; do not send prompts until the user signs in and enables the feature.
3. Apply and validate the device migrations; deploy the gateway with Firebase project ID, device-session signing secret, and Gemini server configuration. Test pairing, cross-account isolation, revocation, polling, expiry, and retry against a non-production project.
4. Implement a shared task store/API with revisions, idempotent writes, offline reconciliation, and explicit conflict resolution. Android Room remains the offline cache.
5. Add Windows Gemini Live only through a server-authorized streaming path; do not copy Android client-key transport.
6. Run pairing and command flows on real Android/Windows devices, build and test the Windows installer, and add notification/recovery UX before claiming full ecosystem delivery.

Source and deployment are different states: this repository now includes the device gateway and migrations, but they are not applied or deployed here. No Windows installer, Windows Gemini Live transport, full cross-device task sync, or live end-to-end verification is complete.
