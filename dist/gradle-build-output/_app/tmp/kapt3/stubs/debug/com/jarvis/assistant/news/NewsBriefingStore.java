package com.jarvis.assistant.news;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/news/NewsBriefingStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "load", "Lcom/jarvis/assistant/news/NewsBriefing;", "save", "", "briefing", "isCurrentForToday", "", "now", "", "clear", "hasStartupDelivered", "dateKey", "", "markStartupStarted", "tryMarkStartupStarted", "hasStartupStarted", "markStartupDelivered", "Companion", "app_debug"})
public final class NewsBriefingStore {
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS = "hope_news_briefing";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BRIEFING = "current_briefing";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_HISTORY_PREFIX = "history_";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_STARTUP_STARTED_PREFIX = "startup_started_";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_STARTUP_DELIVERED_PREFIX = "startup_delivered_";
    public static final long CACHE_TTL_MS = 21600000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.news.NewsBriefingStore.Companion Companion = null;
    
    public NewsBriefingStore(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.news.NewsBriefing load() {
        return null;
    }
    
    public final void save(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.news.NewsBriefing briefing) {
    }
    
    public final boolean isCurrentForToday(long now) {
        return false;
    }
    
    public final void clear() {
    }
    
    public final boolean hasStartupDelivered(@org.jetbrains.annotations.NotNull()
    java.lang.String dateKey) {
        return false;
    }
    
    public final void markStartupStarted(@org.jetbrains.annotations.NotNull()
    java.lang.String dateKey) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean tryMarkStartupStarted(@org.jetbrains.annotations.NotNull()
    java.lang.String dateKey) {
        return false;
    }
    
    public final boolean hasStartupStarted(@org.jetbrains.annotations.NotNull()
    java.lang.String dateKey) {
        return false;
    }
    
    public final void markStartupDelivered(@org.jetbrains.annotations.NotNull()
    java.lang.String dateKey) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/news/NewsBriefingStore$Companion;", "", "<init>", "()V", "PREFS", "", "KEY_BRIEFING", "KEY_HISTORY_PREFIX", "KEY_STARTUP_STARTED_PREFIX", "KEY_STARTUP_DELIVERED_PREFIX", "CACHE_TTL_MS", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}