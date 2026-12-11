package com.jarvis.assistant.task;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\n2\b\b\u0002\u0010\f\u001a\u00020\r\u00a8\u0006\u000e"}, d2 = {"Lcom/jarvis/assistant/task/TaskPriorityEngine;", "", "<init>", "()V", "rank", "", "Lcom/jarvis/assistant/task/RankedTask;", "tasks", "Lcom/jarvis/assistant/task/TaskEntity;", "dependenciesByTask", "", "", "nowMillis", "", "app_debug"})
public final class TaskPriorityEngine {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.task.TaskPriorityEngine INSTANCE = null;
    
    private TaskPriorityEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.RankedTask> rank(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskEntity> tasks, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> dependenciesByTask, long nowMillis) {
        return null;
    }
}