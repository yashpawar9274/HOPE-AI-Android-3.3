package com.jarvis.assistant.vision;

/**
 * Dual-Anchor UI Grounding Engine.
 * Traverses Android's native Accessibility hierarchy and maps high-level
 * visual intents and spoken targets directly to hardware-accurate pixel bounding boxes.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0002J9\u0010\u000e\u001a\u0004\u0018\u00010\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0002\u0010\u0014J*\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u0013H\u0002J\u001e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013J \u0010\u001f\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0014\u0010 \u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010!\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006#"}, d2 = {"Lcom/jarvis/assistant/vision/UiGroundingEngine;", "", "<init>", "()V", "scanScreen", "", "Lcom/jarvis/assistant/vision/UiElementInfo;", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "labelMatchesName", "", "el", "queryLower", "", "findTargetElement", "elements", "targetName", "isToggleIntent", "elementId", "", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/Integer;)Lcom/jarvis/assistant/vision/UiElementInfo;", "extractScreenContext", "Lkotlin/Pair;", "collectNodeText", "node", "depth", "getSpatialPosition", "bounds", "Landroid/graphics/Rect;", "screenWidth", "screenHeight", "formatElementsSummary", "isGoogleFlowSurface", "isGoogleSearchResults", "Companion", "app_debug"})
public final class UiGroundingEngine {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "UiGroundingEngine";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.vision.UiGroundingEngine.Companion Companion = null;
    
    public UiGroundingEngine() {
        super();
    }
    
    /**
     * Extracts all interactive or descriptive elements currently visible on the screen.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.vision.UiElementInfo> scanScreen(@org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityNodeInfo root) {
        return null;
    }
    
    /**
     * True when the element's visible label plausibly matches what the model asked for.
     * A blank label (icon-only button) cannot be disproven, so it is accepted.
     */
    private final boolean labelMatchesName(com.jarvis.assistant.vision.UiElementInfo el, java.lang.String queryLower) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.vision.UiElementInfo findTargetElement(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.vision.UiElementInfo> elements, @org.jetbrains.annotations.NotNull()
    java.lang.String targetName, boolean isToggleIntent, @org.jetbrains.annotations.Nullable()
    java.lang.Integer elementId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Pair<java.lang.String, java.lang.String> extractScreenContext(@org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityNodeInfo root, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.vision.UiElementInfo> elements) {
        return null;
    }
    
    private final java.util.List<java.lang.String> collectNodeText(android.view.accessibility.AccessibilityNodeInfo node, int depth) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSpatialPosition(@org.jetbrains.annotations.NotNull()
    android.graphics.Rect bounds, int screenWidth, int screenHeight) {
        return null;
    }
    
    /**
     * Compact summary of visible interactive elements to attach to prompt or context.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatElementsSummary(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.vision.UiElementInfo> elements, @org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityNodeInfo root) {
        return null;
    }
    
    /**
     * Flow pages contain their own search and project controls; they are not web search results.
     */
    public final boolean isGoogleFlowSurface(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.vision.UiElementInfo> elements) {
        return false;
    }
    
    /**
     * Only call a page search results when its actual URL identifies a search query.
     */
    public final boolean isGoogleSearchResults(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.vision.UiElementInfo> elements) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/vision/UiGroundingEngine$Companion;", "", "<init>", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}