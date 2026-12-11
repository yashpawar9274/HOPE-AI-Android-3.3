package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\u0005H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007J\b\u0010\t\u001a\u00020\u0005H\u0007J\b\u0010\n\u001a\u00020\u0005H\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0007J\b\u0010\f\u001a\u00020\u0005H\u0007J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/ai/AiRouterTest;", "", "<init>", "()V", "offlineModeNeverCallsCloud", "", "automaticModeUsesLocalWhenPrivacyDisablesCloud", "automaticModeUsesCloudWhenAllowedAndAvailable", "automaticModeFallsBackToLocalWhenCloudFails", "cloudCancellationDoesNotTriggerFallback", "onlineModeDoesNotFallBackToLocal", "downloadProgressIsBoundedAndExact", "pinnedGemmaArtifactHasExpectedMetadata", "router", "Lcom/jarvis/assistant/ai/AiRouter;", "cloud", "Lcom/jarvis/assistant/ai/AiRouterTest$RecordingEngine;", "local", "cloudAllowed", "", "online", "RecordingEngine", "app_debugUnitTest"})
public final class AiRouterTest {
    
    public AiRouterTest() {
        super();
    }
    
    @org.junit.Test()
    public final void offlineModeNeverCallsCloud() {
    }
    
    @org.junit.Test()
    public final void automaticModeUsesLocalWhenPrivacyDisablesCloud() {
    }
    
    @org.junit.Test()
    public final void automaticModeUsesCloudWhenAllowedAndAvailable() {
    }
    
    @org.junit.Test()
    public final void automaticModeFallsBackToLocalWhenCloudFails() {
    }
    
    @org.junit.Test()
    public final void cloudCancellationDoesNotTriggerFallback() {
    }
    
    @org.junit.Test()
    public final void onlineModeDoesNotFallBackToLocal() {
    }
    
    @org.junit.Test()
    public final void downloadProgressIsBoundedAndExact() {
    }
    
    @org.junit.Test()
    public final void pinnedGemmaArtifactHasExpectedMetadata() {
    }
    
    private final com.jarvis.assistant.ai.AiRouter router(com.jarvis.assistant.ai.AiRouterTest.RecordingEngine cloud, com.jarvis.assistant.ai.AiRouterTest.RecordingEngine local, boolean cloudAllowed, boolean online) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/ai/AiRouterTest$RecordingEngine;", "Lcom/jarvis/assistant/ai/TextGenerationEngine;", "response", "", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "value", "", "calls", "getCalls", "()I", "generate", "systemInstruction", "context", "prompt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debugUnitTest"})
    static final class RecordingEngine implements com.jarvis.assistant.ai.TextGenerationEngine {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String response = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Exception failure = null;
        private int calls = 0;
        
        public RecordingEngine(@org.jetbrains.annotations.NotNull()
        java.lang.String response, @org.jetbrains.annotations.Nullable()
        java.lang.Exception failure) {
            super();
        }
        
        public final int getCalls() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.Nullable()
        public java.lang.Object generate(@org.jetbrains.annotations.NotNull()
        java.lang.String systemInstruction, @org.jetbrains.annotations.NotNull()
        java.lang.String context, @org.jetbrains.annotations.NotNull()
        java.lang.String prompt, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
            return null;
        }
    }
}