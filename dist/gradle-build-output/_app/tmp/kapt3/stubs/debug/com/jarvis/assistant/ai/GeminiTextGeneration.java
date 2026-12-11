package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\rJ.\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0011J.\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0082@\u00a2\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0082@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/ai/GeminiTextGeneration;", "Lcom/jarvis/assistant/ai/TextGenerationEngine;", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lcom/jarvis/assistant/data/preferences/AppPreferences;Lokhttp3/OkHttpClient;)V", "generate", "", "systemInstruction", "context", "prompt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateWithImage", "mimeType", "base64Data", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateWithDocument", "generateFromBody", "apiKey", "bodyJson", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callModel", "model", "GeminiHttpException", "Companion", "app_debug"})
public final class GeminiTextGeneration implements com.jarvis.assistant.ai.TextGenerationEngine {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.AppPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    
    /**
     * Current Gemini text model IDs (checked against ai.google.dev, Oct 2026).
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> TEXT_MODELS = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile java.lang.String workingModel;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.ai.GeminiTextGeneration.Companion Companion = null;
    
    public GeminiTextGeneration(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.preferences.AppPreferences preferences, @org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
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
    public final java.lang.Object generateWithImage(@org.jetbrains.annotations.NotNull()
    java.lang.String systemInstruction, @org.jetbrains.annotations.NotNull()
    java.lang.String prompt, @org.jetbrains.annotations.NotNull()
    java.lang.String mimeType, @org.jetbrains.annotations.NotNull()
    java.lang.String base64Data, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateWithDocument(@org.jetbrains.annotations.NotNull()
    java.lang.String systemInstruction, @org.jetbrains.annotations.NotNull()
    java.lang.String prompt, @org.jetbrains.annotations.NotNull()
    java.lang.String mimeType, @org.jetbrains.annotations.NotNull()
    java.lang.String base64Data, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    private final java.lang.Object generateFromBody(java.lang.String apiKey, java.lang.String bodyJson, kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    private final java.lang.Object callModel(java.lang.String model, java.lang.String apiKey, java.lang.String bodyJson, kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/jarvis/assistant/ai/GeminiTextGeneration$Companion;", "", "<init>", "()V", "TEXT_MODELS", "", "", "getTEXT_MODELS", "()Ljava/util/List;", "workingModel", "getWorkingModel", "()Ljava/lang/String;", "setWorkingModel", "(Ljava/lang/String;)V", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Current Gemini text model IDs (checked against ai.google.dev, Oct 2026).
         */
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getTEXT_MODELS() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWorkingModel() {
            return null;
        }
        
        public final void setWorkingModel(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/jarvis/assistant/ai/GeminiTextGeneration$GeminiHttpException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "code", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "app_debug"})
    static final class GeminiHttpException extends java.lang.IllegalStateException {
        private final int code = 0;
        
        public GeminiHttpException(int code, @org.jetbrains.annotations.NotNull()
        java.lang.String message) {
            super();
        }
        
        public final int getCode() {
            return 0;
        }
    }
}