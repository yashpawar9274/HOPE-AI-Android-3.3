package com.jarvis.assistant.data.device

import android.content.Context
import com.jarvis.assistant.data.supabase.SupabaseConfiguration
import com.jarvis.assistant.data.supabase.SupabasePublicConfig
import com.jarvis.assistant.license.LicenseManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

class DeviceControlRepository(
    context: Context,
    private val config: SupabasePublicConfig = SupabaseConfiguration.publicClient,
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .callTimeout(30, TimeUnit.SECONDS)
        .build(),
) {
    private val appContext = context.applicationContext

    suspend fun registerAndroidDevice(): String {
        val deviceId = LicenseManager.deviceId(appContext)
        val response = invoke(
            JSONObject()
                .put("operation", "register_android_device")
                .put("deviceId", deviceId)
                .put("displayName", LicenseManager.deviceName().ifBlank { "Android device" })
        )
        if (!response.optBoolean("registered")) {
            throw DeviceControlException("The Android device registration was not confirmed.")
        }
        return response.optString("deviceId").takeIf(String::isNotBlank)
            ?: throw DeviceControlException("The device service returned an invalid device ID.")
    }

    suspend fun approvePairing(code: String, permissionScopes: Set<String>): String {
        require(permissionScopes.all { it in ALLOWED_SCOPES } &&
            permissionScopes.size == permissionScopes.toList().distinct().size
        ) { "Permission selection contains unsupported values." }
        val response = invoke(
            JSONObject()
                .put("operation", "approve_pairing")
                .put("code", code)
                .put("permissionScopes", JSONArray(permissionScopes.sorted()))
        )
        return response.optString("deviceId").takeIf(String::isNotBlank)
            ?: throw DeviceControlException("The pairing service returned an invalid device ID.")
    }

    suspend fun listDevices(): List<PairedDeviceSummary> {
        val response = invoke(JSONObject().put("operation", "list_devices"))
        val devices = response.optJSONArray("devices")
            ?: throw DeviceControlException("The device service returned an invalid device list.")
        return buildList {
            for (index in 0 until devices.length()) {
                val value = devices.optJSONObject(index)
                    ?: throw DeviceControlException("The device service returned an invalid device record.")
                val deviceId = value.optString("deviceId")
                    .takeIf(String::isNotBlank)
                    ?: throw DeviceControlException("The device service returned a record without an ID.")
                val scopes = value.optJSONArray("permissionScopes") ?: JSONArray()
                add(
                    PairedDeviceSummary(
                        deviceId = deviceId,
                        displayName = value.optString("displayName").ifBlank { "Device" },
                        platform = value.optString("platform"),
                        presence = value.optString("presence"),
                        permissionScopes = buildList {
                            for (scopeIndex in 0 until scopes.length()) {
                                scopes.optString(scopeIndex).takeIf(String::isNotBlank)?.let(::add)
                            }
                        },
                        revoked = !value.isNull("revokedAt"),
                    )
                )
            }
        }
    }

    suspend fun revokeDevice(deviceId: String) {
        val response = invoke(
            JSONObject()
                .put("operation", "revoke_device")
                .put("deviceId", deviceId)
        )
        if (!response.optBoolean("revoked")) {
            throw DeviceControlException("The device revocation was not confirmed.")
        }
    }

    suspend fun pollAndroidCommands(): List<IncomingDeviceCommand> {
        val response = invoke(
            JSONObject()
                .put("operation", "poll_android_commands")
                .put("deviceId", LicenseManager.deviceId(appContext))
        )
        val commands = response.optJSONArray("commands")
            ?: throw DeviceControlException("The command service returned an invalid queue.")
        return buildList {
            for (index in 0 until commands.length()) {
                val value = commands.optJSONObject(index)
                    ?: throw DeviceControlException("The command service returned an invalid command.")
                val action = value.optJSONObject("action")
                    ?: throw DeviceControlException("A command is missing its action.")
                val args = action.optJSONObject("args")
                    ?: throw DeviceControlException("A command is missing its action arguments.")
                val expiry = runCatching {
                    java.time.Instant.parse(value.getString("expiresAt")).toEpochMilli()
                }.getOrNull() ?: throw DeviceControlException("A command has an invalid expiry.")
                add(
                    IncomingDeviceCommand(
                        commandId = value.optString("commandId"),
                        sourceDeviceId = value.optString("sourceDeviceId"),
                        type = action.optString("type"),
                        args = args,
                        expiresAtEpochMillis = expiry,
                    )
                )
            }
        }
    }

    suspend fun completeAndroidCommand(
        commandId: String,
        status: String,
        result: JSONObject,
    ) {
        require(status in ALLOWED_RESULT_STATUSES) { "Command result status is unsupported." }
        val response = invoke(
            JSONObject()
                .put("operation", "complete_android_command")
                .put("deviceId", LicenseManager.deviceId(appContext))
                .put("commandId", commandId)
                .put("status", status)
                .put("result", result)
        )
        if (!response.optBoolean("recorded") && response.optString("status") != "EXPIRED") {
            throw DeviceControlException("The command result was not recorded.")
        }
    }

    private suspend fun invoke(payload: JSONObject): JSONObject {
        config.requireConfigured()
        val user = LicenseManager.currentUser(appContext)
            ?: throw DeviceControlException("Sign in to your existing HOPE account first.")
        var token = user.getIdToken(false).await().token
            ?.takeIf(String::isNotBlank)
            ?: throw DeviceControlException("HOPE could not obtain a Firebase sign-in token.")

        repeat(2) { attempt ->
            val result = post(payload, token)
            if (result.status != 401) {
                if (result.status !in 200..299) {
                    throw DeviceControlException(result.error, result.status)
                }
                return result.body
            }
            if (attempt == 0) {
                token = user.getIdToken(true).await().token
                    ?.takeIf(String::isNotBlank)
                    ?: throw DeviceControlException("HOPE could not refresh its sign-in token.")
            }
        }
        throw DeviceControlException("Your sign-in session was rejected. Sign in again.", 401)
    }

    private suspend fun post(payload: JSONObject, token: String): HttpResult =
        withContext(Dispatchers.IO) {
            val request = Request.Builder()
                .url("${config.projectUrl}/functions/v1/hope-device-gateway")
                .header("apikey", config.publishableKey)
                .header("Authorization", "Bearer $token")
                .post(payload.toString().toRequestBody(JSON_MEDIA_TYPE))
                .build()
            try {
                client.newCall(request).execute().use { response ->
                    val text = response.body?.string().orEmpty()
                    val body = try {
                        JSONObject(text)
                    } catch (error: Exception) {
                        if (response.isSuccessful) {
                            throw DeviceControlException("Device service returned malformed JSON.")
                        }
                        JSONObject()
                    }
                    HttpResult(
                        status = response.code,
                        body = body,
                        error = body.optString("error")
                            .ifBlank { "Device service request failed (HTTP ${response.code})." }
                    )
                }
            } catch (error: IOException) {
                throw DeviceControlException(
                    "Could not reach HOPE device service. Check the network and backend deployment.",
                    cause = error,
                )
            }
        }

    private data class HttpResult(
        val status: Int,
        val body: JSONObject,
        val error: String,
    )

    private companion object {
        val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
        val ALLOWED_SCOPES = setOf(
            "AI_TEXT",
            "COMMAND_SEND",
            "COMMAND_RECEIVE",
            "TASK_SYNC",
            "MEMORY_READ"
        )
        val ALLOWED_RESULT_STATUSES = setOf(
            "VERIFIED",
            "PERMISSION_REQUIRED",
            "UNSUPPORTED",
            "FAILED",
            "REJECTED",
            "CANCELLED",
        )
    }
}

data class PairedDeviceSummary(
    val deviceId: String,
    val displayName: String,
    val platform: String,
    val presence: String,
    val permissionScopes: List<String>,
    val revoked: Boolean,
)

data class IncomingDeviceCommand(
    val commandId: String,
    val sourceDeviceId: String,
    val type: String,
    val args: JSONObject,
    val expiresAtEpochMillis: Long,
)

class DeviceControlException(
    message: String,
    val httpCode: Int? = null,
    cause: Throwable? = null,
) : IllegalStateException(message, cause)
