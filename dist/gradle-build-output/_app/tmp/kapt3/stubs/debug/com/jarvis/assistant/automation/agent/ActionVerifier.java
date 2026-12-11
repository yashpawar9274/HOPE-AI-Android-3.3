package com.jarvis.assistant.automation.agent;

/**
 * Closed-loop action verification engine.
 * Never assumes an action succeeded just because a gesture or API call returned true.
 * Performs rigorous before/after state comparison.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ(\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/automation/agent/ActionVerifier;", "", "<init>", "()V", "TAG", "", "verifyTyping", "Lcom/jarvis/assistant/automation/agent/VerificationResult;", "service", "Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;", "targetRect", "Landroid/graphics/Rect;", "expectedText", "retries", "", "(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyClick", "preSignature", "Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "waitMs", "", "(Lcom/jarvis/assistant/automation/agent/ScreenSignature;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyScroll", "postSignature", "app_debug"})
public final class ActionVerifier {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "ActionVerifier";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.agent.ActionVerifier INSTANCE = null;
    
    private ActionVerifier() {
        super();
    }
    
    /**
     * Verifies that typing actually inserted the expected text into the target input field.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object verifyTyping(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService service, @org.jetbrains.annotations.Nullable()
    android.graphics.Rect targetRect, @org.jetbrains.annotations.NotNull()
    java.lang.String expectedText, int retries, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.automation.agent.VerificationResult> $completion) {
        return null;
    }
    
    /**
     * Verifies that a click caused a measurable UI state change.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object verifyClick(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.ScreenSignature preSignature, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService service, long waitMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.automation.agent.VerificationResult> $completion) {
        return null;
    }
    
    /**
     * Verifies that a scroll produced new visible items or reached the end of list.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.automation.agent.VerificationResult verifyScroll(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.ScreenSignature preSignature, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.ScreenSignature postSignature) {
        return null;
    }
}