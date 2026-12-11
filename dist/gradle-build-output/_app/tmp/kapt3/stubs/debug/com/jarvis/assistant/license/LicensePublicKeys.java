package com.jarvis.assistant.license;

/**
 * Public keys that verify the licenceToken (ES256). Sources, in order:
 * 1. the copy bundled in assets/license_public_key.json (recommended),
 * 2. the copy fetched once from GET /api/license/public-key and cached.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/license/LicensePublicKeys;", "", "context", "Landroid/content/Context;", "store", "Lcom/jarvis/assistant/license/SecureStore;", "<init>", "(Landroid/content/Context;Lcom/jarvis/assistant/license/SecureStore;)V", "load", "", "Lcom/jarvis/assistant/license/JwkKey;", "refresh", "", "api", "Lcom/jarvis/assistant/license/LicenseApi;", "(Lcom/jarvis/assistant/license/LicenseApi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bundledJson", "", "Companion", "app_debug"})
public final class LicensePublicKeys {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.license.SecureStore store = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "LicensePublicKeys";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.license.LicensePublicKeys.Companion Companion = null;
    
    public LicensePublicKeys(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.license.SecureStore store) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.license.JwkKey> load() {
        return null;
    }
    
    /**
     * Fetches the key set from the server and caches it. True when at least one key was received.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object refresh(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.license.LicenseApi api, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final java.lang.String bundledJson() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/license/LicensePublicKeys$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}