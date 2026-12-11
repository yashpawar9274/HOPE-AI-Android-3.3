package com.jarvis.assistant.clipboard;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001a\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u001a\u0010\u001f\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u0016J\u0006\u0010!\u001a\u00020\u0016J+\u0010\"\u001a\u00020\u00162\u001c\u0010#\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140%\u0012\u0006\u0012\u0004\u0018\u00010&0$H\u0002\u00a2\u0006\u0002\u0010\'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lcom/jarvis/assistant/clipboard/SmartClipboardViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "repository", "Lcom/jarvis/assistant/clipboard/ClipboardAIRepository;", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "<init>", "(Landroid/app/Application;Lcom/jarvis/assistant/clipboard/ClipboardAIRepository;Lcom/jarvis/assistant/data/preferences/AppPreferences;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/jarvis/assistant/clipboard/ClipboardUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "processingJob", "Lkotlinx/coroutines/Job;", "historyWarning", "", "load", "", "content", "Lcom/jarvis/assistant/clipboard/ClipboardContent;", "analyzeTextAutomatically", "", "analyzeText", "explainMore", "request", "Lcom/jarvis/assistant/clipboard/SmartClipboardRequest;", "analyzeImage", "cancelProcessing", "clear", "process", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)V", "Companion", "app_debug"})
public final class SmartClipboardViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.clipboard.ClipboardAIRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.AppPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.clipboard.ClipboardUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.clipboard.ClipboardUiState> state = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job processingJob;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String historyWarning;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String SENSITIVE_CONTENT_MESSAGE = "This looks like a password, verification code, or payment credential. HOPE kept it on your device.";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TOO_LARGE_CONTENT_MESSAGE = "This copied text is longer than 30,000 characters, so HOPE did not send it.";
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.clipboard.SmartClipboardViewModel.Companion Companion = null;
    
    public SmartClipboardViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.ClipboardAIRepository repository, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.preferences.AppPreferences preferences) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.clipboard.ClipboardUiState> getState() {
        return null;
    }
    
    public final void load(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.ClipboardContent content, boolean analyzeTextAutomatically) {
    }
    
    public final void analyzeText(boolean explainMore, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.SmartClipboardRequest request) {
    }
    
    public final void analyzeImage(boolean explainMore, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.clipboard.SmartClipboardRequest request) {
    }
    
    public final void cancelProcessing() {
    }
    
    public final void clear() {
    }
    
    private final void process(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.String>, ? extends java.lang.Object> action) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/clipboard/SmartClipboardViewModel$Companion;", "", "<init>", "()V", "SENSITIVE_CONTENT_MESSAGE", "", "TOO_LARGE_CONTENT_MESSAGE", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}