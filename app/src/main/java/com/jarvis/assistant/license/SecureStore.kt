package com.jarvis.assistant.license

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.util.UUID

/**
 * Licence data kept in EncryptedSharedPreferences: the random device id, the licenceToken (JWT),
 * the cached public keys and the verification timestamps. If the Android keystore cannot be used,
 * the token and keys are simply not cached (the device id falls back to plain private prefs).
 */
internal class SecureStore(context: Context) {
    private val app = context.applicationContext

    private val secure: SharedPreferences? by lazy {
        try {
            val masterKey = MasterKey.Builder(app).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build()
            EncryptedSharedPreferences.create(
                app,
                SECURE_FILE,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        } catch (error: Exception) {
            Log.e(TAG, "Encrypted licence storage is not available on this device.", error)
            null
        }
    }

    private val plain: SharedPreferences by lazy { app.getSharedPreferences(PLAIN_FILE, Context.MODE_PRIVATE) }

    /** Random UUID created once per install. Never an IMEI or other hardware id. */
    @Synchronized
    fun deviceId(): String {
        secure?.getString(KEY_DEVICE_ID, null)?.let { return it }
        plain.getString(KEY_DEVICE_ID, null)?.let { existing ->
            secure?.edit()?.putString(KEY_DEVICE_ID, existing)?.apply()
            return existing
        }
        val created = UUID.randomUUID().toString()
        val target = secure ?: plain
        target.edit().putString(KEY_DEVICE_ID, created).apply()
        return created
    }

    var licenseToken: String?
        get() = secure?.getString(KEY_TOKEN, null)
        set(value) {
            val editor = secure?.edit() ?: return
            if (value == null) editor.remove(KEY_TOKEN) else editor.putString(KEY_TOKEN, value)
            editor.apply()
        }

    var licensePlan: String?
        get() = secure?.getString(KEY_LICENSE_PLAN, null)
        private set(value) {
            val editor = secure?.edit() ?: return
            if (value == null) editor.remove(KEY_LICENSE_PLAN) else editor.putString(KEY_LICENSE_PLAN, value)
            editor.apply()
        }

    var licenseValidUntilMs: Long?
        get() = secure?.getLong(KEY_LICENSE_VALID_UNTIL, 0L)?.takeIf { it > 0L }
        private set(value) {
            val editor = secure?.edit() ?: return
            if (value == null) editor.remove(KEY_LICENSE_VALID_UNTIL)
            else editor.putLong(KEY_LICENSE_VALID_UNTIL, value)
            editor.apply()
        }

    var licenseDeviceId: String?
        get() = secure?.getString(KEY_LICENSE_DEVICE_ID, null)
        private set(value) {
            val editor = secure?.edit() ?: return
            if (value == null) editor.remove(KEY_LICENSE_DEVICE_ID)
            else editor.putString(KEY_LICENSE_DEVICE_ID, value)
            editor.apply()
        }

    var licenseDaysLeft: Int?
        get() = secure?.getInt(KEY_LICENSE_DAYS_LEFT, -1)?.takeIf { it >= 0 }
        private set(value) {
            val editor = secure?.edit() ?: return
            if (value == null) editor.remove(KEY_LICENSE_DAYS_LEFT)
            else editor.putInt(KEY_LICENSE_DAYS_LEFT, value)
            editor.apply()
        }

    var cachedPublicKeys: String?
        get() = secure?.getString(KEY_PUBLIC_KEYS, null)
        set(value) {
            val editor = secure?.edit() ?: return
            if (value == null) editor.remove(KEY_PUBLIC_KEYS) else editor.putString(KEY_PUBLIC_KEYS, value)
            editor.apply()
        }

    /** Wall-clock time (ms) of the last successful online verify / activate. */
    var lastVerifiedAtMs: Long
        get() = secure?.getLong(KEY_LAST_VERIFIED, 0L) ?: plain.getLong(KEY_LAST_VERIFIED, 0L)
        set(value) {
            (secure ?: plain).edit().putLong(KEY_LAST_VERIFIED, value).apply()
        }

    /** Highest wall-clock time (seconds) seen so far; used to notice a clock set backwards. */
    var latestSeenSeconds: Long
        get() = secure?.getLong(KEY_LATEST_SEEN, 0L) ?: plain.getLong(KEY_LATEST_SEEN, 0L)
        set(value) {
            (secure ?: plain).edit().putLong(KEY_LATEST_SEEN, value).apply()
        }

    @Synchronized
    fun saveLicense(
        token: String?,
        plan: String,
        validUntilMs: Long?,
        deviceId: String,
        daysLeft: Int?
    ): Boolean {
        val preferences = secure ?: return false
        if (token.isNullOrBlank() || plan.isBlank() || deviceId.isBlank()) return false
        return preferences.edit()
            .putString(KEY_TOKEN, token)
            .putString(KEY_LICENSE_PLAN, plan)
            .putString(KEY_LICENSE_DEVICE_ID, deviceId)
            .putLong(KEY_LICENSE_VALID_UNTIL, validUntilMs ?: 0L)
            .putInt(KEY_LICENSE_DAYS_LEFT, daysLeft ?: -1)
            .putLong(KEY_LAST_VERIFIED, System.currentTimeMillis())
            .remove(KEY_DEMO_EXPIRED_PENDING)
            .remove(KEY_DEMO_EXPIRED_HANDLED)
            .remove(KEY_DEMO_EXPIRED_TITLE)
            .remove(KEY_DEMO_EXPIRED_MESSAGE)
            .remove(KEY_DEMO_EXPIRED_URL)
            .commit()
    }

    @Synchronized
    fun clearLicense() {
        val preferences = secure ?: plain
        preferences.edit()
            .remove(KEY_TOKEN)
            .remove(KEY_LICENSE_PLAN)
            .remove(KEY_LICENSE_VALID_UNTIL)
            .remove(KEY_LICENSE_DEVICE_ID)
            .remove(KEY_LICENSE_DAYS_LEFT)
            .putLong(KEY_LAST_VERIFIED, 0L)
            .commit()
    }

    @Synchronized
    fun recordDemoExpiredNotice(notice: DemoExpiredNotice): Boolean {
        val preferences = secure ?: plain
        if (preferences.getBoolean(KEY_DEMO_EXPIRED_HANDLED, false)) return true
        return preferences.edit()
            .putBoolean(KEY_DEMO_EXPIRED_PENDING, true)
            .putBoolean(KEY_DEMO_EXPIRED_HANDLED, true)
            .putString(KEY_DEMO_EXPIRED_TITLE, notice.title.take(MAX_NOTICE_TEXT))
            .putString(KEY_DEMO_EXPIRED_MESSAGE, notice.message.take(MAX_NOTICE_TEXT))
            .putString(KEY_DEMO_EXPIRED_URL, notice.upgradeUrl.take(2_000))
            .commit()
    }

    @Synchronized
    fun pendingDemoExpiredNotice(): DemoExpiredNotice? {
        val preferences = secure ?: plain
        if (!preferences.getBoolean(KEY_DEMO_EXPIRED_PENDING, false)) return null
        return DemoExpiredNotice(
            title = preferences.getString(KEY_DEMO_EXPIRED_TITLE, null).orEmpty(),
            message = preferences.getString(KEY_DEMO_EXPIRED_MESSAGE, null).orEmpty(),
            upgradeUrl = preferences.getString(KEY_DEMO_EXPIRED_URL, null).orEmpty()
        )
    }

    @Synchronized
    fun consumeDemoExpiredNotice(): Boolean {
        val preferences = secure ?: plain
        return preferences.edit()
            .remove(KEY_DEMO_EXPIRED_PENDING)
            .remove(KEY_DEMO_EXPIRED_TITLE)
            .remove(KEY_DEMO_EXPIRED_MESSAGE)
            .remove(KEY_DEMO_EXPIRED_URL)
            .commit()
    }

    fun hasPendingDemoExpiredNotice(): Boolean =
        (secure ?: plain).getBoolean(KEY_DEMO_EXPIRED_PENDING, false)

    fun hasHandledDemoExpiredEvent(): Boolean =
        (secure ?: plain).getBoolean(KEY_DEMO_EXPIRED_HANDLED, false)

    private companion object {
        const val TAG = "LicenseSecureStore"
        const val SECURE_FILE = "hope_license_secure"
        const val PLAIN_FILE = "hope_license_plain"
        const val KEY_DEVICE_ID = "device_id"
        const val KEY_TOKEN = "license_token"
        const val KEY_PUBLIC_KEYS = "public_keys_json"
        const val KEY_LAST_VERIFIED = "last_verified_at_ms"
        const val KEY_LATEST_SEEN = "latest_seen_seconds"
        const val KEY_LICENSE_PLAN = "license_plan"
        const val KEY_LICENSE_VALID_UNTIL = "license_valid_until_ms"
        const val KEY_LICENSE_DEVICE_ID = "license_device_id"
        const val KEY_LICENSE_DAYS_LEFT = "license_days_left"
        const val KEY_DEMO_EXPIRED_PENDING = "demo_expired_pending"
        const val KEY_DEMO_EXPIRED_HANDLED = "demo_expired_handled"
        const val KEY_DEMO_EXPIRED_TITLE = "demo_expired_title"
        const val KEY_DEMO_EXPIRED_MESSAGE = "demo_expired_message"
        const val KEY_DEMO_EXPIRED_URL = "demo_expired_url"
        const val MAX_NOTICE_TEXT = 1_000
    }
}
