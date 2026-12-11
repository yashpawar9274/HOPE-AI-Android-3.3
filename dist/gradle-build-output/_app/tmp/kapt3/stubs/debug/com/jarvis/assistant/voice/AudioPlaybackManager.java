package com.jarvis.assistant.voice;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u000eJ\b\u0010\u0013\u001a\u00020\u0014H\u0002R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jarvis/assistant/voice/AudioPlaybackManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "audioManager", "Landroid/media/AudioManager;", "activeTrack", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroid/media/AudioTrack;", "play", "", "pcm", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "audioAttributes", "Landroid/media/AudioAttributes;", "Companion", "app_debug"})
public final class AudioPlaybackManager {
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final android.media.AudioManager audioManager = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicReference<android.media.AudioTrack> activeTrack = null;
    @java.lang.Deprecated()
    public static final int SAMPLE_RATE = 24000;
    @java.lang.Deprecated()
    public static final int BYTES_PER_SAMPLE = 2;
    @java.lang.Deprecated()
    public static final long PLAYBACK_TIMEOUT_MS = 5000L;
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.voice.AudioPlaybackManager.Companion Companion = null;
    
    public AudioPlaybackManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object play(@org.jetbrains.annotations.NotNull()
    byte[] pcm, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void stop() {
    }
    
    private final android.media.AudioAttributes audioAttributes() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/voice/AudioPlaybackManager$Companion;", "", "<init>", "()V", "SAMPLE_RATE", "", "BYTES_PER_SAMPLE", "PLAYBACK_TIMEOUT_MS", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}