package com.jarvis.assistant.util;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0098\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0005J \u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001b0\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/jarvis/assistant/util/PromptGenerator;", "", "<init>", "()V", "generateSystemPrompt", "", "personality", "userName", "memoryContext", "favoriteSong", "userBirthday", "userLocation", "isTorchOn", "", "language", "isSilentExecutionMode", "isCriticalThinkingEnabled", "voiceName", "automaticPersonaSwitchingEnabled", "customVoicePersonaName", "customVoicePersonaExpertise", "customVoicePersonaTone", "FEMALE_VOICES", "", "isFemaleVoice", "MASCULINE_TO_FEMININE_EXAMPLES", "", "Lkotlin/Pair;", "applyVoiceGender", "prompt", "personaName", "app_debug"})
public final class PromptGenerator {
    
    /**
     * Gemini Live voices that sound female and should use feminine self-reference.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> FEMALE_VOICES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> MASCULINE_TO_FEMININE_EXAMPLES = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.PromptGenerator INSTANCE = null;
    
    private PromptGenerator() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String generateSystemPrompt(@org.jetbrains.annotations.NotNull()
    java.lang.String personality, @org.jetbrains.annotations.NotNull()
    java.lang.String userName, @org.jetbrains.annotations.NotNull()
    java.lang.String memoryContext, @org.jetbrains.annotations.NotNull()
    java.lang.String favoriteSong, @org.jetbrains.annotations.NotNull()
    java.lang.String userBirthday, @org.jetbrains.annotations.NotNull()
    java.lang.String userLocation, boolean isTorchOn, @org.jetbrains.annotations.NotNull()
    java.lang.String language, boolean isSilentExecutionMode, boolean isCriticalThinkingEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String voiceName, boolean automaticPersonaSwitchingEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String customVoicePersonaName, @org.jetbrains.annotations.NotNull()
    java.lang.String customVoicePersonaExpertise, @org.jetbrains.annotations.NotNull()
    java.lang.String customVoicePersonaTone) {
        return null;
    }
    
    public final boolean isFemaleVoice(@org.jetbrains.annotations.NotNull()
    java.lang.String voiceName) {
        return false;
    }
    
    private final java.lang.String applyVoiceGender(java.lang.String prompt, java.lang.String voiceName, java.lang.String personaName) {
        return null;
    }
}