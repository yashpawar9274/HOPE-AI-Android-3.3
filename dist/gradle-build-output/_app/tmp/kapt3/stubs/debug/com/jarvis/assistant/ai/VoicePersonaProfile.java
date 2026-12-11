package com.jarvis.assistant.ai;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u00a2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u00c6\u0003J\u0091\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u00c6\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00103\u001a\u000204H\u00d6\u0001J\t\u00105\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!\u00a8\u00066"}, d2 = {"Lcom/jarvis/assistant/ai/VoicePersonaProfile;", "", "voiceName", "", "personaName", "identity", "primaryExpertise", "secondaryCapabilities", "traits", "communicationStyle", "problemSolvingApproach", "emotionalStyle", "responsePreference", "toolStrategy", "limitations", "keywords", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "getVoiceName", "()Ljava/lang/String;", "getPersonaName", "getIdentity", "getPrimaryExpertise", "getSecondaryCapabilities", "getTraits", "getCommunicationStyle", "getProblemSolvingApproach", "getEmotionalStyle", "getResponsePreference", "getToolStrategy", "getLimitations", "getKeywords", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
public final class VoicePersonaProfile {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String voiceName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String personaName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String identity = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String primaryExpertise = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String secondaryCapabilities = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String traits = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String communicationStyle = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String problemSolvingApproach = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String emotionalStyle = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String responsePreference = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String toolStrategy = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String limitations = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.String> keywords = null;
    
    public VoicePersonaProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String voiceName, @org.jetbrains.annotations.NotNull()
    java.lang.String personaName, @org.jetbrains.annotations.NotNull()
    java.lang.String identity, @org.jetbrains.annotations.NotNull()
    java.lang.String primaryExpertise, @org.jetbrains.annotations.NotNull()
    java.lang.String secondaryCapabilities, @org.jetbrains.annotations.NotNull()
    java.lang.String traits, @org.jetbrains.annotations.NotNull()
    java.lang.String communicationStyle, @org.jetbrains.annotations.NotNull()
    java.lang.String problemSolvingApproach, @org.jetbrains.annotations.NotNull()
    java.lang.String emotionalStyle, @org.jetbrains.annotations.NotNull()
    java.lang.String responsePreference, @org.jetbrains.annotations.NotNull()
    java.lang.String toolStrategy, @org.jetbrains.annotations.NotNull()
    java.lang.String limitations, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> keywords) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVoiceName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPersonaName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getIdentity() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPrimaryExpertise() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSecondaryCapabilities() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTraits() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCommunicationStyle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getProblemSolvingApproach() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEmotionalStyle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResponsePreference() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getToolStrategy() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLimitations() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> getKeywords() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ai.VoicePersonaProfile copy(@org.jetbrains.annotations.NotNull()
    java.lang.String voiceName, @org.jetbrains.annotations.NotNull()
    java.lang.String personaName, @org.jetbrains.annotations.NotNull()
    java.lang.String identity, @org.jetbrains.annotations.NotNull()
    java.lang.String primaryExpertise, @org.jetbrains.annotations.NotNull()
    java.lang.String secondaryCapabilities, @org.jetbrains.annotations.NotNull()
    java.lang.String traits, @org.jetbrains.annotations.NotNull()
    java.lang.String communicationStyle, @org.jetbrains.annotations.NotNull()
    java.lang.String problemSolvingApproach, @org.jetbrains.annotations.NotNull()
    java.lang.String emotionalStyle, @org.jetbrains.annotations.NotNull()
    java.lang.String responsePreference, @org.jetbrains.annotations.NotNull()
    java.lang.String toolStrategy, @org.jetbrains.annotations.NotNull()
    java.lang.String limitations, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> keywords) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}