package com.jarvis.assistant.task;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 92\u00020\u0001:\u0003789B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u001d\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0082@\u00a2\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\u000f2\u0006\u0010\'\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010(J\u001e\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0018\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050#2\b\u00100\u001a\u0004\u0018\u00010!H\u0002J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0005H\u0002J\u0018\u00104\u001a\n \t*\u0004\u0018\u00010\u000f0\u000f2\u0006\u00105\u001a\u00020\u0005H\u0002J\u0018\u00106\u001a\n \t*\u0004\u0018\u00010\u000f0\u000f2\u0006\u00105\u001a\u00020\u0005H\u0002R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006:"}, d2 = {"Lcom/jarvis/assistant/task/TaskToolHandler;", "", "context", "Landroid/content/Context;", "ownerUid", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "appContext", "kotlin.jvm.PlatformType", "repository", "Lcom/jarvis/assistant/task/TaskRepository;", "calendarManager", "Lcom/jarvis/assistant/calendar/CalendarManager;", "execute", "Lorg/json/JSONObject;", "args", "userTurnText", "(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "parentTaskId", "addSubtask", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "update", "setStatus", "status", "updateProgress", "delete", "prioritize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "planDay", "serializeAll", "Lorg/json/JSONArray;", "tasks", "", "Lcom/jarvis/assistant/task/TaskEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serialize", "task", "(Lcom/jarvis/assistant/task/TaskEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseTimes", "Lcom/jarvis/assistant/task/TaskToolHandler$ParsedTimes;", "current", "normalizePriority", "value", "normalizeStatus", "readStringArray", "values", "isExplicitAffirmative", "", "text", "clarification", "message", "failure", "ParsedTimes", "PendingDelete", "Companion", "app_debug"})
public final class TaskToolHandler {
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.task.TaskRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.calendar.CalendarManager calendarManager = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String TAG = "TaskToolHandler";
    @java.lang.Deprecated()
    public static final long CONFIRMATION_WINDOW_MS = 120000L;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.jarvis.assistant.task.TaskToolHandler.PendingDelete> pendingDeletes = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.task.TaskToolHandler.Companion Companion = null;
    
    public TaskToolHandler(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String ownerUid) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object execute(@org.jetbrains.annotations.NotNull()
    org.json.JSONObject args, @org.jetbrains.annotations.NotNull()
    java.lang.String userTurnText, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object create(org.json.JSONObject args, java.lang.String parentTaskId, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object addSubtask(org.json.JSONObject args, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object list(org.json.JSONObject args, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object update(org.json.JSONObject args, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object setStatus(org.json.JSONObject args, java.lang.String status, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object updateProgress(org.json.JSONObject args, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object delete(org.json.JSONObject args, java.lang.String userTurnText, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object prioritize(kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object planDay(org.json.JSONObject args, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object serializeAll(java.util.List<com.jarvis.assistant.task.TaskEntity> tasks, kotlin.coroutines.Continuation<? super org.json.JSONArray> $completion) {
        return null;
    }
    
    private final java.lang.Object serialize(com.jarvis.assistant.task.TaskEntity task, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final com.jarvis.assistant.task.TaskToolHandler.ParsedTimes parseTimes(org.json.JSONObject args, com.jarvis.assistant.task.TaskEntity current) {
        return null;
    }
    
    private final java.lang.String normalizePriority(java.lang.String value) {
        return null;
    }
    
    private final java.lang.String normalizeStatus(java.lang.String value) {
        return null;
    }
    
    private final java.util.List<java.lang.String> readStringArray(org.json.JSONArray values) {
        return null;
    }
    
    private final boolean isExplicitAffirmative(java.lang.String text) {
        return false;
    }
    
    private final org.json.JSONObject clarification(java.lang.String message) {
        return null;
    }
    
    private final org.json.JSONObject failure(java.lang.String message) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/task/TaskToolHandler$Companion;", "", "<init>", "()V", "TAG", "", "CONFIRMATION_WINDOW_MS", "", "pendingDeletes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/jarvis/assistant/task/TaskToolHandler$PendingDelete;", "getPendingDeletes", "()Ljava/util/concurrent/ConcurrentHashMap;", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.jarvis.assistant.task.TaskToolHandler.PendingDelete> getPendingDeletes() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/task/TaskToolHandler$ParsedTimes;", "", "start", "", "deadline", "reminder", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getStart", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDeadline", "getReminder", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/jarvis/assistant/task/TaskToolHandler$ParsedTimes;", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    static final class ParsedTimes {
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long start = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long deadline = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long reminder = null;
        
        public ParsedTimes(@org.jetbrains.annotations.Nullable()
        java.lang.Long start, @org.jetbrains.annotations.Nullable()
        java.lang.Long deadline, @org.jetbrains.annotations.Nullable()
        java.lang.Long reminder) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getStart() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getDeadline() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getReminder() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.task.TaskToolHandler.ParsedTimes copy(@org.jetbrains.annotations.Nullable()
        java.lang.Long start, @org.jetbrains.annotations.Nullable()
        java.lang.Long deadline, @org.jetbrains.annotations.Nullable()
        java.lang.Long reminder) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/jarvis/assistant/task/TaskToolHandler$PendingDelete;", "", "requestText", "", "createdAtMillis", "", "<init>", "(Ljava/lang/String;J)V", "getRequestText", "()Ljava/lang/String;", "getCreatedAtMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class PendingDelete {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String requestText = null;
        private final long createdAtMillis = 0L;
        
        public PendingDelete(@org.jetbrains.annotations.NotNull()
        java.lang.String requestText, long createdAtMillis) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getRequestText() {
            return null;
        }
        
        public final long getCreatedAtMillis() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final long component2() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.task.TaskToolHandler.PendingDelete copy(@org.jetbrains.annotations.NotNull()
        java.lang.String requestText, long createdAtMillis) {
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
}