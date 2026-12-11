package com.jarvis.assistant.ui.agent;

/**
 * Small task HUD owned by the foreground conversation service.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010*\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\u001aJ\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020,H\u0002J\b\u00101\u001a\u00020/H\u0002J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020\u001dH\u0002J\b\u00107\u001a\u00020/H\u0002J\b\u00108\u001a\u00020/H\u0002J\b\u00109\u001a\u00020/H\u0002J\u0018\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020\u001aH\u0002J\b\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006A"}, d2 = {"Lcom/jarvis/assistant/ui/agent/TaskProgressOverlay;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "windowManager", "Landroid/view/WindowManager;", "assetLoader", "Landroidx/webkit/WebViewAssetLoader;", "root", "Landroid/widget/FrameLayout;", "pill", "Landroid/widget/LinearLayout;", "header", "Landroid/widget/TextView;", "title", "progressText", "stepRows", "progress", "Landroid/widget/ProgressBar;", "avatar", "Landroid/webkit/WebView;", "params", "Landroid/view/WindowManager$LayoutParams;", "attached", "", "avatarMode", "loadedAvatar", "", "displayedTaskId", "downRawX", "", "downRawY", "startX", "", "startY", "currentEdge", "dragging", "lastTapAt", "", "touchSlop", "update", "snapshot", "Lcom/jarvis/assistant/automation/agent/AgentTaskSnapshot;", "showIdleAvatar", "remove", "", "render", "renderIdle", "handleOverlayTouch", "event", "Landroid/view/MotionEvent;", "applyEdge", "edge", "toggleAvatarMode", "applyMode", "clampPosition", "label", "size", "bold", "matchWrap", "Landroid/widget/LinearLayout$LayoutParams;", "dp", "value", "app_debug"})
public final class TaskProgressOverlay {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final android.view.WindowManager windowManager = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.webkit.WebViewAssetLoader assetLoader = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.FrameLayout root = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.LinearLayout pill = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.TextView header = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.TextView title = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.TextView progressText = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.LinearLayout stepRows = null;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.ProgressBar progress = null;
    @org.jetbrains.annotations.NotNull()
    private final android.webkit.WebView avatar = null;
    @org.jetbrains.annotations.NotNull()
    private final android.view.WindowManager.LayoutParams params = null;
    private boolean attached = false;
    private boolean avatarMode = true;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String loadedAvatar = "";
    @org.jetbrains.annotations.Nullable()
    private java.lang.String displayedTaskId;
    private float downRawX = 0.0F;
    private float downRawY = 0.0F;
    private int startX = 0;
    private int startY = 0;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String currentEdge = "";
    private boolean dragging = false;
    private long lastTapAt = 0L;
    private final int touchSlop = 0;
    
    public TaskProgressOverlay(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean update(@org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.automation.agent.AgentTaskSnapshot snapshot, boolean showIdleAvatar) {
        return false;
    }
    
    public final void remove() {
    }
    
    private final void render(com.jarvis.assistant.automation.agent.AgentTaskSnapshot snapshot) {
    }
    
    private final void renderIdle() {
    }
    
    private final boolean handleOverlayTouch(android.view.MotionEvent event) {
        return false;
    }
    
    private final void applyEdge(java.lang.String edge) {
    }
    
    private final void toggleAvatarMode() {
    }
    
    private final void applyMode() {
    }
    
    private final void clampPosition() {
    }
    
    private final android.widget.TextView label(float size, boolean bold) {
        return null;
    }
    
    private final android.widget.LinearLayout.LayoutParams matchWrap() {
        return null;
    }
    
    private final int dp(int value) {
        return 0;
    }
}