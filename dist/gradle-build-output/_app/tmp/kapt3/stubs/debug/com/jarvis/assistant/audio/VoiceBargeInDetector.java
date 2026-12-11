package com.jarvis.assistant.audio;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/audio/VoiceBargeInDetector;", "", "headsetThreshold", "", "headsetFramesRequired", "", "speakerThreshold", "speakerNoiseMultiplier", "speakerFramesRequired", "speakerThresholdWithoutEchoCancellation", "speakerNoiseMultiplierWithoutEchoCancellation", "speakerFramesRequiredWithoutEchoCancellation", "<init>", "(FIFFIFFI)V", "voicedFrames", "isTrackingSpeech", "", "()Z", "observe", "amplitude", "ambientNoiseFloor", "headsetConnected", "echoCancellationEnabled", "reset", "", "app_debug"})
public final class VoiceBargeInDetector {
    private final float headsetThreshold = 0.0F;
    private final int headsetFramesRequired = 0;
    private final float speakerThreshold = 0.0F;
    private final float speakerNoiseMultiplier = 0.0F;
    private final int speakerFramesRequired = 0;
    private final float speakerThresholdWithoutEchoCancellation = 0.0F;
    private final float speakerNoiseMultiplierWithoutEchoCancellation = 0.0F;
    private final int speakerFramesRequiredWithoutEchoCancellation = 0;
    private int voicedFrames = 0;
    
    public VoiceBargeInDetector(float headsetThreshold, int headsetFramesRequired, float speakerThreshold, float speakerNoiseMultiplier, int speakerFramesRequired, float speakerThresholdWithoutEchoCancellation, float speakerNoiseMultiplierWithoutEchoCancellation, int speakerFramesRequiredWithoutEchoCancellation) {
        super();
    }
    
    public final boolean isTrackingSpeech() {
        return false;
    }
    
    public final boolean observe(float amplitude, float ambientNoiseFloor, boolean headsetConnected, boolean echoCancellationEnabled) {
        return false;
    }
    
    public final void reset() {
    }
    
    public VoiceBargeInDetector() {
        super();
    }
}