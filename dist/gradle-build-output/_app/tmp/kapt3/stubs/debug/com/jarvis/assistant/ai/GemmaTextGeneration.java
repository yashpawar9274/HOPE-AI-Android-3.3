package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0014J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u001e\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0082@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001d\u00a8\u0006$"}, d2 = {"Lcom/jarvis/assistant/ai/GemmaTextGeneration;", "Lcom/jarvis/assistant/ai/TextGenerationEngine;", "context", "Landroid/content/Context;", "modelManager", "Lcom/jarvis/assistant/ai/GemmaModelManager;", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "<init>", "(Landroid/content/Context;Lcom/jarvis/assistant/ai/GemmaModelManager;Lcom/jarvis/assistant/data/preferences/AppPreferences;)V", "appContext", "kotlin.jvm.PlatformType", "engineMutex", "Lkotlinx/coroutines/sync/Mutex;", "engine", "Lcom/google/ai/edge/litertlm/Engine;", "activeConversation", "Lcom/google/ai/edge/litertlm/Conversation;", "load", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generate", "", "systemInstruction", "prompt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unload", "isLoaded", "", "()Z", "initializeWithFallbackLocked", "initializeLocked", "backend", "Lcom/jarvis/assistant/ai/GemmaBackend;", "(Lcom/jarvis/assistant/ai/GemmaBackend;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class GemmaTextGeneration implements com.jarvis.assistant.ai.TextGenerationEngine {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ai.GemmaModelManager modelManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.AppPreferences preferences = null;
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.sync.Mutex engineMutex = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.google.ai.edge.litertlm.Engine engine;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.google.ai.edge.litertlm.Conversation activeConversation;
    @java.lang.Deprecated()
    public static final long MIN_TOTAL_MEMORY_BYTES = 4294967296L;
    @java.lang.Deprecated()
    public static final long MIN_AVAILABLE_MEMORY_BYTES = 1363148800L;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.ai.GemmaTextGeneration.Companion Companion = null;
    
    public GemmaTextGeneration(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.GemmaModelManager modelManager, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.preferences.AppPreferences preferences) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object load(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object unload(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final boolean isLoaded() {
        return false;
    }
    
    private final java.lang.Object initializeWithFallbackLocked(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object initializeLocked(com.jarvis.assistant.ai.GemmaBackend backend, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/ai/GemmaTextGeneration$Companion;", "", "<init>", "()V", "MIN_TOTAL_MEMORY_BYTES", "", "MIN_AVAILABLE_MEMORY_BYTES", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}