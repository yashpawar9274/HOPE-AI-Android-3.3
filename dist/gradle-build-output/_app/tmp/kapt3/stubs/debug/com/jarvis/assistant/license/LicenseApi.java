package com.jarvis.assistant.license;

/**
 * Plain HTTP client for the licence endpoints (OkHttp + coroutines).
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/license/LicenseApi;", "", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "post", "Lcom/jarvis/assistant/license/LicenseApi$HttpResult;", "path", "", "idToken", "fields", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "request", "Lokhttp3/Request;", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "HttpResult", "Companion", "app_debug"})
public final class LicenseApi {
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.MediaType JSON = null;
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.OkHttpClient defaultClient = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.license.LicenseApi.Companion Companion = null;
    
    public LicenseApi(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
    }
    
    /**
     * POST with the Firebase ID token: `Authorization: Bearer <token>`. Throws IOException when offline.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object post(@org.jetbrains.annotations.NotNull()
    java.lang.String path, @org.jetbrains.annotations.NotNull()
    java.lang.String idToken, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> fields, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.LicenseApi.HttpResult> $completion) {
        return null;
    }
    
    /**
     * Public GET (no token), used for /api/license/public-key.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object get(@org.jetbrains.annotations.NotNull()
    java.lang.String path, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.LicenseApi.HttpResult> $completion) {
        return null;
    }
    
    private final java.lang.Object execute(okhttp3.Request request, kotlin.coroutines.Continuation<? super com.jarvis.assistant.license.LicenseApi.HttpResult> $completion) {
        return null;
    }
    
    public LicenseApi() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/license/LicenseApi$Companion;", "", "<init>", "()V", "JSON", "Lokhttp3/MediaType;", "getJSON", "()Lokhttp3/MediaType;", "defaultClient", "Lokhttp3/OkHttpClient;", "getDefaultClient", "()Lokhttp3/OkHttpClient;", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final okhttp3.MediaType getJSON() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final okhttp3.OkHttpClient getDefaultClient() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0018\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013\u00a8\u0006\u001f"}, d2 = {"Lcom/jarvis/assistant/license/LicenseApi$HttpResult;", "", "status", "", "body", "", "", "raw", "<init>", "(ILjava/util/Map;Ljava/lang/String;)V", "getStatus", "()I", "getBody", "()Ljava/util/Map;", "getRaw", "()Ljava/lang/String;", "ok", "", "getOk", "()Z", "errorCode", "getErrorCode", "message", "getMessage", "logout", "getLogout", "expired", "getExpired", "isDemoExpired", "demoExpiredNotice", "Lcom/jarvis/assistant/license/DemoExpiredNotice;", "app_debug"})
    public static final class HttpResult {
        private final int status = 0;
        @org.jetbrains.annotations.Nullable()
        private final java.util.Map<java.lang.String, java.lang.Object> body = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String raw = null;
        
        public HttpResult(int status, @org.jetbrains.annotations.Nullable()
        java.util.Map<java.lang.String, ? extends java.lang.Object> body, @org.jetbrains.annotations.NotNull()
        java.lang.String raw) {
            super();
        }
        
        public final int getStatus() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.util.Map<java.lang.String, java.lang.Object> getBody() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getRaw() {
            return null;
        }
        
        public final boolean getOk() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getErrorCode() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getMessage() {
            return null;
        }
        
        public final boolean getLogout() {
            return false;
        }
        
        public final boolean getExpired() {
            return false;
        }
        
        public final boolean isDemoExpired() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.license.DemoExpiredNotice demoExpiredNotice() {
            return null;
        }
    }
}