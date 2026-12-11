package com.jarvis.assistant.audio;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/jarvis/assistant/audio/SpeakerProfileMatcher;", "", "<init>", "()V", "MIN_THRESHOLD", "", "MAX_THRESHOLD", "AMBIGUITY_MARGIN", "match", "Lcom/jarvis/assistant/audio/SpeakerMatch;", "current", "", "profiles", "", "Lcom/jarvis/assistant/audio/SpeakerProfile;", "threshold", "app_debug"})
public final class SpeakerProfileMatcher {
    public static final float MIN_THRESHOLD = 0.62F;
    public static final float MAX_THRESHOLD = 0.78F;
    public static final float AMBIGUITY_MARGIN = 0.08F;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.audio.SpeakerProfileMatcher INSTANCE = null;
    
    private SpeakerProfileMatcher() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.audio.SpeakerMatch match(@org.jetbrains.annotations.NotNull()
    float[] current, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.audio.SpeakerProfile> profiles, float threshold) {
        return null;
    }
}