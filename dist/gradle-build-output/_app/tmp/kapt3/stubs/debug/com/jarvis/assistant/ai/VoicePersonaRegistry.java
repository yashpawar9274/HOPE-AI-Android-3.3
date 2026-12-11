package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J<\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/ai/VoicePersonaRegistry;", "", "<init>", "()V", "profiles", "", "Lcom/jarvis/assistant/ai/VoicePersonaProfile;", "getProfiles", "()Ljava/util/List;", "profileForVoice", "voiceName", "", "selectForTask", "selectedVoice", "task", "automaticSwitchingEnabled", "", "promptFor", "customName", "customExpertise", "customTone", "routingGuide", "app_debug"})
public final class VoicePersonaRegistry {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.jarvis.assistant.ai.VoicePersonaProfile> profiles = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.ai.VoicePersonaRegistry INSTANCE = null;
    
    private VoicePersonaRegistry() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.ai.VoicePersonaProfile> getProfiles() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.VoicePersonaProfile profileForVoice(@org.jetbrains.annotations.NotNull()
    java.lang.String voiceName) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.VoicePersonaProfile selectForTask(@org.jetbrains.annotations.NotNull()
    java.lang.String selectedVoice, @org.jetbrains.annotations.NotNull()
    java.lang.String task, boolean automaticSwitchingEnabled) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String promptFor(@org.jetbrains.annotations.NotNull()
    java.lang.String selectedVoice, @org.jetbrains.annotations.NotNull()
    java.lang.String task, boolean automaticSwitchingEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String customName, @org.jetbrains.annotations.NotNull()
    java.lang.String customExpertise, @org.jetbrains.annotations.NotNull()
    java.lang.String customTone) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String routingGuide() {
        return null;
    }
}