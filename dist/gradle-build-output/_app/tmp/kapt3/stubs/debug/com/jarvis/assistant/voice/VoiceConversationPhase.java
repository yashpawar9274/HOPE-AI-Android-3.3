package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/voice/VoiceConversationPhase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "WAKE_WORD_DETECTED", "LISTENING", "THINKING", "SPEAKING", "ERROR", "app_debug"})
public enum VoiceConversationPhase {
    /*public static final*/ IDLE /* = new IDLE() */,
    /*public static final*/ WAKE_WORD_DETECTED /* = new WAKE_WORD_DETECTED() */,
    /*public static final*/ LISTENING /* = new LISTENING() */,
    /*public static final*/ THINKING /* = new THINKING() */,
    /*public static final*/ SPEAKING /* = new SPEAKING() */,
    /*public static final*/ ERROR /* = new ERROR() */;
    
    VoiceConversationPhase() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.jarvis.assistant.voice.VoiceConversationPhase> getEntries() {
        return null;
    }
}