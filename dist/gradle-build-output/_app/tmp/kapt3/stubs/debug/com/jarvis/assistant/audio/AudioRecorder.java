package com.jarvis.assistant.audio;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001+BT\u0012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0003\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010\'\u001a\u00020\fH\u0002J\u0006\u0010(\u001a\u00020\fJ\u000e\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u001eRS\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u001e8F\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 \u00a8\u0006,"}, d2 = {"Lcom/jarvis/assistant/audio/AudioRecorder;", "", "onAudioChunk", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "chunk", "", "amplitude", "Lcom/jarvis/assistant/audio/AudioFrequencyData;", "frequencyData", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "audioRecord", "Landroid/media/AudioRecord;", "echoCanceler", "Landroid/media/audiofx/AcousticEchoCanceler;", "noiseSuppressor", "Landroid/media/audiofx/NoiseSuppressor;", "automaticGainControl", "Landroid/media/audiofx/AutomaticGainControl;", "recordingJob", "Lkotlinx/coroutines/Job;", "isRecording", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMuted", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "echoCancellationEnabled", "", "isEchoCancellationEnabled", "()Z", "start", "scope", "Lkotlinx/coroutines/CoroutineScope;", "configureAudioEffects", "sessionId", "", "releaseAudioEffects", "stop", "setMuted", "muted", "Companion", "app_debug"})
public final class AudioRecorder {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function3<byte[], java.lang.Float, com.jarvis.assistant.audio.AudioFrequencyData, kotlin.Unit> onAudioChunk = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AudioRecorder";
    public static final int SAMPLE_RATE = 16000;
    public static final int CHANNEL_CONFIG = android.media.AudioFormat.CHANNEL_IN_MONO;
    public static final int AUDIO_FORMAT = android.media.AudioFormat.ENCODING_PCM_16BIT;
    public static final int CHUNK_SIZE_BYTES = 640;
    @org.jetbrains.annotations.Nullable()
    private android.media.AudioRecord audioRecord;
    @org.jetbrains.annotations.Nullable()
    private android.media.audiofx.AcousticEchoCanceler echoCanceler;
    @org.jetbrains.annotations.Nullable()
    private android.media.audiofx.NoiseSuppressor noiseSuppressor;
    @org.jetbrains.annotations.Nullable()
    private android.media.audiofx.AutomaticGainControl automaticGainControl;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job recordingJob;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isRecording = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isMuted = null;
    @kotlin.jvm.Volatile()
    private volatile boolean echoCancellationEnabled = false;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.audio.AudioRecorder.Companion Companion = null;
    
    public AudioRecorder(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function3<? super byte[], ? super java.lang.Float, ? super com.jarvis.assistant.audio.AudioFrequencyData, kotlin.Unit> onAudioChunk) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.concurrent.atomic.AtomicBoolean isMuted() {
        return null;
    }
    
    public final boolean isEchoCancellationEnabled() {
        return false;
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    public final boolean start(@org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope scope) {
        return false;
    }
    
    private final void configureAudioEffects(int sessionId) {
    }
    
    private final void releaseAudioEffects() {
    }
    
    public final void stop() {
    }
    
    public final void setMuted(boolean muted) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/jarvis/assistant/audio/AudioRecorder$Companion;", "", "<init>", "()V", "TAG", "", "SAMPLE_RATE", "", "CHANNEL_CONFIG", "AUDIO_FORMAT", "CHUNK_SIZE_BYTES", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}