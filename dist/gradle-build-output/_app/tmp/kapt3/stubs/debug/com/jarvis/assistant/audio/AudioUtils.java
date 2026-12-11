package com.jarvis.assistant.audio;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t\u00a8\u0006\r"}, d2 = {"Lcom/jarvis/assistant/audio/AudioUtils;", "", "<init>", "()V", "calculateRmsNormalized", "", "bytes", "", "length", "", "analyzeFrequency", "Lcom/jarvis/assistant/audio/AudioFrequencyData;", "sampleRate", "app_debug"})
public final class AudioUtils {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.audio.AudioUtils INSTANCE = null;
    
    private AudioUtils() {
        super();
    }
    
    /**
     * Calculates normalized RMS (0.0 to 1.0) from 16-bit Mono PCM bytes.
     */
    public final float calculateRmsNormalized(@org.jetbrains.annotations.NotNull()
    byte[] bytes, int length) {
        return 0.0F;
    }
    
    /**
     * Performs lightweight real-time frequency analysis on 16-bit Mono PCM audio.
     * Returns amplitude, estimated pitch (Hz), and Bass/Mid/High band energies.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.audio.AudioFrequencyData analyzeFrequency(@org.jetbrains.annotations.NotNull()
    byte[] bytes, int length, int sampleRate) {
        return null;
    }
}