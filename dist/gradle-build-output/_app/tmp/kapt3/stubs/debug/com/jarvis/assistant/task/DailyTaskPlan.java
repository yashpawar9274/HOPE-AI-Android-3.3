package com.jarvis.assistant.task;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u001f"}, d2 = {"Lcom/jarvis/assistant/task/DailyTaskPlan;", "", "date", "Ljava/time/LocalDate;", "scheduled", "", "Lcom/jarvis/assistant/task/ProposedTaskSlot;", "conflicts", "Lcom/jarvis/assistant/task/TaskScheduleConflict;", "unscheduled", "Lcom/jarvis/assistant/task/TaskEntity;", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getScheduled", "()Ljava/util/List;", "getConflicts", "getUnscheduled", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class DailyTaskPlan {
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDate date = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jarvis.assistant.task.ProposedTaskSlot> scheduled = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jarvis.assistant.task.TaskScheduleConflict> conflicts = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jarvis.assistant.task.TaskEntity> unscheduled = null;
    
    public DailyTaskPlan(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.ProposedTaskSlot> scheduled, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskScheduleConflict> conflicts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskEntity> unscheduled) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDate getDate() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.ProposedTaskSlot> getScheduled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.TaskScheduleConflict> getConflicts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.TaskEntity> getUnscheduled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDate component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.ProposedTaskSlot> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.TaskScheduleConflict> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.task.TaskEntity> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.task.DailyTaskPlan copy(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.ProposedTaskSlot> scheduled, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskScheduleConflict> conflicts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskEntity> unscheduled) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}