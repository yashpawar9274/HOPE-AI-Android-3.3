package com.jarvis.assistant.data.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ$\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0015\u001a\u00020\u0016J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/data/repository/ChatRepository;", "", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "currentOwnerUid", "Lkotlin/Function0;", "", "<init>", "(Lcom/jarvis/assistant/data/preferences/AppPreferences;Lkotlin/jvm/functions/Function0;)V", "_turns", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/jarvis/assistant/data/model/ChatTurn;", "turns", "Lkotlinx/coroutines/flow/StateFlow;", "getTurns", "()Lkotlinx/coroutines/flow/StateFlow;", "addTurn", "userText", "jarvisText", "engineName", "clearHistory", "", "currentUserTurns", "app_debug"})
public final class ChatRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.AppPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<java.lang.String> currentOwnerUid = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.jarvis.assistant.data.model.ChatTurn>> _turns = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.jarvis.assistant.data.model.ChatTurn>> turns = null;
    
    public ChatRepository(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.preferences.AppPreferences preferences, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.String> currentOwnerUid) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.jarvis.assistant.data.model.ChatTurn>> getTurns() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.Nullable()
    public final synchronized com.jarvis.assistant.data.model.ChatTurn addTurn(@org.jetbrains.annotations.NotNull()
    java.lang.String userText, @org.jetbrains.annotations.NotNull()
    java.lang.String jarvisText, @org.jetbrains.annotations.Nullable()
    java.lang.String engineName) {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void clearHistory() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.data.model.ChatTurn> currentUserTurns() {
        return null;
    }
}