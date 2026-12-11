package com.jarvis.assistant.automation.agent;

/**
 * Authoritative in-process state for the active, user-requested accessibility task.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0005]^_`aB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0005J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u001b\u001a\u00020\u001cJ4\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00052\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100!\u0012\u0006\u0012\u0004\u0018\u00010\u00010 H\u0086@\u00a2\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%J&\u0010&\u001a\u00020\u001c2\b\u0010\'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005J\u001e\u0010+\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0010J\u0006\u0010.\u001a\u00020\u001cJ\u001a\u0010/\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0005J\u0006\u00101\u001a\u00020\u0010J\u0006\u00102\u001a\u00020\u0010J\u0006\u00103\u001a\u00020\u0010J\u0006\u00104\u001a\u00020\u0010J\u000e\u00105\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u00106J^\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2F\u0010;\u001aB\b\u0001\u0012\u0013\u0012\u00110:\u00a2\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100!\u0012\u0006\u0012\u0004\u0018\u00010\u00010<H\u0086@\u00a2\u0006\u0002\u0010AJ\u0016\u0010B\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0010J\u0016\u0010D\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0005J\u0014\u0010H\u001a\u00020\u001c2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050JJ\u0018\u0010K\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020%J\u001e\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0010J\u0018\u0010O\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u00052\b\b\u0002\u0010P\u001a\u00020\u0010J\u001e\u0010Q\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0010J\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050J2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0018\u0010S\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010T\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u0005H\u0002J\u0010\u0010U\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020\u0007H\u0002J\u0018\u0010W\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020\u00072\u0006\u0010X\u001a\u00020YH\u0002J\u0012\u0010Z\u001a\u00020\u001c2\b\u0010V\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010[\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020\u0007H\u0002J\u000e\u0010\\\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006b"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskEngine;", "", "<init>", "()V", "TAG", "", "active", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$Context;", "_taskState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/jarvis/assistant/automation/agent/AgentTaskSnapshot;", "taskState", "Lkotlinx/coroutines/flow/StateFlow;", "getTaskState", "()Lkotlinx/coroutines/flow/StateFlow;", "_isPaused", "", "isPaused", "_controlRevision", "", "resumeObservationRequired", "executionLoopMutex", "Lkotlinx/coroutines/sync/Mutex;", "begin", "goal", "scope", "current", "resetForSession", "", "executeUiMutation", "action", "operation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setState", "state", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$State;", "observe", "signature", "Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "packageName", "summary", "recordAction", "result", "verified", "requestCancellation", "finish", "reason", "isCancelled", "pauseTask", "resumeTask", "resumeAfterUserInput", "awaitIfRunnable", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAutonomousLoop", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$LoopOutcome;", "maxIterations", "", "step", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "iteration", "task", "(ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markItemProcessed", "identity", "recordCompletionEvidence", "evidence", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$CompletionEvidence;", "detail", "replacePlan", "titles", "", "updateActivity", "activity", "completeStepByTitle", "title", "failCurrentStep", "blocked", "recordVerifiedStep", "planTitles", "planDescription", "expectedResult", "startNextReady", "context", "replaceStep", "updated", "Lcom/jarvis/assistant/automation/agent/TaskPlanStep;", "publishIfCurrent", "publish", "normalize", "State", "TaskScope", "CompletionEvidence", "LoopOutcome", "Context", "app_debug"})
public final class AgentTaskEngine {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AgentTaskEngine";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.automation.agent.AgentTaskEngine.Context active;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.automation.agent.AgentTaskSnapshot> _taskState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.automation.agent.AgentTaskSnapshot> taskState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isPaused = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isPaused = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> _controlRevision = null;
    @kotlin.jvm.Volatile()
    private static volatile boolean resumeObservationRequired = false;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.sync.Mutex executionLoopMutex = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.agent.AgentTaskEngine INSTANCE = null;
    
    private AgentTaskEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.automation.agent.AgentTaskSnapshot> getTaskState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isPaused() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized com.jarvis.assistant.automation.agent.AgentTaskEngine.Context begin(@org.jetbrains.annotations.NotNull()
    java.lang.String goal, @org.jetbrains.annotations.NotNull()
    java.lang.String scope) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.automation.agent.AgentTaskEngine.Context current() {
        return null;
    }
    
    /**
     * Clears task state when a live HOPE session is explicitly stopped or restarted.
     */
    @kotlin.jvm.Synchronized()
    public final synchronized void resetForSession() {
    }
    
    /**
     * The single task-owned gate for every serialized accessibility/UI mutation.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object executeUiMutation(@org.jetbrains.annotations.NotNull()
    java.lang.String action, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> operation, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void setState(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.AgentTaskEngine.State state) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void observe(@org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.automation.agent.ScreenSignature signature, @org.jetbrains.annotations.Nullable()
    java.lang.String packageName, @org.jetbrains.annotations.Nullable()
    java.lang.String summary) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void recordAction(@org.jetbrains.annotations.NotNull()
    java.lang.String action, @org.jetbrains.annotations.NotNull()
    java.lang.String result, boolean verified) {
    }
    
    public final void requestCancellation() {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean finish(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.AgentTaskEngine.State state, @org.jetbrains.annotations.Nullable()
    java.lang.String reason) {
        return false;
    }
    
    public final boolean isCancelled() {
        return false;
    }
    
    public final boolean pauseTask() {
        return false;
    }
    
    public final boolean resumeTask() {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean resumeAfterUserInput() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object awaitIfRunnable(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    /**
     * One engine-owned, non-recursive loop for an app-side deterministic workflow.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object runAutonomousLoop(int maxIterations, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.jarvis.assistant.automation.agent.AgentTaskEngine.Context, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> step, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jarvis.assistant.automation.agent.AgentTaskEngine.LoopOutcome> $completion) {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean markItemProcessed(@org.jetbrains.annotations.NotNull()
    java.lang.String identity, boolean verified) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void recordCompletionEvidence(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence evidence, @org.jetbrains.annotations.NotNull()
    java.lang.String detail) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void replacePlan(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> titles) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void updateActivity(@org.jetbrains.annotations.NotNull()
    java.lang.String activity, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.AgentTaskEngine.State state) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean completeStepByTitle(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String result, boolean verified) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void failCurrentStep(@org.jetbrains.annotations.NotNull()
    java.lang.String reason, boolean blocked) {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void recordVerifiedStep(@org.jetbrains.annotations.NotNull()
    java.lang.String action, @org.jetbrains.annotations.NotNull()
    java.lang.String result, boolean verified) {
    }
    
    private final java.util.List<java.lang.String> planTitles(java.lang.String goal) {
        return null;
    }
    
    private final java.lang.String planDescription(java.lang.String title, java.lang.String goal) {
        return null;
    }
    
    private final java.lang.String expectedResult(java.lang.String title) {
        return null;
    }
    
    private final void startNextReady(com.jarvis.assistant.automation.agent.AgentTaskEngine.Context context) {
    }
    
    private final void replaceStep(com.jarvis.assistant.automation.agent.AgentTaskEngine.Context context, com.jarvis.assistant.automation.agent.TaskPlanStep updated) {
    }
    
    @kotlin.jvm.Synchronized()
    private final synchronized void publishIfCurrent(com.jarvis.assistant.automation.agent.AgentTaskEngine.Context context) {
    }
    
    private final void publish(com.jarvis.assistant.automation.agent.AgentTaskEngine.Context context) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String normalize(@org.jetbrains.annotations.NotNull()
    java.lang.String goal) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$CompletionEvidence;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "VERIFIED_GOAL", "TARGET_NOT_FOUND", "END_REACHED", "NO_PROGRESS", "LOADING", "NEEDS_LOGIN", "AMBIGUOUS", "SAFETY_LIMIT", "CANCELLED", "app_debug"})
    public static enum CompletionEvidence {
        /*public static final*/ UNKNOWN /* = new UNKNOWN() */,
        /*public static final*/ VERIFIED_GOAL /* = new VERIFIED_GOAL() */,
        /*public static final*/ TARGET_NOT_FOUND /* = new TARGET_NOT_FOUND() */,
        /*public static final*/ END_REACHED /* = new END_REACHED() */,
        /*public static final*/ NO_PROGRESS /* = new NO_PROGRESS() */,
        /*public static final*/ LOADING /* = new LOADING() */,
        /*public static final*/ NEEDS_LOGIN /* = new NEEDS_LOGIN() */,
        /*public static final*/ AMBIGUOUS /* = new AMBIGUOUS() */,
        /*public static final*/ SAFETY_LIMIT /* = new SAFETY_LIMIT() */,
        /*public static final*/ CANCELLED /* = new CANCELLED() */;
        
        CompletionEvidence() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence> getEntries() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bz\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u0016\u0012\b\b\u0002\u0010$\u001a\u00020\u0016\u0012\b\b\u0002\u0010%\u001a\u00020\u0016\u0012\b\b\u0002\u0010&\u001a\u00020\u0016\u0012\b\b\u0002\u0010\'\u001a\u00020\u0016\u0012\b\b\u0002\u0010(\u001a\u00020\n\u0012\b\b\u0002\u0010)\u001a\u00020\n\u0012\b\b\u0002\u0010*\u001a\u00020+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010-\u001a\u00020.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00100\u001a\u00020\u001e\u00a2\u0006\u0004\b1\u00102J\t\u0010\u007f\u001a\u00020\u0003H\u00c6\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003H\u00c6\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003H\u00c6\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0007H\u00c6\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0003H\u00c6\u0003J\n\u0010\u0084\u0001\u001a\u00020\nH\u00c6\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u00c6\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u00c6\u0003J\u0010\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u00c6\u0003J\u0010\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH\u00c6\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0016H\u00c6\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019H\u00c6\u0003J\u0010\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019H\u00c6\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\n\u0010\u0093\u0001\u001a\u00020\u001eH\u00c6\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010!H\u00c6\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010!H\u00c6\u0003J\n\u0010\u0097\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u0099\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u009a\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u009b\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u009c\u0001\u001a\u00020\nH\u00c6\u0003J\n\u0010\u009d\u0001\u001a\u00020\nH\u00c6\u0003J\n\u0010\u009e\u0001\u001a\u00020+H\u00c6\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\n\u0010\u00a0\u0001\u001a\u00020.H\u00c6\u0003J\f\u0010\u00a1\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\n\u0010\u00a2\u0001\u001a\u00020\u001eH\u00c6\u0003J\u00ae\u0003\u0010\u00a3\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010#\u001a\u00020\u00162\b\b\u0002\u0010$\u001a\u00020\u00162\b\b\u0002\u0010%\u001a\u00020\u00162\b\b\u0002\u0010&\u001a\u00020\u00162\b\b\u0002\u0010\'\u001a\u00020\u00162\b\b\u0002\u0010(\u001a\u00020\n2\b\b\u0002\u0010)\u001a\u00020\n2\b\b\u0002\u0010*\u001a\u00020+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00100\u001a\u00020\u001eH\u00c6\u0001J\u0015\u0010\u00a4\u0001\u001a\u00020\u001e2\t\u0010\u00a5\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\n\u0010\u00a6\u0001\u001a\u00020\u0016H\u00d6\u0001J\n\u0010\u00a7\u0001\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u00104R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u00104\"\u0004\b=\u0010>R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b?\u00104\"\u0004\b@\u0010>R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bC\u00104\"\u0004\bD\u0010>R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010BR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010BR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010BR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bH\u00104\"\u0004\bI\u0010>R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bN\u00104\"\u0004\bO\u0010>R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u0010QR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bS\u00104\"\u0004\bT\u0010>R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bU\u00104\"\u0004\bV\u0010>R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b[\u00104\"\u0004\b\\\u0010>R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010\"\u001a\u0004\u0018\u00010!X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\ba\u0010^\"\u0004\bb\u0010`R\u001a\u0010#\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bc\u0010K\"\u0004\bd\u0010MR\u001a\u0010$\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\be\u0010K\"\u0004\bf\u0010MR\u001a\u0010%\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bg\u0010K\"\u0004\bh\u0010MR\u001a\u0010&\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bi\u0010K\"\u0004\bj\u0010MR\u001a\u0010\'\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bk\u0010K\"\u0004\bl\u0010MR\u0011\u0010(\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\bm\u0010;R\u001a\u0010)\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bn\u0010;\"\u0004\bo\u0010pR\u001a\u0010*\u001a\u00020+X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001c\u0010,\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bu\u00104\"\u0004\bv\u0010>R\u001a\u0010-\u001a\u00020.X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u001c\u0010/\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b{\u00104\"\u0004\b|\u0010>R\u001a\u00100\u001a\u00020\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b}\u0010X\"\u0004\b~\u0010Z\u00a8\u0006\u00a8\u0001"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$Context;", "", "taskId", "", "originalGoal", "normalizedGoal", "taskScope", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$TaskScope;", "origin", "actionGeneration", "", "currentApp", "targetApp", "plan", "", "currentStep", "completedSteps", "pendingSteps", "steps", "Lcom/jarvis/assistant/automation/agent/TaskPlanStep;", "currentStepId", "recoveryCount", "", "finalVerificationResult", "processedItemIds", "", "processedItemSignatures", "lastAction", "lastActionResult", "lastActionVerified", "", "lastObservation", "currentScreenSignature", "Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "previousScreenSignature", "retryCount", "actionRetryCount", "scrollCount", "noProgressCount", "consecutiveFailureCount", "startTime", "lastProgressTime", "status", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$State;", "failureReason", "completionEvidence", "Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$CompletionEvidence;", "completionEvidenceDetail", "cancellationRequested", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$TaskScope;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/jarvis/assistant/automation/agent/ScreenSignature;Lcom/jarvis/assistant/automation/agent/ScreenSignature;IIIIIJJLcom/jarvis/assistant/automation/agent/AgentTaskEngine$State;Ljava/lang/String;Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$CompletionEvidence;Ljava/lang/String;Z)V", "getTaskId", "()Ljava/lang/String;", "getOriginalGoal", "getNormalizedGoal", "getTaskScope", "()Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$TaskScope;", "getOrigin", "getActionGeneration", "()J", "getCurrentApp", "setCurrentApp", "(Ljava/lang/String;)V", "getTargetApp", "setTargetApp", "getPlan", "()Ljava/util/List;", "getCurrentStep", "setCurrentStep", "getCompletedSteps", "getPendingSteps", "getSteps", "getCurrentStepId", "setCurrentStepId", "getRecoveryCount", "()I", "setRecoveryCount", "(I)V", "getFinalVerificationResult", "setFinalVerificationResult", "getProcessedItemIds", "()Ljava/util/Set;", "getProcessedItemSignatures", "getLastAction", "setLastAction", "getLastActionResult", "setLastActionResult", "getLastActionVerified", "()Z", "setLastActionVerified", "(Z)V", "getLastObservation", "setLastObservation", "getCurrentScreenSignature", "()Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "setCurrentScreenSignature", "(Lcom/jarvis/assistant/automation/agent/ScreenSignature;)V", "getPreviousScreenSignature", "setPreviousScreenSignature", "getRetryCount", "setRetryCount", "getActionRetryCount", "setActionRetryCount", "getScrollCount", "setScrollCount", "getNoProgressCount", "setNoProgressCount", "getConsecutiveFailureCount", "setConsecutiveFailureCount", "getStartTime", "getLastProgressTime", "setLastProgressTime", "(J)V", "getStatus", "()Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$State;", "setStatus", "(Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$State;)V", "getFailureReason", "setFailureReason", "getCompletionEvidence", "()Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$CompletionEvidence;", "setCompletionEvidence", "(Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$CompletionEvidence;)V", "getCompletionEvidenceDetail", "setCompletionEvidenceDetail", "getCancellationRequested", "setCancellationRequested", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
    public static final class Context {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String taskId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String originalGoal = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String normalizedGoal = null;
        @org.jetbrains.annotations.NotNull()
        private final com.jarvis.assistant.automation.agent.AgentTaskEngine.TaskScope taskScope = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String origin = null;
        private final long actionGeneration = 0L;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String currentApp;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String targetApp;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.String> plan = null;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String currentStep;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.String> completedSteps = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.String> pendingSteps = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.jarvis.assistant.automation.agent.TaskPlanStep> steps = null;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String currentStepId;
        private int recoveryCount;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String finalVerificationResult;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Set<java.lang.String> processedItemIds = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Set<java.lang.String> processedItemSignatures = null;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String lastAction;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String lastActionResult;
        private boolean lastActionVerified;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String lastObservation;
        @org.jetbrains.annotations.Nullable()
        private com.jarvis.assistant.automation.agent.ScreenSignature currentScreenSignature;
        @org.jetbrains.annotations.Nullable()
        private com.jarvis.assistant.automation.agent.ScreenSignature previousScreenSignature;
        private int retryCount;
        private int actionRetryCount;
        private int scrollCount;
        private int noProgressCount;
        private int consecutiveFailureCount;
        private final long startTime = 0L;
        private long lastProgressTime;
        @org.jetbrains.annotations.NotNull()
        private com.jarvis.assistant.automation.agent.AgentTaskEngine.State status;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String failureReason;
        @org.jetbrains.annotations.NotNull()
        private com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence completionEvidence;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String completionEvidenceDetail;
        @kotlin.jvm.Volatile()
        private volatile boolean cancellationRequested;
        
        public Context(@org.jetbrains.annotations.NotNull()
        java.lang.String taskId, @org.jetbrains.annotations.NotNull()
        java.lang.String originalGoal, @org.jetbrains.annotations.NotNull()
        java.lang.String normalizedGoal, @org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.TaskScope taskScope, @org.jetbrains.annotations.NotNull()
        java.lang.String origin, long actionGeneration, @org.jetbrains.annotations.Nullable()
        java.lang.String currentApp, @org.jetbrains.annotations.Nullable()
        java.lang.String targetApp, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> plan, @org.jetbrains.annotations.Nullable()
        java.lang.String currentStep, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> completedSteps, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> pendingSteps, @org.jetbrains.annotations.NotNull()
        java.util.List<com.jarvis.assistant.automation.agent.TaskPlanStep> steps, @org.jetbrains.annotations.Nullable()
        java.lang.String currentStepId, int recoveryCount, @org.jetbrains.annotations.Nullable()
        java.lang.String finalVerificationResult, @org.jetbrains.annotations.NotNull()
        java.util.Set<java.lang.String> processedItemIds, @org.jetbrains.annotations.NotNull()
        java.util.Set<java.lang.String> processedItemSignatures, @org.jetbrains.annotations.Nullable()
        java.lang.String lastAction, @org.jetbrains.annotations.Nullable()
        java.lang.String lastActionResult, boolean lastActionVerified, @org.jetbrains.annotations.Nullable()
        java.lang.String lastObservation, @org.jetbrains.annotations.Nullable()
        com.jarvis.assistant.automation.agent.ScreenSignature currentScreenSignature, @org.jetbrains.annotations.Nullable()
        com.jarvis.assistant.automation.agent.ScreenSignature previousScreenSignature, int retryCount, int actionRetryCount, int scrollCount, int noProgressCount, int consecutiveFailureCount, long startTime, long lastProgressTime, @org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.State status, @org.jetbrains.annotations.Nullable()
        java.lang.String failureReason, @org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence completionEvidence, @org.jetbrains.annotations.Nullable()
        java.lang.String completionEvidenceDetail, boolean cancellationRequested) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTaskId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getOriginalGoal() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getNormalizedGoal() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.TaskScope getTaskScope() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getOrigin() {
            return null;
        }
        
        public final long getActionGeneration() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCurrentApp() {
            return null;
        }
        
        public final void setCurrentApp(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getTargetApp() {
            return null;
        }
        
        public final void setTargetApp(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getPlan() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCurrentStep() {
            return null;
        }
        
        public final void setCurrentStep(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getCompletedSteps() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getPendingSteps() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.jarvis.assistant.automation.agent.TaskPlanStep> getSteps() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCurrentStepId() {
            return null;
        }
        
        public final void setCurrentStepId(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        public final int getRecoveryCount() {
            return 0;
        }
        
        public final void setRecoveryCount(int p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getFinalVerificationResult() {
            return null;
        }
        
        public final void setFinalVerificationResult(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> getProcessedItemIds() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> getProcessedItemSignatures() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getLastAction() {
            return null;
        }
        
        public final void setLastAction(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getLastActionResult() {
            return null;
        }
        
        public final void setLastActionResult(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        public final boolean getLastActionVerified() {
            return false;
        }
        
        public final void setLastActionVerified(boolean p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getLastObservation() {
            return null;
        }
        
        public final void setLastObservation(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jarvis.assistant.automation.agent.ScreenSignature getCurrentScreenSignature() {
            return null;
        }
        
        public final void setCurrentScreenSignature(@org.jetbrains.annotations.Nullable()
        com.jarvis.assistant.automation.agent.ScreenSignature p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jarvis.assistant.automation.agent.ScreenSignature getPreviousScreenSignature() {
            return null;
        }
        
        public final void setPreviousScreenSignature(@org.jetbrains.annotations.Nullable()
        com.jarvis.assistant.automation.agent.ScreenSignature p0) {
        }
        
        public final int getRetryCount() {
            return 0;
        }
        
        public final void setRetryCount(int p0) {
        }
        
        public final int getActionRetryCount() {
            return 0;
        }
        
        public final void setActionRetryCount(int p0) {
        }
        
        public final int getScrollCount() {
            return 0;
        }
        
        public final void setScrollCount(int p0) {
        }
        
        public final int getNoProgressCount() {
            return 0;
        }
        
        public final void setNoProgressCount(int p0) {
        }
        
        public final int getConsecutiveFailureCount() {
            return 0;
        }
        
        public final void setConsecutiveFailureCount(int p0) {
        }
        
        public final long getStartTime() {
            return 0L;
        }
        
        public final long getLastProgressTime() {
            return 0L;
        }
        
        public final void setLastProgressTime(long p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.State getStatus() {
            return null;
        }
        
        public final void setStatus(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.State p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getFailureReason() {
            return null;
        }
        
        public final void setFailureReason(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence getCompletionEvidence() {
            return null;
        }
        
        public final void setCompletionEvidence(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCompletionEvidenceDetail() {
            return null;
        }
        
        public final void setCompletionEvidenceDetail(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        public final boolean getCancellationRequested() {
            return false;
        }
        
        public final void setCancellationRequested(boolean p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component10() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> component11() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> component12() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.jarvis.assistant.automation.agent.TaskPlanStep> component13() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component14() {
            return null;
        }
        
        public final int component15() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component16() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> component17() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> component18() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component19() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component20() {
            return null;
        }
        
        public final boolean component21() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component22() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jarvis.assistant.automation.agent.ScreenSignature component23() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jarvis.assistant.automation.agent.ScreenSignature component24() {
            return null;
        }
        
        public final int component25() {
            return 0;
        }
        
        public final int component26() {
            return 0;
        }
        
        public final int component27() {
            return 0;
        }
        
        public final int component28() {
            return 0;
        }
        
        public final int component29() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        public final long component30() {
            return 0L;
        }
        
        public final long component31() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.State component32() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component33() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence component34() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component35() {
            return null;
        }
        
        public final boolean component36() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.TaskScope component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component5() {
            return null;
        }
        
        public final long component6() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component7() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component8() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.Context copy(@org.jetbrains.annotations.NotNull()
        java.lang.String taskId, @org.jetbrains.annotations.NotNull()
        java.lang.String originalGoal, @org.jetbrains.annotations.NotNull()
        java.lang.String normalizedGoal, @org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.TaskScope taskScope, @org.jetbrains.annotations.NotNull()
        java.lang.String origin, long actionGeneration, @org.jetbrains.annotations.Nullable()
        java.lang.String currentApp, @org.jetbrains.annotations.Nullable()
        java.lang.String targetApp, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> plan, @org.jetbrains.annotations.Nullable()
        java.lang.String currentStep, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> completedSteps, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> pendingSteps, @org.jetbrains.annotations.NotNull()
        java.util.List<com.jarvis.assistant.automation.agent.TaskPlanStep> steps, @org.jetbrains.annotations.Nullable()
        java.lang.String currentStepId, int recoveryCount, @org.jetbrains.annotations.Nullable()
        java.lang.String finalVerificationResult, @org.jetbrains.annotations.NotNull()
        java.util.Set<java.lang.String> processedItemIds, @org.jetbrains.annotations.NotNull()
        java.util.Set<java.lang.String> processedItemSignatures, @org.jetbrains.annotations.Nullable()
        java.lang.String lastAction, @org.jetbrains.annotations.Nullable()
        java.lang.String lastActionResult, boolean lastActionVerified, @org.jetbrains.annotations.Nullable()
        java.lang.String lastObservation, @org.jetbrains.annotations.Nullable()
        com.jarvis.assistant.automation.agent.ScreenSignature currentScreenSignature, @org.jetbrains.annotations.Nullable()
        com.jarvis.assistant.automation.agent.ScreenSignature previousScreenSignature, int retryCount, int actionRetryCount, int scrollCount, int noProgressCount, int consecutiveFailureCount, long startTime, long lastProgressTime, @org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.State status, @org.jetbrains.annotations.Nullable()
        java.lang.String failureReason, @org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.automation.agent.AgentTaskEngine.CompletionEvidence completionEvidence, @org.jetbrains.annotations.Nullable()
        java.lang.String completionEvidenceDetail, boolean cancellationRequested) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$LoopOutcome;", "", "iterations", "", "reachedLimit", "", "cancelled", "error", "", "<init>", "(IZZLjava/lang/String;)V", "getIterations", "()I", "getReachedLimit", "()Z", "getCancelled", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
    public static final class LoopOutcome {
        private final int iterations = 0;
        private final boolean reachedLimit = false;
        private final boolean cancelled = false;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String error = null;
        
        public LoopOutcome(int iterations, boolean reachedLimit, boolean cancelled, @org.jetbrains.annotations.Nullable()
        java.lang.String error) {
            super();
        }
        
        public final int getIterations() {
            return 0;
        }
        
        public final boolean getReachedLimit() {
            return false;
        }
        
        public final boolean getCancelled() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getError() {
            return null;
        }
        
        public final int component1() {
            return 0;
        }
        
        public final boolean component2() {
            return false;
        }
        
        public final boolean component3() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.AgentTaskEngine.LoopOutcome copy(int iterations, boolean reachedLimit, boolean cancelled, @org.jetbrains.annotations.Nullable()
        java.lang.String error) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "UNDERSTANDING", "PLANNING", "OBSERVING", "RESOLVING_TARGET", "ACTING", "VERIFYING", "CONTINUING", "REPLANNING", "RECOVERING", "WAITING_FOR_UI", "PAUSED", "BLOCKED", "COMPLETED", "FAILED", "CANCELLED", "app_debug"})
    public static enum State {
        /*public static final*/ IDLE /* = new IDLE() */,
        /*public static final*/ UNDERSTANDING /* = new UNDERSTANDING() */,
        /*public static final*/ PLANNING /* = new PLANNING() */,
        /*public static final*/ OBSERVING /* = new OBSERVING() */,
        /*public static final*/ RESOLVING_TARGET /* = new RESOLVING_TARGET() */,
        /*public static final*/ ACTING /* = new ACTING() */,
        /*public static final*/ VERIFYING /* = new VERIFYING() */,
        /*public static final*/ CONTINUING /* = new CONTINUING() */,
        /*public static final*/ REPLANNING /* = new REPLANNING() */,
        /*public static final*/ RECOVERING /* = new RECOVERING() */,
        /*public static final*/ WAITING_FOR_UI /* = new WAITING_FOR_UI() */,
        /*public static final*/ PAUSED /* = new PAUSED() */,
        /*public static final*/ BLOCKED /* = new BLOCKED() */,
        /*public static final*/ COMPLETED /* = new COMPLETED() */,
        /*public static final*/ FAILED /* = new FAILED() */,
        /*public static final*/ CANCELLED /* = new CANCELLED() */;
        
        State() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.automation.agent.AgentTaskEngine.State> getEntries() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskEngine$TaskScope;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE_TARGET", "ALL_MATCHING", "SEARCH_UNTIL_FOUND", "app_debug"})
    public static enum TaskScope {
        /*public static final*/ SINGLE_TARGET /* = new SINGLE_TARGET() */,
        /*public static final*/ ALL_MATCHING /* = new ALL_MATCHING() */,
        /*public static final*/ SEARCH_UNTIL_FOUND /* = new SEARCH_UNTIL_FOUND() */;
        
        TaskScope() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.automation.agent.AgentTaskEngine.TaskScope> getEntries() {
            return null;
        }
    }
}