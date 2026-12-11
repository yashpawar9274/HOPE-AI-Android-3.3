package com.jarvis.assistant.data.preferences;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00118F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/data/preferences/YouTubePreferences;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "legacyPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "securePrefs", "value", "", "youtubeApiKey", "getYoutubeApiKey", "()Ljava/lang/String;", "setYoutubeApiKey", "(Ljava/lang/String;)V", "", "isYouTubeEnabled", "()Z", "setYouTubeEnabled", "(Z)V", "migrateLegacyKey", "", "Companion", "app_debug"})
public final class YouTubePreferences {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "YouTubePreferences";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ENCRYPTED_FILE = "jarvis_youtube_secure_prefs";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FALLBACK_FILE = "jarvis_youtube_prefs";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_YOUTUBE_API_KEY = "key_youtube_api_key";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_YOUTUBE_ENABLED = "key_youtube_enabled";
    private final android.content.SharedPreferences legacyPrefs = null;
    @org.jetbrains.annotations.Nullable()
    private final android.content.SharedPreferences securePrefs = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.data.preferences.YouTubePreferences.Companion Companion = null;
    
    public YouTubePreferences(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getYoutubeApiKey() {
        return null;
    }
    
    public final void setYoutubeApiKey(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final boolean isYouTubeEnabled() {
        return false;
    }
    
    public final void setYouTubeEnabled(boolean value) {
    }
    
    private final void migrateLegacyKey() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/data/preferences/YouTubePreferences$Companion;", "", "<init>", "()V", "TAG", "", "ENCRYPTED_FILE", "FALLBACK_FILE", "KEY_YOUTUBE_API_KEY", "KEY_YOUTUBE_ENABLED", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}