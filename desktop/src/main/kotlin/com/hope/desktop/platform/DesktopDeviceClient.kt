package com.hope.desktop.platform

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.URI
import java.util.UUID
import java.util.concurrent.TimeUnit

data class DesktopBackendConfig(
    val projectUrl: String,
    val publishableKey: String
) {
    val isConfigured: Boolean
        get() {
            val uri = runCatching { URI(projectUrl) }.getOrNull() ?: return false
            return uri.scheme == "https" && !uri.host.isNullOrBlank() &&
                uri.userInfo == null && (uri.rawPath.isNullOrEmpty() || uri.rawPath == "/") &&
                uri.rawQuery == null && uri.rawFragment == null && publishableKey.isNotBlank()
        }

    fun requireConfigured() {
        check(isConfigured) {
            "Set HOPE_SUPABASE_URL and HOPE_SUPABASE_PUBLISHABLE_KEY before connecting this desktop."
        }
    }

    companion object {
        fun fromEnvironment(): DesktopBackendConfig = DesktopBackendConfig(
            projectUrl = System.getenv("HOPE_SUPABASE_URL").orEmpty().trim().trimEnd('/'),
            publishableKey = System.getenv("HOPE_SUPABASE_PUBLISHABLE_KEY").orEmpty().trim()
        )
    }
}

