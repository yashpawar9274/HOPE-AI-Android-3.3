package com.jarvis.assistant.news;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ6\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0016\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0017J.\u0010!\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010$J.\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010$J \u0010\'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010*\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0017X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/jarvis/assistant/news/StartupNewsBriefingManager;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "storeByContext", "Ljava/util/WeakHashMap;", "Landroid/content/Context;", "Lcom/jarvis/assistant/news/NewsBriefingStore;", "startupSkipped", "", "startupJob", "Lkotlinx/coroutines/Job;", "startIfNeeded", "", "context", "manualLatestNews", "skipStartupNews", "deliverNews", "now", "", "dateKey", "", "language", "requestId", "(Landroid/content/Context;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "greeting", "personaGreeting", "persona", "Lcom/jarvis/assistant/ai/AssistantPersona;", "period", "speak", "text", "utteranceId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speakFailure", "detail", "spokenText", "briefing", "Lcom/jarvis/assistant/news/NewsBriefing;", "generatedSummary", "TAG", "app_debug"})
public final class StartupNewsBriefingManager {
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.WeakHashMap<android.content.Context, com.jarvis.assistant.news.NewsBriefingStore> storeByContext = null;
    @kotlin.jvm.Volatile()
    private static volatile boolean startupSkipped = false;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile kotlinx.coroutines.Job startupJob;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "StartupNewsBriefing";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.news.StartupNewsBriefingManager INSTANCE = null;
    
    private StartupNewsBriefingManager() {
        super();
    }
    
    public final void startIfNeeded(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void manualLatestNews(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void skipStartupNews(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    private final java.lang.Object deliverNews(android.content.Context context, long now, java.lang.String dateKey, java.lang.String language, java.lang.String requestId, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final com.jarvis.assistant.news.NewsBriefingStore store(android.content.Context context) {
        return null;
    }
    
    private final java.lang.String greeting(android.content.Context context) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String personaGreeting(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.AssistantPersona persona, @org.jetbrains.annotations.NotNull()
    java.lang.String period) {
        return null;
    }
    
    private final java.lang.Object speak(android.content.Context context, java.lang.String text, java.lang.String language, java.lang.String utteranceId, kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final java.lang.Object speakFailure(android.content.Context context, java.lang.String language, java.lang.String detail, java.lang.String requestId, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String spokenText(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.news.NewsBriefing briefing, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    java.lang.String generatedSummary) {
        return null;
    }
}