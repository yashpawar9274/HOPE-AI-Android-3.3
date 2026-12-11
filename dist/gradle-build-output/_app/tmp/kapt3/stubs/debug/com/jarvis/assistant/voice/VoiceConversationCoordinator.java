package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/voice/VoiceConversationCoordinator;", "", "<init>", "()V", "nextActivationId", "", "activeActivationId", "Ljava/lang/Long;", "greetedActivationId", "value", "Lcom/jarvis/assistant/voice/VoiceConversationPhase;", "phase", "getPhase", "()Lcom/jarvis/assistant/voice/VoiceConversationPhase;", "onWakeWordDetected", "()Ljava/lang/Long;", "claimWakeGreeting", "", "activationId", "transitionTo", "next", "endActivation", "resetForStandby", "", "Companion", "app_debug"})
public final class VoiceConversationCoordinator {
    private long nextActivationId = 0L;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long activeActivationId;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long greetedActivationId;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.NotNull()
    private volatile com.jarvis.assistant.voice.VoiceConversationPhase phase = com.jarvis.assistant.voice.VoiceConversationPhase.IDLE;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<com.jarvis.assistant.voice.VoiceConversationPhase, java.util.Set<com.jarvis.assistant.voice.VoiceConversationPhase>> allowedTransitions = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.voice.VoiceConversationCoordinator.Companion Companion = null;
    
    public VoiceConversationCoordinator() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.voice.VoiceConversationPhase getPhase() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.Nullable()
    public final synchronized java.lang.Long onWakeWordDetected() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean claimWakeGreeting(long activationId) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean transitionTo(long activationId, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.voice.VoiceConversationPhase next) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean transitionTo(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.voice.VoiceConversationPhase next) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized boolean endActivation(long activationId) {
        return false;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void resetForStandby() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/voice/VoiceConversationCoordinator$Companion;", "", "<init>", "()V", "allowedTransitions", "", "Lcom/jarvis/assistant/voice/VoiceConversationPhase;", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}