package com.jarvis.assistant.automation.agent;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/automation/agent/AgentTaskStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PLANNING", "OBSERVING", "EXECUTING", "VERIFYING", "RETRYING", "COMPLETED", "FAILED", "CANCELLED", "app_debug"})
public enum AgentTaskStatus {
    /*public static final*/ IDLE /* = new IDLE() */,
    /*public static final*/ PLANNING /* = new PLANNING() */,
    /*public static final*/ OBSERVING /* = new OBSERVING() */,
    /*public static final*/ EXECUTING /* = new EXECUTING() */,
    /*public static final*/ VERIFYING /* = new VERIFYING() */,
    /*public static final*/ RETRYING /* = new RETRYING() */,
    /*public static final*/ COMPLETED /* = new COMPLETED() */,
    /*public static final*/ FAILED /* = new FAILED() */,
    /*public static final*/ CANCELLED /* = new CANCELLED() */;
    
    AgentTaskStatus() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.jarvis.assistant.automation.agent.AgentTaskStatus> getEntries() {
        return null;
    }
}