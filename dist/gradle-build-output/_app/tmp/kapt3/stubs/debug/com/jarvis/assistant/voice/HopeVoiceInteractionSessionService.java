package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/voice/HopeVoiceInteractionSessionService;", "Landroid/service/voice/VoiceInteractionSessionService;", "<init>", "()V", "onNewSession", "Landroid/service/voice/VoiceInteractionSession;", "args", "Landroid/os/Bundle;", "Companion", "app_debug"})
public final class HopeVoiceInteractionSessionService extends android.service.voice.VoiceInteractionSessionService {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_START_ASSISTANT_VOICE_SESSION = "com.jarvis.assistant.voice.START_ASSISTANT_VOICE_SESSION";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.voice.HopeVoiceInteractionSessionService.Companion Companion = null;
    
    public HopeVoiceInteractionSessionService() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.service.voice.VoiceInteractionSession onNewSession(@org.jetbrains.annotations.Nullable()
    android.os.Bundle args) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/voice/HopeVoiceInteractionSessionService$Companion;", "", "<init>", "()V", "EXTRA_START_ASSISTANT_VOICE_SESSION", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}