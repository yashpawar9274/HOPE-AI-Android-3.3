package com.jarvis.assistant.automation.youtube;

/**
 * Thin wrapper around the YouTube Data API v3 search endpoint.
 * Used so HOPE can jump straight to the right video instead of
 * relying on typing into YouTube's own search box.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/automation/youtube/YouTubeApiClient;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "networkExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "searchTopVideo", "Lcom/jarvis/assistant/automation/youtube/YouTubeApiClient$VideoResult;", "apiKey", "", "query", "searchTopVideoInternal", "searchTopVideoDirect", "searchTopVideoDirectInternal", "VideoResult", "app_debug"})
public final class YouTubeApiClient {
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy client$delegate = null;
    private static final java.util.concurrent.ExecutorService networkExecutor = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.youtube.YouTubeApiClient INSTANCE = null;
    
    private YouTubeApiClient() {
        super();
    }
    
    private final okhttp3.OkHttpClient getClient() {
        return null;
    }
    
    /**
     * Returns the top search result for [query].
     * Tries the official YouTube Data API first if [apiKey] is provided.
     * If the API key is absent, invalid, or exhausted by daily quota (HTTP 429),
     * automatically falls back to direct search parsing which requires 0 quota.
     * Safe to call from ANY thread (automatically dispatches to background executor if on main thread).
     */
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.automation.youtube.YouTubeApiClient.VideoResult searchTopVideo(@org.jetbrains.annotations.NotNull()
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    private final com.jarvis.assistant.automation.youtube.YouTubeApiClient.VideoResult searchTopVideoInternal(java.lang.String apiKey, java.lang.String query) {
        return null;
    }
    
    /**
     * Directly parses the YouTube search results web page to extract the top videoId and title.
     * Consumes ZERO YouTube Data API quota and works reliably without API keys.
     * Safe to call from ANY thread.
     */
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.automation.youtube.YouTubeApiClient.VideoResult searchTopVideoDirect(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    private final com.jarvis.assistant.automation.youtube.YouTubeApiClient.VideoResult searchTopVideoDirectInternal(java.lang.String query) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/automation/youtube/YouTubeApiClient$VideoResult;", "", "videoId", "", "title", "channelTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVideoId", "()Ljava/lang/String;", "getTitle", "getChannelTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class VideoResult {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String videoId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String title = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String channelTitle = null;
        
        public VideoResult(@org.jetbrains.annotations.NotNull()
        java.lang.String videoId, @org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.NotNull()
        java.lang.String channelTitle) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getVideoId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTitle() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getChannelTitle() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.youtube.YouTubeApiClient.VideoResult copy(@org.jetbrains.annotations.NotNull()
        java.lang.String videoId, @org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.NotNull()
        java.lang.String channelTitle) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}