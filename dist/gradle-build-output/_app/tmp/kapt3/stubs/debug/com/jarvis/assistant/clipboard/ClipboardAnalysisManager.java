package com.jarvis.assistant.clipboard;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardAnalysisManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "clipboard", "Landroid/content/ClipboardManager;", "detector", "Lcom/jarvis/assistant/clipboard/ClipboardContentDetector;", "readCurrentClip", "Lcom/jarvis/assistant/clipboard/ClipboardReadResult;", "activity", "Landroid/app/Activity;", "Companion", "app_debug"})
public final class ClipboardAnalysisManager {
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.ClipboardManager clipboard = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.clipboard.ClipboardContentDetector detector = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.clipboard.ClipboardAnalysisManager.Companion Companion = null;
    
    public ClipboardAnalysisManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.clipboard.ClipboardReadResult readCurrentClip(@org.jetbrains.annotations.Nullable()
    android.app.Activity activity) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardAnalysisManager$Companion;", "", "<init>", "()V", "intentFor", "Landroid/content/Intent;", "content", "Lcom/jarvis/assistant/clipboard/ClipboardContent;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.content.Intent intentFor(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.clipboard.ClipboardContent content) {
            return null;
        }
    }
}