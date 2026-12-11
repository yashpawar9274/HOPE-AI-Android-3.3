package com.jarvis.assistant.license;

/**
 * Settings for the HOPE AI licence server. See hope_license_api.md.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/license/LicenseConfig;", "", "<init>", "()V", "BASE_URL", "", "BUY_URL", "DEMO_UPGRADE_URL", "DEMO_PRICE_INR", "", "DEMO_DURATION_DAYS", "", "FIREBASE_PROJECT_ID", "PUBLIC_KEY_ASSET", "REVERIFY_INTERVAL_MS", "VERIFY_DEDUPLICATION_WINDOW_MS", "CONNECT_TIMEOUT_SECONDS", "CALL_TIMEOUT_SECONDS", "app_debug"})
public final class LicenseConfig {
    
    /**
     * Live backend. For testing use https://hope-ai-staging.sites.tab.bot
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BASE_URL = "https://hope-ai.sites.tab.bot";
    
    /**
     * Where the "Buy HOPE AI" button goes.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BUY_URL = "https://hope-ai.sites.tab.bot";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DEMO_UPGRADE_URL = "https://hope-ai.sites.tab.bot/pricing.html";
    public static final int DEMO_PRICE_INR = 99;
    public static final long DEMO_DURATION_DAYS = 7L;
    
    /**
     * Firebase project shared with the website (informational; the real config is google-services.json).
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIREBASE_PROJECT_ID = "hopev3-c0ff4";
    
    /**
     * Optional bundled copy of GET /api/license/public-key (a JWK set) in app/src/main/assets/.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PUBLIC_KEY_ASSET = "license_public_key.json";
    
    /**
     * Re-verify at least this often while the phone is online.
     */
    public static final long REVERIFY_INTERVAL_MS = 86400000L;
    public static final long VERIFY_DEDUPLICATION_WINDOW_MS = 5000L;
    public static final long CONNECT_TIMEOUT_SECONDS = 15L;
    public static final long CALL_TIMEOUT_SECONDS = 30L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.LicenseConfig INSTANCE = null;
    
    private LicenseConfig() {
        super();
    }
}