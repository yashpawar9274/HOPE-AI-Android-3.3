package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0006J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0006J\"\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006J\u001c\u0010!\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fJ*\u0010#\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$0\'J\u000e\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020$J\u000e\u0010*\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0006J\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fJ\u0006\u0010,\u001a\u00020\u0006R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R6\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006-"}, d2 = {"Lcom/jarvis/assistant/ai/CapabilityRegistry;", "", "<init>", "()V", "registered", "Ljava/util/LinkedHashMap;", "", "Lcom/jarvis/assistant/ai/CapabilityDescriptor;", "Lkotlin/collections/LinkedHashMap;", "statuses", "Lcom/jarvis/assistant/ai/CapabilityStatus;", "authorizationCallbacks", "Lkotlin/Function0;", "", "capabilities", "", "getCapabilities", "()Ljava/util/List;", "refreshCalendarStatus", "context", "Landroid/content/Context;", "refreshFileAnalysisStatus", "geminiApiKeyConfigured", "", "registerCapability", "descriptor", "getCapabilityStatus", "id", "getCapabilityDescriptor", "checkCapabilityPermission", "setCapabilityStatus", "status", "errorDetails", "requestCapabilityAuthorization", "authorizationRequest", "executeCapability", "Lcom/jarvis/assistant/ai/CapabilityExecutionResult;", "action", "executor", "Lkotlin/Function1;", "verifyCapabilityResult", "result", "revokeCapability", "availableCapabilities", "promptGuidance", "app_debug"})
public final class CapabilityRegistry {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.LinkedHashMap<java.lang.String, com.jarvis.assistant.ai.CapabilityDescriptor> registered = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.LinkedHashMap<java.lang.String, com.jarvis.assistant.ai.CapabilityStatus> statuses = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.LinkedHashMap<java.lang.String, kotlin.jvm.functions.Function0<kotlin.Unit>> authorizationCallbacks = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.ai.CapabilityRegistry INSTANCE = null;
    
    private CapabilityRegistry() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.ai.CapabilityDescriptor> getCapabilities() {
        return null;
    }
    
    public final void refreshCalendarStatus(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void refreshFileAnalysisStatus(boolean geminiApiKeyConfigured) {
    }
    
    public final void registerCapability(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityDescriptor descriptor) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityStatus getCapabilityStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.ai.CapabilityDescriptor getCapabilityDescriptor(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    public final boolean checkCapabilityPermission(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return false;
    }
    
    public final void setCapabilityStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.String errorDetails) {
    }
    
    public final void requestCapabilityAuthorization(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> authorizationRequest) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.CapabilityExecutionResult executeCapability(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String action, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, com.jarvis.assistant.ai.CapabilityExecutionResult> executor) {
        return null;
    }
    
    public final boolean verifyCapabilityResult(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.CapabilityExecutionResult result) {
        return false;
    }
    
    public final void revokeCapability(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.ai.CapabilityDescriptor> availableCapabilities() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String promptGuidance() {
        return null;
    }
}