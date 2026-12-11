package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bJ\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/jarvis/assistant/voice/VoiceClipboardCommandParser;", "", "<init>", "()V", "sensitiveLabel", "Lkotlin/text/Regex;", "digitRun", "labeledCode", "parse", "Lcom/jarvis/assistant/voice/VoiceClipboardCommand;", "utterance", "", "isValidHttpUrl", "", "value", "isSensitive", "context", "stripWakePrefix", "passesLuhn", "number", "app_debug"})
public final class VoiceClipboardCommandParser {
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex sensitiveLabel = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex digitRun = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex labeledCode = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.voice.VoiceClipboardCommandParser INSTANCE = null;
    
    private VoiceClipboardCommandParser() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.voice.VoiceClipboardCommand parse(@org.jetbrains.annotations.NotNull()
    java.lang.String utterance) {
        return null;
    }
    
    public final boolean isValidHttpUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return false;
    }
    
    public final boolean isSensitive(@org.jetbrains.annotations.NotNull()
    java.lang.String value, @org.jetbrains.annotations.NotNull()
    java.lang.String context) {
        return false;
    }
    
    private final java.lang.String stripWakePrefix(java.lang.String value) {
        return null;
    }
    
    private final boolean passesLuhn(java.lang.String number) {
        return false;
    }
}