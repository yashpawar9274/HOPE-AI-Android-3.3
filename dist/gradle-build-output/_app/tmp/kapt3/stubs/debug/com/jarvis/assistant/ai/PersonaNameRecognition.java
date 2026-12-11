package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/jarvis/assistant/ai/PersonaNameRecognition;", "", "<init>", "()V", "WORD_START", "", "WORD_END", "taskLanguage", "Lkotlin/text/Regex;", "requestAfterName", "classify", "Lcom/jarvis/assistant/ai/PersonaAddressingResult;", "text", "activePersona", "explicitSwitchTarget", "Lcom/jarvis/assistant/ai/AssistantPersona;", "identityAwarenessInstructions", "isExplicitSwitchRequest", "", "target", "isAffirmative", "isActivePersonaConfirmation", "isVocative", "persona", "namePattern", "nameExpression", "app_debug"})
public final class PersonaNameRecognition {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String WORD_START = "(?<![\\p{L}\\p{N}_])";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String WORD_END = "(?![\\p{L}\\p{N}_])";
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex taskLanguage = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex requestAfterName = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.ai.PersonaNameRecognition INSTANCE = null;
    
    private PersonaNameRecognition() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.PersonaAddressingResult classify(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.Nullable()
    java.lang.String activePersona) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.ai.AssistantPersona explicitSwitchTarget(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String identityAwarenessInstructions(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.AssistantPersona activePersona) {
        return null;
    }
    
    public final boolean isExplicitSwitchRequest(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ai.AssistantPersona target) {
        return false;
    }
    
    public final boolean isAffirmative(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
    
    public final boolean isActivePersonaConfirmation(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
    
    private final boolean isVocative(java.lang.String text, com.jarvis.assistant.ai.AssistantPersona persona) {
        return false;
    }
    
    private final kotlin.text.Regex namePattern(com.jarvis.assistant.ai.AssistantPersona persona) {
        return null;
    }
    
    private final java.lang.String nameExpression(com.jarvis.assistant.ai.AssistantPersona persona) {
        return null;
    }
}