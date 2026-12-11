package com.jarvis.assistant.automation.agent;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001fJ\u000e\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020\u001fJ\u0010\u00100\u001a\u00020-2\b\u00101\u001a\u0004\u0018\u00010\u0015J\u0006\u00102\u001a\u00020-J\u0006\u00103\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&R\u001c\u0010\'\u001a\u0004\u0018\u00010\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+\u00a8\u00064"}, d2 = {"Lcom/jarvis/assistant/automation/agent/TaskContext;", "", "goal", "Lcom/jarvis/assistant/automation/agent/TaskGoal;", "<init>", "(Lcom/jarvis/assistant/automation/agent/TaskGoal;)V", "getGoal", "()Lcom/jarvis/assistant/automation/agent/TaskGoal;", "status", "Lcom/jarvis/assistant/automation/agent/AgentTaskStatus;", "getStatus", "()Lcom/jarvis/assistant/automation/agent/AgentTaskStatus;", "setStatus", "(Lcom/jarvis/assistant/automation/agent/AgentTaskStatus;)V", "currentStep", "", "getCurrentStep", "()I", "setCurrentStep", "(I)V", "lastScreenSignature", "Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "getLastScreenSignature", "()Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "setLastScreenSignature", "(Lcom/jarvis/assistant/automation/agent/ScreenSignature;)V", "consecutiveNoProgressCount", "getConsecutiveNoProgressCount", "setConsecutiveNoProgressCount", "processedItemSignatures", "", "", "getProcessedItemSignatures", "()Ljava/util/Set;", "isCompleted", "", "()Z", "setCompleted", "(Z)V", "terminationReason", "getTerminationReason", "()Ljava/lang/String;", "setTerminationReason", "(Ljava/lang/String;)V", "markItemProcessed", "", "itemKey", "isItemProcessed", "recordProgress", "newSignature", "recordNoProgress", "isStuck", "app_debug"})
public final class TaskContext {
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.automation.agent.TaskGoal goal = null;
    @org.jetbrains.annotations.NotNull()
    private com.jarvis.assistant.automation.agent.AgentTaskStatus status = com.jarvis.assistant.automation.agent.AgentTaskStatus.IDLE;
    private int currentStep = 0;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.automation.agent.ScreenSignature lastScreenSignature;
    private int consecutiveNoProgressCount = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.String> processedItemSignatures = null;
    private boolean isCompleted = false;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String terminationReason;
    
    public TaskContext(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.TaskGoal goal) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.automation.agent.TaskGoal getGoal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.automation.agent.AgentTaskStatus getStatus() {
        return null;
    }
    
    public final void setStatus(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.automation.agent.AgentTaskStatus p0) {
    }
    
    public final int getCurrentStep() {
        return 0;
    }
    
    public final void setCurrentStep(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.automation.agent.ScreenSignature getLastScreenSignature() {
        return null;
    }
    
    public final void setLastScreenSignature(@org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.automation.agent.ScreenSignature p0) {
    }
    
    public final int getConsecutiveNoProgressCount() {
        return 0;
    }
    
    public final void setConsecutiveNoProgressCount(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> getProcessedItemSignatures() {
        return null;
    }
    
    public final boolean isCompleted() {
        return false;
    }
    
    public final void setCompleted(boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTerminationReason() {
        return null;
    }
    
    public final void setTerminationReason(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public final void markItemProcessed(@org.jetbrains.annotations.NotNull()
    java.lang.String itemKey) {
    }
    
    public final boolean isItemProcessed(@org.jetbrains.annotations.NotNull()
    java.lang.String itemKey) {
        return false;
    }
    
    public final void recordProgress(@org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.automation.agent.ScreenSignature newSignature) {
    }
    
    public final void recordNoProgress() {
    }
    
    public final boolean isStuck() {
        return false;
    }
}