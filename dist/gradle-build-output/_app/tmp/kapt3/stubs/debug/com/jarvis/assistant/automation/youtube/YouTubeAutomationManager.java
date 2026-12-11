package com.jarvis.assistant.automation.youtube;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u000bJ\"\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/automation/youtube/YouTubeAutomationManager;", "", "context", "Landroid/content/Context;", "preferences", "Lcom/jarvis/assistant/data/preferences/YouTubePreferences;", "<init>", "(Landroid/content/Context;Lcom/jarvis/assistant/data/preferences/YouTubePreferences;)V", "httpClient", "Lokhttp3/OkHttpClient;", "playVideo", "", "query", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchYouTube", "scrapeFirstVideoId", "subscribeToChannel", "toggleFullscreen", "pausePlayback", "resumePlayback", "nextMedia", "previousMedia", "validateApiKey", "Lkotlin/Pair;", "", "apiKey", "Companion", "app_debug"})
public final class YouTubeAutomationManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.YouTubePreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "YouTubeManager";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String YOUTUBE_PACKAGE = "com.google.android.youtube";
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient httpClient = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.youtube.YouTubeAutomationManager.Companion Companion = null;
    
    public YouTubeAutomationManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.preferences.YouTubePreferences preferences) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object playVideo(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchYouTube(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String scrapeFirstVideoId(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String subscribeToChannel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String toggleFullscreen() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String pausePlayback() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String resumePlayback() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String nextMedia() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String previousMedia() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object validateApiKey(@org.jetbrains.annotations.NotNull()
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/automation/youtube/YouTubeAutomationManager$Companion;", "", "<init>", "()V", "TAG", "", "YOUTUBE_PACKAGE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}