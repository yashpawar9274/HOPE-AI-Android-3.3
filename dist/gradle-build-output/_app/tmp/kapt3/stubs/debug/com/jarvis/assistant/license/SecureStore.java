package com.jarvis.assistant.license;

/**
 * Licence data kept in EncryptedSharedPreferences: the random device id, the licenceToken (JWT),
 * the cached public keys and the verification timestamps. If the Android keystore cannot be used,
 * the token and keys are simply not cached (the device id falls back to plain private prefs).
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 F2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012J9\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u00122\u0006\u00109\u001a\u00020\u00122\b\u0010:\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010%\u00a2\u0006\u0002\u0010<J\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u0002072\u0006\u0010@\u001a\u00020AJ\b\u0010B\u001a\u0004\u0018\u00010AJ\u0006\u0010C\u001a\u000207J\u0006\u0010D\u001a\u000207J\u0006\u0010E\u001a\u000207R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR(\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128F@BX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R(\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001c8F@BX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\"\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128F@BX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0013\u001a\u0004\u0018\u00010%8F@BX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\'\u0010(\"\u0004\b)\u0010*R(\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R$\u0010.\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u001c8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00103\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u001c8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b4\u00100\"\u0004\b5\u00102\u00a8\u0006G"}, d2 = {"Lcom/jarvis/assistant/license/SecureStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "app", "kotlin.jvm.PlatformType", "secure", "Landroid/content/SharedPreferences;", "getSecure", "()Landroid/content/SharedPreferences;", "secure$delegate", "Lkotlin/Lazy;", "plain", "getPlain", "plain$delegate", "deviceId", "", "value", "licenseToken", "getLicenseToken", "()Ljava/lang/String;", "setLicenseToken", "(Ljava/lang/String;)V", "licensePlan", "getLicensePlan", "setLicensePlan", "", "licenseValidUntilMs", "getLicenseValidUntilMs", "()Ljava/lang/Long;", "setLicenseValidUntilMs", "(Ljava/lang/Long;)V", "licenseDeviceId", "getLicenseDeviceId", "setLicenseDeviceId", "", "licenseDaysLeft", "getLicenseDaysLeft", "()Ljava/lang/Integer;", "setLicenseDaysLeft", "(Ljava/lang/Integer;)V", "cachedPublicKeys", "getCachedPublicKeys", "setCachedPublicKeys", "lastVerifiedAtMs", "getLastVerifiedAtMs", "()J", "setLastVerifiedAtMs", "(J)V", "latestSeenSeconds", "getLatestSeenSeconds", "setLatestSeenSeconds", "saveLicense", "", "token", "plan", "validUntilMs", "daysLeft", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;)Z", "clearLicense", "", "recordDemoExpiredNotice", "notice", "Lcom/jarvis/assistant/license/DemoExpiredNotice;", "pendingDemoExpiredNotice", "consumeDemoExpiredNotice", "hasPendingDemoExpiredNotice", "hasHandledDemoExpiredEvent", "Companion", "app_debug"})
public final class SecureStore {
    private final android.content.Context app = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy secure$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy plain$delegate = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "LicenseSecureStore";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String SECURE_FILE = "hope_license_secure";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String PLAIN_FILE = "hope_license_plain";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_DEVICE_ID = "device_id";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_TOKEN = "license_token";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_PUBLIC_KEYS = "public_keys_json";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LAST_VERIFIED = "last_verified_at_ms";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LATEST_SEEN = "latest_seen_seconds";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LICENSE_PLAN = "license_plan";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LICENSE_VALID_UNTIL = "license_valid_until_ms";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LICENSE_DEVICE_ID = "license_device_id";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_LICENSE_DAYS_LEFT = "license_days_left";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_DEMO_EXPIRED_PENDING = "demo_expired_pending";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_DEMO_EXPIRED_HANDLED = "demo_expired_handled";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_DEMO_EXPIRED_TITLE = "demo_expired_title";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_DEMO_EXPIRED_MESSAGE = "demo_expired_message";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String KEY_DEMO_EXPIRED_URL = "demo_expired_url";
    @java.lang.Deprecated()
    public static final int MAX_NOTICE_TEXT = 1000;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.license.SecureStore.Companion Companion = null;
    
    public SecureStore(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    private final android.content.SharedPreferences getSecure() {
        return null;
    }
    
    private final android.content.SharedPreferences getPlain() {
        return null;
    }
    
    /**
     * Random UUID created once per install. Never an IMEI or other hardware id.
     */
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized java.lang.String deviceId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLicenseToken() {
        return null;
    }
    
    public final void setLicenseToken(@org.jetbrains.annotations.Nullable()
    java.lang.String value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLicensePlan() {
        return null;
    }
    
    private final void setLicensePlan(java.lang.String value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLicenseValidUntilMs() {
        return null;
    }
    
    private final void setLicenseValidUntilMs(java.lang.Long value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLicenseDeviceId() {
        return null;
    }
    
    private final void setLicenseDeviceId(java.lang.String value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getLicenseDaysLeft() {
        return null;
    }
    
    private final void setLicenseDaysLeft(java.lang.Integer value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCachedPublicKeys() {
        return null;
    }
    
    public final void setCachedPublicKeys(@org.jetbrains.annotations.Nullable()
    java.lang.String value) {
    }
    
    public final long getLastVerifiedAtMs() {
        return 0L;
    }
    
    public final void setLastVerifiedAtMs(long value) {
    }
    
    public final long getLatestSeenSeconds() {
        return 0L;
    }
    
    public final void setLatestSeenSeconds(long value) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean saveLicense(@org.jetbrains.annotations.Nullable()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String plan, @org.jetbrains.annotations.Nullable()
    java.lang.Long validUntilMs, @org.jetbrains.annotations.NotNull()
    java.lang.String deviceId, @org.jetbrains.annotations.Nullable()
    java.lang.Integer daysLeft) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void clearLicense() {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean recordDemoExpiredNotice(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.license.DemoExpiredNotice notice) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.Nullable()
    public final synchronized com.jarvis.assistant.license.DemoExpiredNotice pendingDemoExpiredNotice() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean consumeDemoExpiredNotice() {
        return false;
    }
    
    public final boolean hasPendingDemoExpiredNotice() {
        return false;
    }
    
    public final boolean hasHandledDemoExpiredEvent() {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/license/SecureStore$Companion;", "", "<init>", "()V", "TAG", "", "SECURE_FILE", "PLAIN_FILE", "KEY_DEVICE_ID", "KEY_TOKEN", "KEY_PUBLIC_KEYS", "KEY_LAST_VERIFIED", "KEY_LATEST_SEEN", "KEY_LICENSE_PLAN", "KEY_LICENSE_VALID_UNTIL", "KEY_LICENSE_DEVICE_ID", "KEY_LICENSE_DAYS_LEFT", "KEY_DEMO_EXPIRED_PENDING", "KEY_DEMO_EXPIRED_HANDLED", "KEY_DEMO_EXPIRED_TITLE", "KEY_DEMO_EXPIRED_MESSAGE", "KEY_DEMO_EXPIRED_URL", "MAX_NOTICE_TEXT", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}