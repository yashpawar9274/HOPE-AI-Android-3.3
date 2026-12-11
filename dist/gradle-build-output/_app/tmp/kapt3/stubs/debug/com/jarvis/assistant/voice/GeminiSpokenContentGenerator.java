package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\fJ&\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/jarvis/assistant/voice/GeminiSpokenContentGenerator;", "", "<init>", "()V", "summarizeNotification", "", "context", "Landroid/content/Context;", "appName", "sender", "message", "language", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "summarizeNews", "briefing", "Lcom/jarvis/assistant/news/NewsBriefing;", "(Landroid/content/Context;Lcom/jarvis/assistant/news/NewsBriefing;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_ANNOUNCEMENT_LENGTH", "", "MAX_NEWS_SUMMARY_LENGTH", "app_debug"})
public final class GeminiSpokenContentGenerator {
    private static final int MAX_ANNOUNCEMENT_LENGTH = 500;
    private static final int MAX_NEWS_SUMMARY_LENGTH = 1200;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.voice.GeminiSpokenContentGenerator INSTANCE = null;
    
    private GeminiSpokenContentGenerator() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object summarizeNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object summarizeNews(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.news.NewsBriefing briefing, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
}