class DesktopDeviceClient(
    private val config: DesktopBackendConfig = DesktopBackendConfig.fromEnvironment(),
    private val vault: WindowsCredentialVault = WindowsCredentialVault(),
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .callTimeout(60, TimeUnit.SECONDS)
        .build()
) {
    @Volatile private var accessToken: String? = null
    @Volatile private var accessTokenExpiresAtMillis: Long = 0
    @Volatile private var permissionScopes: Set<String> = emptySet()
    @Volatile private var authenticatedUserId: String? = null

    fun isConfigured(): Boolean = config.isConfigured

    fun hasPermission(scope: String): Boolean = permissionScopes.contains(scope)

    fun userId(): String? = authenticatedUserId

    fun localDeviceId(): String? = vault.load(DEVICE_ID_KEY)

    @Synchronized
    fun beginCommandExecution(commandId: String): Boolean {
        require(isUuid(commandId)) { "Command ID is invalid." }
        val receipts = readCommandReceipts()
        if ((0 until receipts.length()).any { index ->
                receipts.optJSONObject(index)?.optString("commandId") == commandId
            }
        ) return false
        receipts.put(
            JSONObject()
                .put("commandId", commandId)
                .put("status", "RUNNING")
        )
        trimCommandReceipts(receipts)
        vault.store(COMMAND_RECEIPTS_KEY, receipts.toString())
        return true
    }

    @Synchronized
    fun recordCommandExecution(commandId: String, status: String) {
        require(isUuid(commandId)) { "Command ID is invalid." }
        require(status.matches(Regex("^[A-Z_]{1,32}$"))) { "Command status is invalid." }
        val receipts = readCommandReceipts()
        val existing = (0 until receipts.length())
            .mapNotNull(receipts::optJSONObject)
            .firstOrNull { it.optString("commandId") == commandId }
        if (existing == null) {
            receipts.put(
                JSONObject()
                    .put("commandId", commandId)
                    .put("status", status)
            )
        } else {
            existing.put("status", status)
        }
        trimCommandReceipts(receipts)
        vault.store(COMMAND_RECEIPTS_KEY, receipts.toString())
    }

    fun hasPairedCredential(): Boolean =
        System.getProperty("os.name").startsWith("Windows", ignoreCase = true) &&
            vault.load(REFRESH_CREDENTIAL_KEY) != null

    suspend fun createPairingChallenge(displayName: String): PairingChallengeInfo {
        require(displayName.isNotBlank() && displayName.length <= 120) {
            "Desktop device name must contain 1 to 120 characters."
        }
        val response = publicRequest(
            function = DEVICE_FUNCTION,
            payload = JSONObject()
                .put("operation", "create_pairing_challenge")
                .put("platform", "WINDOWS")
                .put("displayName", displayName.trim())
        )
        val challengeId = response.optString("challengeId")
        val code = response.optString("code")
        val claimSecret = response.optString("claimSecret")
        val expiresAt = runCatching {
            java.time.Instant.parse(response.getString("expiresAt")).toEpochMilli()
        }.getOrNull()
        if (challengeId.isBlank() || code.isBlank() || claimSecret.isBlank() || expiresAt == null) {
            throw DesktopDeviceException("The pairing service returned an invalid challenge.")
        }
        return PairingChallengeInfo(challengeId, code, claimSecret, expiresAt)
    }

    suspend fun pairingStatus(claimSecret: String): PairingStatus {
        val response = publicRequest(
            function = DEVICE_FUNCTION,
            payload = JSONObject()
                .put("operation", "pairing_status")
                .put("claimSecret", claimSecret)
        )
        return PairingStatus(
            approved = response.optBoolean("approved"),
            deviceId = response.optString("deviceId").takeIf(String::isNotBlank),
            expiresAt = runCatching {
                java.time.Instant.parse(response.getString("expiresAt")).toEpochMilli()
            }.getOrNull()
        )
    }

    suspend fun finishPairing(claimSecret: String): String {
        val session = requestSession(claimSecret)
        vault.store(REFRESH_CREDENTIAL_KEY, claimSecret)
        vault.store(DEVICE_ID_KEY, session.deviceId)
        accessToken = session.accessToken
        accessTokenExpiresAtMillis = System.currentTimeMillis() + session.expiresInSeconds * 1_000L
        permissionScopes = session.permissionScopes
        authenticatedUserId = session.userId
        return session.deviceId
    }

    suspend fun loadExistingSession(): Boolean {
        val secret = vault.load(REFRESH_CREDENTIAL_KEY) ?: return false
        val session = requestSession(secret)
        vault.store(DEVICE_ID_KEY, session.deviceId)
        accessToken = session.accessToken
        accessTokenExpiresAtMillis = System.currentTimeMillis() + session.expiresInSeconds * 1_000L
        permissionScopes = session.permissionScopes
        authenticatedUserId = session.userId
        return true
    }

    suspend fun listDevices(): List<DesktopPairedDevice> {
        requireScope("COMMAND_SEND")
        val response = deviceRequest(
            DEVICE_FUNCTION,
            JSONObject().put("operation", "list_devices")
        )
        val devices = response.optJSONArray("devices")
            ?: throw DesktopDeviceException("The device service returned an invalid device list.")
        return buildList {
            for (index in 0 until devices.length()) {
                val value = devices.optJSONObject(index)
                    ?: throw DesktopDeviceException("The device service returned an invalid device record.")
                val id = value.optString("deviceId")
                    .takeIf(String::isNotBlank)
                    ?: throw DesktopDeviceException("A device record did not include its ID.")
                val scopes = value.optJSONArray("permissionScopes") ?: JSONArray()
                add(
                    DesktopPairedDevice(
                        deviceId = id,
                        displayName = value.optString("displayName").ifBlank { "Device" },
                        platform = value.optString("platform"),
                        presence = value.optString("presence"),
                        permissionScopes = buildList {
                            for (scopeIndex in 0 until scopes.length()) {
                                scopes.optString(scopeIndex).takeIf(String::isNotBlank)?.let(::add)
                            }
                        },
                        revoked = !value.isNull("revokedAt")
                    )
                )
            }
        }
    }

    suspend fun createCommand(destinationDeviceId: String, action: JSONObject): String {
        requireScope("COMMAND_SEND")
        require(isUuid(destinationDeviceId)) { "Destination device ID is invalid." }
        val response = deviceRequest(
            DEVICE_FUNCTION,
            JSONObject()
                .put("operation", "create_command")
                .put("destinationDeviceId", destinationDeviceId)
                .put("idempotencyKey", UUID.randomUUID().toString())
                .put("action", action)
        )
        return response.optString("commandId").takeIf(String::isNotBlank)
            ?: throw DesktopDeviceException("The command service did not return a command ID.")
    }

    suspend fun pollCommands(): List<DesktopIncomingCommand> {
        requireScope("COMMAND_RECEIVE")
        val response = deviceRequest(
            DEVICE_FUNCTION,
            JSONObject().put("operation", "poll_commands")
        )
        val commands = response.optJSONArray("commands")
            ?: throw DesktopDeviceException("The command service returned an invalid queue.")
        return buildList {
            for (index in 0 until commands.length()) {
                val item = commands.optJSONObject(index)
                    ?: throw DesktopDeviceException("The command service returned an invalid command.")
                val action = item.optJSONObject("action")
                    ?: throw DesktopDeviceException("A command is missing its action.")
                val args = action.optJSONObject("args")
                    ?: throw DesktopDeviceException("A command is missing action arguments.")
                val createdAt = runCatching {
                    java.time.Instant.parse(item.getString("createdAt")).toEpochMilli()
                }.getOrNull() ?: throw DesktopDeviceException("A command has an invalid creation time.")
                val expiresAt = runCatching {
                    java.time.Instant.parse(item.getString("expiresAt")).toEpochMilli()
                }.getOrNull() ?: throw DesktopDeviceException("A command has an invalid expiry.")
                val idempotencyKey = item.optString("idempotencyKey")
                    .takeIf(String::isNotBlank)
                    ?: throw DesktopDeviceException("A command is missing its idempotency key.")
                add(
                    DesktopIncomingCommand(
                        commandId = item.optString("commandId"),
                        sourceDeviceId = item.optString("sourceDeviceId"),
                        idempotencyKey = idempotencyKey,
                        type = action.optString("type"),
                        args = args,
                        createdAtEpochMillis = createdAt,
                        expiresAtEpochMillis = expiresAt
                    )
                )
            }
        }
    }

    suspend fun completeCommand(
        commandId: String,
        status: String,
        verified: Boolean,
        detailCode: String,
        message: String
    ) {
        require(isUuid(commandId)) { "Command ID is invalid." }
        val response = deviceRequest(
            DEVICE_FUNCTION,
            JSONObject()
                .put("operation", "complete_command")
                .put("commandId", commandId)
                .put("status", status)
                .put(
                    "result",
                    JSONObject()
                        .put("verified", verified)
                        .put("detailCode", detailCode.take(120))
                        .put("completedAtEpochMillis", System.currentTimeMillis())
                        .put("message", message.take(500))
                )
        )
        if (!response.optBoolean("recorded") && response.optString("status") != "EXPIRED") {
            throw DesktopDeviceException("The command result was not recorded.")
        }
    }

    suspend fun generateText(prompt: String, systemInstruction: String): String {
        requireScope("AI_TEXT")
        require(prompt.isNotBlank() && prompt.length <= 30_000) {
            "Message must contain 1 to 30,000 characters."
        }

        require(systemInstruction.length <= 4_000) {
            "Persona instruction must be no longer than 4,000 characters."
        }
        val response = deviceRequest(
            AI_FUNCTION,
            JSONObject()
                .put("prompt", prompt)
                .put("systemInstruction", systemInstruction)
        )
        return response.optString("response").trim().takeIf(String::isNotBlank)
            ?: throw DesktopDeviceException("Gemini returned an empty response.")
    }

    suspend fun searchMemory(query: String): String {
        requireScope("MEMORY_READ")
        require(query.isNotBlank() && query.length <= 2_000) {
            "Memory search query must contain 1 to 2,000 characters."
        }
        val response = deviceRequest(
            "hope-memory",
            JSONObject()
                .put("operation", "search")
                .put("query", query.trim())
        )
        return buildString {
            fun addRecords(array: JSONArray?, label: (JSONObject) -> String) {
                if (array == null) return
                for (index in 0 until array.length()) {
                    val item = array.optJSONObject(index) ?: continue
                    label(item).takeIf(String::isNotBlank)?.let { appendLine("- $it") }
                }
            }
            addRecords(response.optJSONArray("memories")) {
                "Memory: ${it.optString("memory").take(800)}"
            }
            addRecords(response.optJSONArray("facts")) {
                "Fact: ${it.optString("content").take(800)}"
            }
            addRecords(response.optJSONArray("messages")) {
                "Conversation evidence: ${it.optString("role")} ${it.optString("content").take(800)}"
            }
        }.trim()
    }

    private suspend fun deviceRequest(function: String, payload: JSONObject): JSONObject {
        var token = usableAccessToken()
        var response = postJson(function, payload, "Device $token")
        if (response.status == 401) {
            token = refreshAccessToken()
            response = postJson(function, payload, "Device $token")
        }
        if (response.status !in 200..299) {
            throw DesktopDeviceException(response.error, response.status)
        }
        return response.body
    }

    private suspend fun usableAccessToken(): String {
        val current = accessToken
        if (current != null && System.currentTimeMillis() < accessTokenExpiresAtMillis - 30_000L) {
            return current
        }
        return refreshAccessToken()
    }

    private suspend fun refreshAccessToken(): String {
        val secret = vault.load(REFRESH_CREDENTIAL_KEY)
            ?: throw DesktopDeviceException("Pair this Windows device from the Android app first.")
        val session = requestSession(secret)
        vault.store(DEVICE_ID_KEY, session.deviceId)
        accessToken = session.accessToken
        accessTokenExpiresAtMillis = System.currentTimeMillis() + session.expiresInSeconds * 1_000L
        permissionScopes = session.permissionScopes
        authenticatedUserId = session.userId
        return session.accessToken
    }

    private suspend fun requestSession(secret: String): DeviceSession {
        val response = publicRequest(
            function = DEVICE_FUNCTION,
            payload = JSONObject()
                .put("operation", "refresh_device_session")
                .put("claimSecret", secret)
        )
        val token = response.optString("accessToken")
        val deviceId = response.optString("deviceId")
        val userId = response.optString("userId")
        val scopes = response.optJSONArray("permissionScopes")
            ?: throw DesktopDeviceException("The device session omitted its permission scopes.")
        if (token.isBlank() || !isUuid(deviceId) || userId.isBlank()) {
            throw DesktopDeviceException("The device service returned an invalid session.")
        }
        val granted = buildSet {
            for (index in 0 until scopes.length()) {
                val scope = scopes.optString(index)
                if (scope.isNotBlank()) add(scope)
            }
        }
        return DeviceSession(
            accessToken = token,
            deviceId = deviceId,
            userId = userId,
            expiresInSeconds = response.optInt("expiresInSeconds")
                .takeIf { it in 60..3_600 }
                ?: throw DesktopDeviceException("The device session expiry is invalid."),
            permissionScopes = granted
        )
    }

    private suspend fun publicRequest(
        function: String,
        payload: JSONObject
    ): JSONObject {
        val response = postJson(function, payload, authorization = null)
        if (response.status !in 200..299) {
            throw DesktopDeviceException(response.error, response.status)
        }
        return response.body
    }

    private suspend fun postJson(
        function: String,
        payload: JSONObject,
        authorization: String?
    ): GatewayResponse {
        config.requireConfigured()
        return withContext(Dispatchers.IO) {
            val builder = Request.Builder()
                .url("${config.projectUrl}/functions/v1/$function")
                .header("apikey", config.publishableKey)
                .post(payload.toString().toRequestBody(JSON_MEDIA_TYPE))
            authorization?.let { builder.header("Authorization", it) }
            try {
                client.newCall(builder.build()).execute().use { response ->
                    val text = response.body?.string().orEmpty()
                    val body = try {
                        JSONObject(text)
                    } catch (error: Exception) {
                        if (response.isSuccessful) {
                            throw DesktopDeviceException("Backend returned malformed JSON.")
                        }
                        JSONObject()
                    }
                    GatewayResponse(
                        status = response.code,
                        body = body,
                        error = body.optString("error")
                            .ifBlank { "Backend request failed (HTTP ${response.code})." }
                    )
                }
            } catch (error: IOException) {
                throw DesktopDeviceException(
                    "Could not reach HOPE's backend. Check the network and deployment configuration.",
                    cause = error
                )
            }
        }
    }

    private fun requireScope(scope: String) {
        check(permissionScopes.contains(scope)) {
            "This Windows device was not granted the $scope permission. Revoke and pair it again with Android."
        }
    }

    private fun readCommandReceipts(): JSONArray {
        val saved = vault.load(COMMAND_RECEIPTS_KEY) ?: return JSONArray()
        return try {
            JSONArray(saved)
        } catch (error: Exception) {
            throw DesktopDeviceException("The saved command execution log is malformed.", cause = error)
        }
    }

    private fun trimCommandReceipts(receipts: JSONArray) {
        while (receipts.length() > MAX_COMMAND_RECEIPTS) {
            receipts.remove(0)
        }
    }

    private fun isUuid(value: String): Boolean =
        runCatching { UUID.fromString(value) }.isSuccess

    private data class GatewayResponse(
        val status: Int,
        val body: JSONObject,
        val error: String
    )

    private data class DeviceSession(
        val accessToken: String,
        val deviceId: String,
        val userId: String,
        val expiresInSeconds: Int,
        val permissionScopes: Set<String>
    )

    companion object {
        private const val DEVICE_FUNCTION = "hope-device-gateway"
        private const val AI_FUNCTION = "hope-ai-gateway"
        private const val REFRESH_CREDENTIAL_KEY = "device_refresh_secret"
        private const val DEVICE_ID_KEY = "device_id"
        private const val COMMAND_RECEIPTS_KEY = "command_execution_receipts"
        private const val MAX_COMMAND_RECEIPTS = 40
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
    }
}

data class PairingChallengeInfo(
    val challengeId: String,
    val code: String,
    val claimSecret: String,
    val expiresAtEpochMillis: Long
)

data class PairingStatus(
    val approved: Boolean,
    val deviceId: String?,
    val expiresAt: Long?
)

data class DesktopIncomingCommand(
    val commandId: String,
    val sourceDeviceId: String,
    val idempotencyKey: String,
    val type: String,
    val args: JSONObject,
    val createdAtEpochMillis: Long,
    val expiresAtEpochMillis: Long
)

data class DesktopPairedDevice(
    val deviceId: String,
    val displayName: String,
    val platform: String,
    val presence: String,
    val permissionScopes: List<String>,
    val revoked: Boolean
)

class DesktopDeviceException(
    message: String,
    val httpCode: Int? = null,
    cause: Throwable? = null
) : IllegalStateException(message, cause)
