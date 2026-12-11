package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b\u00c0\u0006\u0003"}, d2 = {"Lcom/jarvis/assistant/ai/TextGenerationEngine;", "", "generate", "", "systemInstruction", "context", "prompt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface TextGenerationEngine {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generate(@org.jetbrains.annotations.NotNull()
    java.lang.String systemInstruction, @org.jetbrains.annotations.NotNull()
    java.lang.String context, @org.jetbrains.annotations.NotNull()
    java.lang.String prompt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion);
}