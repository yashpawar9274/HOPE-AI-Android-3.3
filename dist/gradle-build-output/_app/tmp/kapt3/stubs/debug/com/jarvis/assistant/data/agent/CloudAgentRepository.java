package com.jarvis.assistant.data.agent;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00019B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0013J,\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u001aJ*\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010%J\u0016\u0010\'\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010%J\u0016\u0010(\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010%J&\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u00102J\u0016\u00103\u001a\u00020$2\u0006\u00104\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u00105J\u0010\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020$H\u0002J\u0010\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006:"}, d2 = {"Lcom/jarvis/assistant/data/agent/CloudAgentRepository;", "", "context", "Landroid/content/Context;", "config", "Lcom/jarvis/assistant/data/supabase/SupabasePublicConfig;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Lcom/jarvis/assistant/data/supabase/SupabasePublicConfig;Lokhttp3/OkHttpClient;)V", "appContext", "kotlin.jvm.PlatformType", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "isEnabledForCurrentUser", "", "setEnabled", "", "enabled", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTask", "Lcom/jarvis/assistant/data/agent/CloudAgentTask;", "objective", "", "sessionId", "idempotencyKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTask", "Lcom/jarvis/assistant/data/agent/CloudAgentTaskUpdate;", "taskId", "afterSequence", "", "limit", "", "(Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelTask", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseTask", "resumeTask", "finishTask", "submitToolResult", "tool", "Lcom/jarvis/assistant/data/agent/CloudAgentToolRequest;", "status", "Lcom/jarvis/assistant/data/agent/ToolResultStatus;", "result", "(Lcom/jarvis/assistant/data/agent/CloudAgentToolRequest;Lcom/jarvis/assistant/data/agent/ToolResultStatus;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTask", "operation", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "payload", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseTask", "value", "isUuid", "Companion", "app_debug"})
public final class CloudAgentRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.supabase.SupabasePublicConfig config = null;
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.data.preferences.AppPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.MediaType JSON_MEDIA_TYPE = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex UUID_PATTERN = null;
    @java.lang.Deprecated()
    public static final int MAX_OBJECTIVE_LENGTH = 4000;
    @java.lang.Deprecated()
    public static final int MAX_RESULT_LENGTH = 32000;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.data.agent.CloudAgentRepository.Companion Companion = null;
    
    public CloudAgentRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.supabase.SupabasePublicConfig config, @org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
    }
    
    public final boolean isEnabledForCurrentUser() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setEnabled(boolean enabled, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createTask(@org.jetbrains.annotations.NotNull()
    java.lang.String objective, @org.jetbrains.annotations.Nullable()
    java.lang.String sessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String idempotencyKey, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.data.agent.CloudAgentTask> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, long afterSequence, int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.data.agent.CloudAgentTaskUpdate> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object cancelTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object pauseTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resumeTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object finishTask(@org.jetbrains.annotations.NotNull()
    java.lang.String taskId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object submitToolResult(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.agent.CloudAgentToolRequest tool, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.data.agent.ToolResultStatus status, @org.jetbrains.annotations.NotNull()
    org.json.JSONObject result, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object updateTask(java.lang.String taskId, java.lang.String operation, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final java.lang.Object invoke(org.json.JSONObject payload, kotlin.coroutines.Continuation<? super org.json.JSONObject> $completion) {
        return null;
    }
    
    private final com.jarvis.assistant.data.agent.CloudAgentTask parseTask(org.json.JSONObject value) {
        return null;
    }
    
    private final boolean isUuid(java.lang.String value) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/jarvis/assistant/data/agent/CloudAgentRepository$Companion;", "", "<init>", "()V", "JSON_MEDIA_TYPE", "Lokhttp3/MediaType;", "getJSON_MEDIA_TYPE", "()Lokhttp3/MediaType;", "UUID_PATTERN", "Lkotlin/text/Regex;", "getUUID_PATTERN", "()Lkotlin/text/Regex;", "MAX_OBJECTIVE_LENGTH", "", "MAX_RESULT_LENGTH", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final okhttp3.MediaType getJSON_MEDIA_TYPE() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlin.text.Regex getUUID_PATTERN() {
            return null;
        }
    }
}