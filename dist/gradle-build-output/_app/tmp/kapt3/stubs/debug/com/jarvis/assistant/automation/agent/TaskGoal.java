package com.jarvis.assistant.automation.agent;

/**
 * Core models for the HOPE True Agentic Task Engine.
 * Enforces structured planning, execution, verification, and state tracking.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\tH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f\u00a8\u0006 "}, d2 = {"Lcom/jarvis/assistant/automation/agent/TaskGoal;", "", "rawGoal", "", "isBulkAction", "", "bulkKeywords", "", "maxSteps", "", "requiresVerification", "<init>", "(Ljava/lang/String;ZLjava/util/List;IZ)V", "getRawGoal", "()Ljava/lang/String;", "()Z", "getBulkKeywords", "()Ljava/util/List;", "getMaxSteps", "()I", "getRequiresVerification", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_debug"})
public final class TaskGoal {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rawGoal = null;
    private final boolean isBulkAction = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> bulkKeywords = null;
    private final int maxSteps = 0;
    private final boolean requiresVerification = false;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> BULK_INDICATORS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.agent.TaskGoal.Companion Companion = null;
    
    public TaskGoal(@org.jetbrains.annotations.NotNull()
    java.lang.String rawGoal, boolean isBulkAction, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> bulkKeywords, int maxSteps, boolean requiresVerification) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRawGoal() {
        return null;
    }
    
    public final boolean isBulkAction() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getBulkKeywords() {
        return null;
    }
    
    public final int getMaxSteps() {
        return 0;
    }
    
    public final boolean getRequiresVerification() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.automation.agent.TaskGoal copy(@org.jetbrains.annotations.NotNull()
    java.lang.String rawGoal, boolean isBulkAction, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> bulkKeywords, int maxSteps, boolean requiresVerification) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/automation/agent/TaskGoal$Companion;", "", "<init>", "()V", "BULK_INDICATORS", "", "", "fromUserUtterance", "Lcom/jarvis/assistant/automation/agent/TaskGoal;", "utterance", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.automation.agent.TaskGoal fromUserUtterance(@org.jetbrains.annotations.NotNull()
        java.lang.String utterance) {
            return null;
        }
    }
}