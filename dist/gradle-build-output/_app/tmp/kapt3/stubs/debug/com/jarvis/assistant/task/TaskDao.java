package com.jarvis.assistant.task;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\'J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ \u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u001e\u00a8\u0006\u001f\u00c0\u0006\u0003"}, d2 = {"Lcom/jarvis/assistant/task/TaskDao;", "", "observeTasks", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/jarvis/assistant/task/TaskEntity;", "ownerUid", "", "getTasks", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTask", "taskId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskById", "search", "query", "getSubtasks", "parentTaskId", "upsert", "", "task", "(Lcom/jarvis/assistant/task/TaskEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "getDependencies", "getDependents", "deleteDependencies", "insertDependencies", "dependencies", "Lcom/jarvis/assistant/task/TaskDependencyEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface TaskDao {
    
    @androidx.room.Query(value = "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid ORDER BY CASE WHEN deadlineAtMillis IS NULL THEN 1 ELSE 0 END, deadlineAtMillis, createdAtMillis DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jarvis.assistant.task.TaskEntity>> observeTasks(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid);
    
    @androidx.room.Query(value = "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid ORDER BY createdAtMillis DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTasks(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.jarvis.assistant.task.TaskEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid AND id = :taskId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTask(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.task.TaskEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM hope_tasks WHERE id = :taskId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTaskById(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.task.TaskEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid AND (title LIKE \'%\' || :query || \'%\' OR description LIKE \'%\' || :query || \'%\' OR notes LIKE \'%\' || :query || \'%\') ORDER BY CASE WHEN deadlineAtMillis IS NULL THEN 1 ELSE 0 END, deadlineAtMillis, createdAtMillis DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object search(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.jarvis.assistant.task.TaskEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid AND parentTaskId = :parentTaskId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSubtasks(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String parentTaskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.jarvis.assistant.task.TaskEntity>> $completion);
    
    @androidx.room.Upsert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsert(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.task.TaskEntity task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM hope_tasks WHERE ownerUid = :ownerUid AND id = :taskId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT dependsOnTaskId FROM hope_task_dependencies WHERE ownerUid = :ownerUid AND taskId = :taskId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDependencies(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
    
    @androidx.room.Query(value = "SELECT taskId FROM hope_task_dependencies WHERE ownerUid = :ownerUid AND dependsOnTaskId = :taskId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDependents(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
    
    @androidx.room.Query(value = "DELETE FROM hope_task_dependencies WHERE ownerUid = :ownerUid AND taskId = :taskId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteDependencies(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid, @org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertDependencies(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskDependencyEntity> dependencies, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}