package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/voice/SpeechPriority;", "", "rank", "", "<init>", "(Ljava/lang/String;II)V", "getRank", "()I", "STARTUP", "NOTIFICATION", "IMPORTANT_ALERT", "USER_DIRECTED", "app_debug"})
public enum SpeechPriority {
    /*public static final*/ STARTUP /* = new STARTUP(0) */,
    /*public static final*/ NOTIFICATION /* = new NOTIFICATION(0) */,
    /*public static final*/ IMPORTANT_ALERT /* = new IMPORTANT_ALERT(0) */,
    /*public static final*/ USER_DIRECTED /* = new USER_DIRECTED(0) */;
    private final int rank = 0;
    
    SpeechPriority(int rank) {
    }
    
    public final int getRank() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.jarvis.assistant.voice.SpeechPriority> getEntries() {
        return null;
    }
}