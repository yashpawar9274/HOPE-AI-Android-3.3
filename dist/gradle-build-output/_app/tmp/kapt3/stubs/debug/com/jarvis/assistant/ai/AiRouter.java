package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\b\t\u0010\nJ.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/ai/AiRouter;", "", "cloud", "Lcom/jarvis/assistant/ai/TextGenerationEngine;", "local", "cloudAvailable", "Lkotlin/Function0;", "", "cloudAllowedInAutomatic", "<init>", "(Lcom/jarvis/assistant/ai/TextGenerationEngine;Lcom/jarvis/assistant/ai/TextGenerationEngine;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "generate", "Lcom/jarvis/assistant/ai/AiResponse;", "mode", "Lcom/jarvis/assistant/ai/AiMode;", "systemInstruction", "", "context", "prompt", "(Lcom/jarvis/assistant/ai/AiMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateAutomatically", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class AiRouter {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ai.TextGenerationEngine cloud = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ai.TextGenerationEngine local = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> cloudAvailable = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> cloudAllowedInAutomatic = null;
    
    public AiRouter(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.TextGenerationEngine cloud, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.TextGenerationEngine local, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Boolean> cloudAvailable, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Boolean> cloudAllowedInAutomatic) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generate(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.AiMode mode, @org.jetbrains.annotations.NotNull()
    java.lang.String systemInstruction, @org.jetbrains.annotations.NotNull()
    java.lang.String context, @org.jetbrains.annotations.NotNull()
    java.lang.String prompt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.ai.AiResponse> $completion) {
        return null;
    }
    
    private final java.lang.Object generateAutomatically(java.lang.String systemInstruction, java.lang.String context, java.lang.String prompt, kotlin.coroutines.Continuation<? super com.jarvis.assistant.ai.AiResponse> $completion) {
        return null;
    }
}