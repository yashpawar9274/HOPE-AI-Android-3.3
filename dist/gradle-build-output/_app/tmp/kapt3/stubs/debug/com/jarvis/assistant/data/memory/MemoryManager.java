package com.jarvis.assistant.data.memory;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u0000 02\u00020\u0001:\u00010B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u0016\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\"J\u000e\u0010%\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010&J\u000e\u0010\'\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010&J\u0006\u0010(\u001a\u00020\u001cJ\u000e\u0010)\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010&J\u000e\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001cJ\u000e\u0010,\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u001cJ\u000e\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001cJ\u000e\u0010/\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2 = {"Lcom/jarvis/assistant/data/memory/MemoryManager;", "", "repository", "Lcom/jarvis/assistant/data/memory/MemoryRepository;", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "chatRepository", "Lcom/jarvis/assistant/data/repository/ChatRepository;", "cloudMemoryRepository", "Lcom/jarvis/assistant/data/memory/CloudMemoryRepository;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/jarvis/assistant/data/memory/MemoryRepository;Lcom/jarvis/assistant/data/preferences/AppPreferences;Lcom/jarvis/assistant/data/repository/ChatRepository;Lcom/jarvis/assistant/data/memory/CloudMemoryRepository;Lkotlinx/coroutines/CoroutineScope;)V", "_shortTermHistory", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/jarvis/assistant/data/model/ChatTurn;", "shortTermHistory", "Lkotlinx/coroutines/flow/StateFlow;", "getShortTermHistory", "()Lkotlinx/coroutines/flow/StateFlow;", "shortTermSummary", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "addShortTermTurn", "", "userText", "", "jarvisText", "clearShortTermMemory", "getShortTermContextSummary", "rememberFact", "rawInput", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forgetFact", "query", "getWhatDoYouRemember", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBirthdayResponse", "getFavoriteSongResponse", "getRoutineResponse", "trackSongPlay", "rawQuery", "resolveSongQuery", "learnPreferencesFromConversation", "userSpeech", "getSystemPromptContext", "Companion", "app_debug"})
public final class MemoryManager {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.memory.MemoryRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.AppPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.repository.ChatRepository chatRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.memory.CloudMemoryRepository cloudMemoryRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "MemoryManager";
    private static final int MAX_SHORT_TERM_TURNS = 30;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex LOCATION_CONTEXT_PATTERN = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.jarvis.assistant.data.model.ChatTurn>> _shortTermHistory = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.jarvis.assistant.data.model.ChatTurn>> shortTermHistory = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.StringBuilder shortTermSummary = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.data.memory.MemoryManager.Companion Companion = null;
    
    public MemoryManager(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryRepository repository, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.preferences.AppPreferences preferences, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.repository.ChatRepository chatRepository, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.CloudMemoryRepository cloudMemoryRepository, @org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope scope) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.jarvis.assistant.data.model.ChatTurn>> getShortTermHistory() {
        return null;
    }
    
    public final void addShortTermTurn(@org.jetbrains.annotations.NotNull()
    java.lang.String userText, @org.jetbrains.annotations.NotNull()
    java.lang.String jarvisText) {
    }
    
    public final void clearShortTermMemory() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getShortTermContextSummary() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object rememberFact(@org.jetbrains.annotations.NotNull()
    java.lang.String rawInput, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object forgetFact(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getWhatDoYouRemember(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBirthdayResponse(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFavoriteSongResponse() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getRoutineResponse(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    public final void trackSongPlay(@org.jetbrains.annotations.NotNull()
    java.lang.String rawQuery) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String resolveSongQuery(@org.jetbrains.annotations.NotNull()
    java.lang.String rawQuery) {
        return null;
    }
    
    /**
     * Expanded Semantic Learning Engine: Extracts personal facts, preferences, routines,
     * relationships, and knowledge from spoken user conversation in English and Hinglish.
     * Everything learned is immediately committed to Room Database (MemoryRepository).
     */
    public final void learnPreferencesFromConversation(@org.jetbrains.annotations.NotNull()
    java.lang.String userSpeech) {
    }
    
    /**
     * Builds the complete prompt context for Gemini Live.
     * Contains:
     * 1. Core Profile
     * 2. All categorized Room database memories (persistent across restarts)
     * 3. Recent 15 conversation turns across sessions (persistent dialogue memory)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSystemPromptContext(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/data/memory/MemoryManager$Companion;", "", "<init>", "()V", "TAG", "", "MAX_SHORT_TERM_TURNS", "", "LOCATION_CONTEXT_PATTERN", "Lkotlin/text/Regex;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}