package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015J\u0016\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0005J\u001e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\fJ\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0005J\u001e\u0010 \u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0015J\u001e\u0010!\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010&\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u0015J \u0010(\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\fJ \u0010+\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020\fJ\"\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0.0$2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J*\u0010/\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0.0$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2 = {"Lcom/jarvis/assistant/autoreply/AutoReplyPreferences;", "", "<init>", "()V", "FILE_NAME", "", "KEY_ENABLED_APPS", "KEY_BLOCKED_CHATS", "KEY_SUBMITTED_REPLIES", "KEY_SMART_MODE", "SMART_INTRO_PREFIX", "SUBMITTED_REPLY_RETENTION_MILLIS", "", "MAX_SUBMITTED_REPLY_FINGERPRINTS", "", "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "isSmartModeEnabled", "", "setSmartModeEnabled", "", "enabled", "introducedAt", "chatKey", "setIntroducedAt", "at", "clearIntroductions", "isAppEnabled", "packageName", "setAppEnabled", "isChatAllowed", "conversation", "blockedChats", "", "Lcom/jarvis/assistant/autoreply/AutoReplyChat;", "setChatAllowed", "allowed", "wasReplySubmittedRecently", "fingerprint", "now", "recordReplySubmitted", "submittedAt", "readSubmittedReplies", "Lkotlin/Pair;", "saveSubmittedReplies", "entries", "app_debug"})
public final class AutoReplyPreferences {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FILE_NAME = "jarvis_auto_reply";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ENABLED_APPS = "enabled_apps";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BLOCKED_CHATS = "blocked_chats";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SUBMITTED_REPLIES = "submitted_reply_fingerprints";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SMART_MODE = "smart_mode_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String SMART_INTRO_PREFIX = "smart_intro_";
    private static final long SUBMITTED_REPLY_RETENTION_MILLIS = 86400000L;
    private static final int MAX_SUBMITTED_REPLY_FINGERPRINTS = 500;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.AutoReplyPreferences INSTANCE = null;
    
    private AutoReplyPreferences() {
        super();
    }
    
    private final android.content.SharedPreferences preferences(android.content.Context context) {
        return null;
    }
    
    /**
     * HOPE Smart Auto-Reply: one opt-in switch, no rule or template required. Off by default.
     */
    public final boolean isSmartModeEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    public final void setSmartModeEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean enabled) {
    }
    
    /**
     * When HOPE last introduced itself in a chat (survives app restarts, so it never re-introduces itself).
     */
    public final long introducedAt(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String chatKey) {
        return 0L;
    }
    
    public final void setIntroducedAt(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String chatKey, long at) {
    }
    
    public final void clearIntroductions(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final boolean isAppEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
        return false;
    }
    
    public final void setAppEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, boolean enabled) {
    }
    
    public final boolean isChatAllowed(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String conversation) {
        return false;
    }
    
    private final java.util.List<com.jarvis.assistant.autoreply.AutoReplyChat> blockedChats(android.content.Context context) {
        return null;
    }
    
    public final void setChatAllowed(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String conversation, boolean allowed) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean wasReplySubmittedRecently(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String fingerprint, long now) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void recordReplySubmitted(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String fingerprint, long submittedAt) {
    }
    
    private final java.util.List<kotlin.Pair<java.lang.String, java.lang.Long>> readSubmittedReplies(android.content.Context context) {
        return null;
    }
    
    private final void saveSubmittedReplies(android.content.Context context, java.util.List<kotlin.Pair<java.lang.String, java.lang.Long>> entries) {
    }
}