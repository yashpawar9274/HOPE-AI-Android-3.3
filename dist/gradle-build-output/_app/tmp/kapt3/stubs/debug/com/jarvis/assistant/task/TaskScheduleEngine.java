package com.jarvis.assistant.task;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015JA\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001c0\u0007H\u0002\u00a2\u0006\u0002\u0010\u001dJ(\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0002R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020\u0013X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/jarvis/assistant/task/TaskScheduleEngine;", "", "<init>", "()V", "planDay", "Lcom/jarvis/assistant/task/DailyTaskPlan;", "tasks", "", "Lcom/jarvis/assistant/task/TaskEntity;", "date", "Ljava/time/LocalDate;", "zone", "Ljava/time/ZoneId;", "busyIntervals", "Lcom/jarvis/assistant/task/BusyInterval;", "dependenciesByTask", "", "", "nowMillis", "", "workdayStartHour", "", "workdayEndHour", "findSlot", "startAtMillis", "endAtMillis", "durationMillis", "occupied", "Lkotlin/Pair;", "(JJJLjava/util/List;)Ljava/lang/Long;", "overlaps", "", "start", "end", "otherStart", "otherEnd", "ACTIVE_STATUSES", "", "DEFAULT_DURATION_MINUTES", "MINUTE_MS", "app_debug"})
public final class TaskScheduleEngine {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> ACTIVE_STATUSES = null;
    private static final int DEFAULT_DURATION_MINUTES = 30;
    private static final long MINUTE_MS = 60000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.task.TaskScheduleEngine INSTANCE = null;
    
    private TaskScheduleEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.task.DailyTaskPlan planDay(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.TaskEntity> tasks, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    java.time.ZoneId zone, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.task.BusyInterval> busyIntervals, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> dependenciesByTask, long nowMillis, int workdayStartHour, int workdayEndHour) {
        return null;
    }
    
    private final java.lang.Long findSlot(long startAtMillis, long endAtMillis, long durationMillis, java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> occupied) {
        return null;
    }
    
    private final boolean overlaps(long start, long end, long otherStart, long otherEnd) {
        return false;
    }
}