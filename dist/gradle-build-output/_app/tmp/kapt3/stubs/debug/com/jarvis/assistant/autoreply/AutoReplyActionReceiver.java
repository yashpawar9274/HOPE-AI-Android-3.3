package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/jarvis/assistant/autoreply/AutoReplyActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_debug"})
public final class AutoReplyActionReceiver extends android.content.BroadcastReceiver {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AutoReplyAction";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_PACKAGE = "auto_reply_package";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CONVERSATION = "auto_reply_conversation";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_ALLOWED = "auto_reply_allowed";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.AutoReplyActionReceiver.Companion Companion = null;
    
    public AutoReplyActionReceiver() {
        super();
    }
    
    @java.lang.Override()
    public void onReceive(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/autoreply/AutoReplyActionReceiver$Companion;", "", "<init>", "()V", "TAG", "", "EXTRA_PACKAGE", "EXTRA_CONVERSATION", "EXTRA_ALLOWED", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}