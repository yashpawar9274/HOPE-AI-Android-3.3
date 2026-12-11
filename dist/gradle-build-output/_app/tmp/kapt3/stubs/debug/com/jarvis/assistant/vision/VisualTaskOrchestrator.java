package com.jarvis.assistant.vision;

/**
 * Visual Task Orchestrator.
 * Connects Gemini Live's visual tool calls to the Dual-Anchor Grounding Engine
 * and executes precise, closed-loop verified actions on the Android OS.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 V2\u00020\u0001:\u0001VB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010#J\b\u0010%\u001a\u00020\u001cH\u0002J\u000e\u0010&\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\'J0\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010,\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010-Jn\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020\u000b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u00102\u001a\u00020\u00162\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\b\b\u0002\u00105\u001a\u00020\u00162\b\b\u0002\u00106\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u00108JD\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020\u000b2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010<\u001a\u00020\u00162\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\tH\u0086@\u00a2\u0006\u0002\u0010=J\u0018\u0010>\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\u000bH\u0002J\u0018\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020B2\u0006\u0010?\u001a\u00020\u000bH\u0002J \u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020\u000b2\b\b\u0002\u0010E\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010#J\u0018\u0010I\u001a\u00020\u000b2\b\b\u0002\u0010J\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020\u000bH\u0002J\u001a\u0010O\u001a\u00020\u00162\u0006\u0010P\u001a\u00020\u000b2\b\u0010Q\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010R\u001a\u00020\u00162\u0006\u0010P\u001a\u00020\u000b2\b\u0010Q\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010S\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010T\u001a\u00020\u00162\b\u0010P\u001a\u0004\u0018\u00010UH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006W"}, d2 = {"Lcom/jarvis/assistant/vision/VisualTaskOrchestrator;", "", "groundingEngine", "Lcom/jarvis/assistant/vision/UiGroundingEngine;", "<init>", "(Lcom/jarvis/assistant/vision/UiGroundingEngine;)V", "screenCaptureManager", "Lcom/jarvis/assistant/vision/ScreenCaptureManager;", "consecutiveScrollCount", "", "lastScreenSignature", "", "duplicateSignatureCount", "lastClickTimestamp", "", "lastClickPhysicalX", "", "lastClickPhysicalY", "lastUnverifiedClickTarget", "lastUnverifiedClickScreen", "Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "mutateUi", "", "name", "operation", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordObservation", "", "service", "Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;", "summary", "runSpotifySmartSearch", "Lcom/jarvis/assistant/vision/TaskActionResult;", "goal", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runInstagramBulkUnlike", "resetScrollCount", "dispatchImmediateScreenFrame", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForUiState", "Lcom/jarvis/assistant/vision/UiWaitResult;", "previousSignature", "expectedPackage", "timeoutMs", "(Lcom/jarvis/assistant/automation/agent/ScreenSignature;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleClick", "targetName", "elementId", "description", "isToggle", "x", "y", "allowChromeMenuForSettings", "forbidAddingInstagramLike", "taskGoal", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleType", "text", "targetInputName", "submit", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyTextInTree", "snippet", "verifyTextInNode", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "handleScroll", "direction", "distance", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleKey", "key", "inspectScreen", "waitForContent", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureCurrentStateSummary", "isTogglePhrase", "phrase", "isSensitiveTarget", "target", "desc", "isClearSearchButton", "isBrowserSearchScreen", "isBrowserOverflowMenu", "Lcom/jarvis/assistant/vision/UiElementInfo;", "Companion", "app_debug"})
public final class VisualTaskOrchestrator {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.vision.UiGroundingEngine groundingEngine = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "VisualTaskOrchestrator";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.vision.VisualTaskOrchestrator instance;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.vision.ScreenCaptureManager screenCaptureManager = null;
    private int consecutiveScrollCount = 0;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastScreenSignature = "";
    private int duplicateSignatureCount = 0;
    private long lastClickTimestamp = 0L;
    private float lastClickPhysicalX = -1.0F;
    private float lastClickPhysicalY = -1.0F;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastUnverifiedClickTarget = "";
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.automation.agent.ScreenSignature lastUnverifiedClickScreen;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.vision.VisualTaskOrchestrator.Companion Companion = null;
    
    public VisualTaskOrchestrator(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.vision.UiGroundingEngine groundingEngine) {
        super();
    }
    
    private final java.lang.Object mutateUi(java.lang.String name, kotlin.jvm.functions.Function0<java.lang.Boolean> operation, kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final void recordObservation(com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService service, java.lang.String summary) {
    }
    
    /**
     * Runs Spotify's search-and-play path locally so the model need not request each step.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object runSpotifySmartSearch(@org.jetbrains.annotations.NotNull()
    java.lang.String goal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.TaskActionResult> $completion) {
        return null;
    }
    
    /**
     * Processes an Instagram liked-items list only when each visible Unlike control can be verified.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object runInstagramBulkUnlike(@org.jetbrains.annotations.NotNull()
    java.lang.String goal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.TaskActionResult> $completion) {
        return null;
    }
    
    private final void resetScrollCount() {
    }
    
    private final java.lang.Object dispatchImmediateScreenFrame(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Waits for accessibility changes and a stable, non-loading tree; polling is bounded fallback only.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object waitForUiState(@org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.automation.agent.ScreenSignature previousSignature, @org.jetbrains.annotations.Nullable()
    java.lang.String expectedPackage, long timeoutMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.UiWaitResult> $completion) {
        return null;
    }
    
    /**
     * Executes a precise visual click on the requested UI element.
     * Snaps to the exact hardware bounding box Rect from the accessibility tree.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object handleClick(@org.jetbrains.annotations.NotNull()
    java.lang.String targetName, @org.jetbrains.annotations.Nullable()
    java.lang.Integer elementId, @org.jetbrains.annotations.Nullable()
    java.lang.String description, boolean isToggle, @org.jetbrains.annotations.Nullable()
    java.lang.Integer x, @org.jetbrains.annotations.Nullable()
    java.lang.Integer y, boolean allowChromeMenuForSettings, boolean forbidAddingInstagramLike, @org.jetbrains.annotations.NotNull()
    java.lang.String taskGoal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.TaskActionResult> $completion) {
        return null;
    }
    
    /**
     * Types text into a search bar or input field with zero typos.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object handleType(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.Nullable()
    java.lang.String targetInputName, boolean submit, @org.jetbrains.annotations.Nullable()
    java.lang.Integer x, @org.jetbrains.annotations.Nullable()
    java.lang.Integer y, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.TaskActionResult> $completion) {
        return null;
    }
    
    private final boolean verifyTextInTree(com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService service, java.lang.String snippet) {
        return false;
    }
    
    private final boolean verifyTextInNode(android.view.accessibility.AccessibilityNodeInfo node, java.lang.String snippet) {
        return false;
    }
    
    /**
     * Performs a directional scroll with loop guard.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object handleScroll(@org.jetbrains.annotations.NotNull()
    java.lang.String direction, @org.jetbrains.annotations.NotNull()
    java.lang.String distance, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.TaskActionResult> $completion) {
        return null;
    }
    
    /**
     * Dispatches system navigation keys (back, home, recents).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object handleKey(@org.jetbrains.annotations.NotNull()
    java.lang.String key, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.vision.TaskActionResult> $completion) {
        return null;
    }
    
    /**
     * Inspects the current screen state in real time and returns a detailed summary
     * of the active foreground app, screen title, and visible content/elements.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object inspectScreen(boolean waitForContent, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    private final java.lang.String captureCurrentStateSummary(com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService service) {
        return null;
    }
    
    private final boolean isTogglePhrase(java.lang.String phrase) {
        return false;
    }
    
    private final boolean isSensitiveTarget(java.lang.String target, java.lang.String desc) {
        return false;
    }
    
    private final boolean isClearSearchButton(java.lang.String target, java.lang.String desc) {
        return false;
    }
    
    private final boolean isBrowserSearchScreen(com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService service) {
        return false;
    }
    
    private final boolean isBrowserOverflowMenu(com.jarvis.assistant.vision.UiElementInfo target) {
        return false;
    }
    
    public VisualTaskOrchestrator() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/vision/VisualTaskOrchestrator$Companion;", "", "<init>", "()V", "TAG", "", "instance", "Lcom/jarvis/assistant/vision/VisualTaskOrchestrator;", "getInstance", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.vision.VisualTaskOrchestrator getInstance() {
            return null;
        }
    }
}