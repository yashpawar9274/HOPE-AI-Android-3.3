package com.jarvis.assistant.autoreply;

/**
 * One-switch setup for HOPE Smart Auto-Reply.
 *
 * Turning it on enables every gate the reply pipeline checks (master switch, notification reading,
 * per-app reading and per-app reply switches, AI replies) for the supported chat apps, so the user
 * never has to create a rule or a template. Turning it off stops automatic sending immediately.
 * Safety checks stay active: sensitive-message skip, quiet hours, exclusions, daily limit,
 * per-chat cooldown, group-chat skip and duplicate protection.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ,\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/autoreply/SmartAutoReply;", "", "<init>", "()V", "TAG", "", "supportedPackages", "", "getSupportedPackages", "()Ljava/util/List;", "isEnabled", "", "context", "Landroid/content/Context;", "allPackages", "", "enable", "", "disable", "isGroupConversation", "packageName", "isGroupFlag", "conversationTitle", "", "latestSender", "app_debug"})
public final class SmartAutoReply {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "SmartAutoReply";
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> supportedPackages = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.SmartAutoReply INSTANCE = null;
    
    private SmartAutoReply() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getSupportedPackages() {
        return null;
    }
    
    public final boolean isEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    private final java.util.Set<java.lang.String> allPackages(android.content.Context context) {
        return null;
    }
    
    public final void enable(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void disable(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * True when the notification is a group chat (HOPE never auto-replies into groups).
     * WhatsApp may put a conversation title on 1:1 chats too, where the title is the contact
     * themselves; in a real group the title is the group name and differs from the person writing.
     */
    public final boolean isGroupConversation(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName, boolean isGroupFlag, @org.jetbrains.annotations.Nullable()
    java.lang.CharSequence conversationTitle, @org.jetbrains.annotations.Nullable()
    java.lang.CharSequence latestSender) {
        return false;
    }
}