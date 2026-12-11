package com.jarvis.assistant.audio;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0001#BM\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0019\u001a\u00020\bH\u0002J\u0006\u0010\u001b\u001a\u00020\bJ\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0013J\u0006\u0010\u001f\u001a\u00020\bJ\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010 \u001a\u00020\bJ\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0013H\u0002R)\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R)\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/jarvis/assistant/audio/AudioPlayer;", "", "onPlaybackStateChanged", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isPlaying", "", "onPlaybackAmplitude", "", "amplitude", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "audioTrack", "Landroid/media/AudioTrack;", "trackLock", "audioQueue", "Ljava/util/concurrent/LinkedBlockingQueue;", "", "isRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPlayingState", "playbackThread", "Ljava/lang/Thread;", "initAudioTrack", "isTurnComplete", "notifyTurnComplete", "start", "enqueueAudio", "pcmData", "flush", "release", "writeToTrack", "chunk", "Companion", "app_debug"})
public final class AudioPlayer {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onPlaybackStateChanged = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> onPlaybackAmplitude = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AudioPlayer";
    public static final int SAMPLE_RATE = 24000;
    public static final int CHANNEL_CONFIG = android.media.AudioFormat.CHANNEL_OUT_MONO;
    public static final int AUDIO_FORMAT = android.media.AudioFormat.ENCODING_PCM_16BIT;
    @org.jetbrains.annotations.Nullable()
    private android.media.AudioTrack audioTrack;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object trackLock = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.LinkedBlockingQueue<byte[]> audioQueue = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isRunning = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isPlayingState = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Thread playbackThread;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean isTurnComplete = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.audio.AudioPlayer.Companion Companion = null;
    
    public AudioPlayer(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onPlaybackStateChanged, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> onPlaybackAmplitude) {
        super();
    }
    
    private final void initAudioTrack() {
    }
    
    public final void notifyTurnComplete() {
    }
    
    public final void start() {
    }
    
    public final void enqueueAudio(@org.jetbrains.annotations.NotNull()
    byte[] pcmData) {
    }
    
    /**
     * Instantly flushes audio playback upon interruption.
     */
    public final void flush() {
    }
    
    public final boolean isPlaying() {
        return false;
    }
    
    public final void release() {
    }
    
    private final void writeToTrack(byte[] chunk) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jarvis/assistant/audio/AudioPlayer$Companion;", "", "<init>", "()V", "TAG", "", "SAMPLE_RATE", "", "CHANNEL_CONFIG", "AUDIO_FORMAT", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}