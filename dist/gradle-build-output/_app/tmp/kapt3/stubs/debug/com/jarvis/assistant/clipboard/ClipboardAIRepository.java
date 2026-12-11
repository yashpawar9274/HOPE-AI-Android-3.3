package com.jarvis.assistant.clipboard;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ4\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardAIRepository;", "", "gemini", "Lcom/jarvis/assistant/ai/GeminiTextGeneration;", "imageProcessor", "Lcom/jarvis/assistant/clipboard/ClipboardImageProcessor;", "<init>", "(Lcom/jarvis/assistant/ai/GeminiTextGeneration;Lcom/jarvis/assistant/clipboard/ClipboardImageProcessor;)V", "analyzeText", "", "text", "explainMore", "", "request", "Lcom/jarvis/assistant/clipboard/SmartClipboardRequest;", "(Ljava/lang/String;ZLcom/jarvis/assistant/clipboard/SmartClipboardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "analyzeImage", "uri", "Landroid/net/Uri;", "mimeType", "(Landroid/net/Uri;Ljava/lang/String;ZLcom/jarvis/assistant/clipboard/SmartClipboardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class ClipboardAIRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ai.GeminiTextGeneration gemini = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.clipboard.ClipboardImageProcessor imageProcessor = null;
    @java.lang.Deprecated()
    public static final int MAX_TEXT_LENGTH = 30000;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.clipboard.ClipboardAIRepository.Companion Companion = null;
    
    public ClipboardAIRepository(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.GeminiTextGeneration gemini, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.ClipboardImageProcessor imageProcessor) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object analyzeText(@org.jetbrains.annotations.NotNull()
    java.lang.String text, boolean explainMore, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.SmartClipboardRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object analyzeImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.Nullable()
    java.lang.String mimeType, boolean explainMore, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.SmartClipboardRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardAIRepository$Companion;", "", "<init>", "()V", "MAX_TEXT_LENGTH", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}