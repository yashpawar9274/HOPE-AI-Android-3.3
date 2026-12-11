package com.jarvis.assistant.clipboard;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardAccessNotification;", "", "<init>", "()V", "CHANNEL_ID", "", "NOTIFICATION_ID", "", "show", "", "context", "Landroid/content/Context;", "request", "Lcom/jarvis/assistant/clipboard/SmartClipboardRequest;", "app_debug"})
public final class ClipboardAccessNotification {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "smart_clipboard_access";
    private static final int NOTIFICATION_ID = 7104;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.clipboard.ClipboardAccessNotification INSTANCE = null;
    
    private ClipboardAccessNotification() {
        super();
    }
    
    public final boolean show(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.SmartClipboardRequest request) {
        return false;
    }
}