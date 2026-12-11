package com.jarvis.assistant.data.memory;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\t\u001a\u00020\nH\'J\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\f\u001a\u00020\nH\'J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u001c\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\u001d\u00c0\u0006\u0003"}, d2 = {"Lcom/jarvis/assistant/data/memory/MemoryDao;", "", "getAllMemoriesFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/jarvis/assistant/data/memory/MemoryEntity;", "getAllMemories", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMemoriesByCategoryFlow", "category", "", "searchMemoriesFlow", "query", "searchMemories", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMemory", "", "memory", "(Lcom/jarvis/assistant/data/memory/MemoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMemory", "", "deleteMemory", "deleteMemoryById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMemoriesByKeyword", "", "keyword", "clearAllMemories", "app_debug"})
@androidx.room.Dao()
public abstract interface MemoryDao {
    
    @androidx.room.Query(value = "SELECT * FROM memories ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.data.memory.MemoryEntity>> getAllMemoriesFlow();
    
    @androidx.room.Query(value = "SELECT * FROM memories ORDER BY timestamp DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllMemories(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.jarvis.assistant.data.memory.MemoryEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM memories WHERE category = :category ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.data.memory.MemoryEntity>> getMemoriesByCategoryFlow(@org.jetbrains.annotations.NotNull()
    java.lang.String category);
    
    @androidx.room.Query(value = "SELECT * FROM memories WHERE rawText LIKE \'%\' || :query || \'%\' OR `key` LIKE \'%\' || :query || \'%\' OR `value` LIKE \'%\' || :query || \'%\' ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.data.memory.MemoryEntity>> searchMemoriesFlow(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
    
    @androidx.room.Query(value = "SELECT * FROM memories WHERE rawText LIKE \'%\' || :query || \'%\' OR `key` LIKE \'%\' || :query || \'%\' OR `value` LIKE \'%\' || :query || \'%\' ORDER BY timestamp DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchMemories(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.jarvis.assistant.data.memory.MemoryEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertMemory(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryEntity memory, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateMemory(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryEntity memory, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteMemory(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.memory.MemoryEntity memory, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM memories WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteMemoryById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM memories WHERE rawText LIKE \'%\' || :keyword || \'%\' OR `key` LIKE \'%\' || :keyword || \'%\' OR `value` LIKE \'%\' || :keyword || \'%\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteMemoriesByKeyword(@org.jetbrains.annotations.NotNull()
    java.lang.String keyword, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "DELETE FROM memories")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearAllMemories(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}