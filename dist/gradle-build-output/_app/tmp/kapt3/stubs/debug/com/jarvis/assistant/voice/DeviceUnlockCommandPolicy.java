package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/voice/DeviceUnlockCommandPolicy;", "", "<init>", "()V", "wakePrefix", "Lkotlin/text/Regex;", "explicitCommands", "", "", "isExplicitCommand", "", "utterance", "app_debug"})
public final class DeviceUnlockCommandPolicy {
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex wakePrefix = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> explicitCommands = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.voice.DeviceUnlockCommandPolicy INSTANCE = null;
    
    private DeviceUnlockCommandPolicy() {
        super();
    }
    
    public final boolean isExplicitCommand(@org.jetbrains.annotations.NotNull()
    java.lang.String utterance) {
        return false;
    }
}