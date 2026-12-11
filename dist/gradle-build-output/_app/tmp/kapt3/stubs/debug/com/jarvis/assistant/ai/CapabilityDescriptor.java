package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u00c6\u0003J\t\u00100\u001a\u00020\rH\u00c6\u0003J\t\u00101\u001a\u00020\u000fH\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003\u00a2\u0006\u0002\u0010&J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0096\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00109\u001a\u00020:H\u00d6\u0001J\t\u0010;\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\n\n\u0002\u0010\'\u001a\u0004\b%\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017\u00a8\u0006<"}, d2 = {"Lcom/jarvis/assistant/ai/CapabilityDescriptor;", "", "id", "", "availability", "Lcom/jarvis/assistant/ai/CapabilityAvailability;", "requirements", "limitation", "capabilityName", "provider", "requiredPermissions", "", "requiredAccountConnection", "", "implementationStatus", "Lcom/jarvis/assistant/ai/CapabilityStatus;", "supportedActions", "lastHealthCheck", "", "errorDetails", "<init>", "(Ljava/lang/String;Lcom/jarvis/assistant/ai/CapabilityAvailability;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/jarvis/assistant/ai/CapabilityStatus;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAvailability", "()Lcom/jarvis/assistant/ai/CapabilityAvailability;", "getRequirements", "getLimitation", "getCapabilityName", "getProvider", "getRequiredPermissions", "()Ljava/util/List;", "getRequiredAccountConnection", "()Z", "getImplementationStatus", "()Lcom/jarvis/assistant/ai/CapabilityStatus;", "getSupportedActions", "getLastHealthCheck", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getErrorDetails", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lcom/jarvis/assistant/ai/CapabilityAvailability;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/jarvis/assistant/ai/CapabilityStatus;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)Lcom/jarvis/assistant/ai/CapabilityDescriptor;", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class CapabilityDescriptor {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ai.CapabilityAvailability availability = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String requirements = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String limitation = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String capabilityName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String provider = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> requiredPermissions = null;
    private final boolean requiredAccountConnection = false;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ai.CapabilityStatus implementationStatus = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> supportedActions = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastHealthCheck = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorDetails = null;
    
    public CapabilityDescriptor(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityAvailability availability, @org.jetbrains.annotations.NotNull()
    java.lang.String requirements, @org.jetbrains.annotations.NotNull()
    java.lang.String limitation, @org.jetbrains.annotations.NotNull()
    java.lang.String capabilityName, @org.jetbrains.annotations.NotNull()
    java.lang.String provider, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> requiredPermissions, boolean requiredAccountConnection, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityStatus implementationStatus, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> supportedActions, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastHealthCheck, @org.jetbrains.annotations.Nullable()
    java.lang.String errorDetails) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityAvailability getAvailability() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRequirements() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLimitation() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCapabilityName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getProvider() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getRequiredPermissions() {
        return null;
    }
    
    public final boolean getRequiredAccountConnection() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityStatus getImplementationStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getSupportedActions() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastHealthCheck() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorDetails() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityAvailability component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component7() {
        return null;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityStatus component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityDescriptor copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityAvailability availability, @org.jetbrains.annotations.NotNull()
    java.lang.String requirements, @org.jetbrains.annotations.NotNull()
    java.lang.String limitation, @org.jetbrains.annotations.NotNull()
    java.lang.String capabilityName, @org.jetbrains.annotations.NotNull()
    java.lang.String provider, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> requiredPermissions, boolean requiredAccountConnection, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityStatus implementationStatus, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> supportedActions, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastHealthCheck, @org.jetbrains.annotations.Nullable()
    java.lang.String errorDetails) {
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