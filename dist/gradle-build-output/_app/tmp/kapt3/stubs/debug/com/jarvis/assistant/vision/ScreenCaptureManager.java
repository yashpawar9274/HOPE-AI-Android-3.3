package com.jarvis.assistant.vision;

/**
 * Manages background screen capture via Android's MediaProjection API.
 * Streams real-time downscaled JPEG frames to Gemini Live WebSocket
 * and supports on-demand high-resolution screen verification snapshots.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ?2\u00020\u0001:\u0001?B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010,\u001a\u00020\u0012J\u0010\u0010-\u001a\u00020\u00122\b\b\u0002\u0010.\u001a\u00020$J0\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aH\u0007J \u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020(2\u0006\u00107\u001a\u00020(H\u0002J\u0012\u00108\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u00109\u001a\u00020(J\u0018\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020*2\u0006\u00109\u001a\u00020(H\u0002J\u000e\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020$J\u0006\u0010>\u001a\u00020\u001cR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006@"}, d2 = {"Lcom/jarvis/assistant/vision/ScreenCaptureManager;", "", "<init>", "()V", "mediaProjection", "Landroid/media/projection/MediaProjection;", "virtualDisplay", "Landroid/hardware/display/VirtualDisplay;", "imageReader", "Landroid/media/ImageReader;", "backgroundThread", "Landroid/os/HandlerThread;", "backgroundHandler", "Landroid/os/Handler;", "projectionCallback", "Landroid/media/projection/MediaProjection$Callback;", "_isSharing", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isSharing", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_hasReceivedFrame", "hasReceivedFrame", "getHasReceivedFrame", "onFrameCallback", "Lkotlin/Function1;", "", "", "onStoppedListener", "Lkotlin/Function0;", "getOnStoppedListener", "()Lkotlin/jvm/functions/Function0;", "setOnStoppedListener", "(Lkotlin/jvm/functions/Function0;)V", "lastFrameTime", "", "lastBitmapTime", "minFrameIntervalMs", "framesSent", "", "latestBitmap", "Landroid/graphics/Bitmap;", "bitmapLock", "isScreenShareActive", "hasRecentFrame", "maxAgeMs", "startCapture", "projection", "metrics", "Landroid/util/DisplayMetrics;", "frameListener", "handleImageAvailable", "reader", "width", "height", "captureSnapshotJpeg", "quality", "compressBitmapToJpeg", "bitmap", "setStreamingInterval", "intervalMs", "stopCapture", "Companion", "app_debug"})
public final class ScreenCaptureManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "ScreenCaptureManager";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.vision.ScreenCaptureManager instance;
    @org.jetbrains.annotations.Nullable()
    private android.media.projection.MediaProjection mediaProjection;
    @org.jetbrains.annotations.Nullable()
    private android.hardware.display.VirtualDisplay virtualDisplay;
    @org.jetbrains.annotations.Nullable()
    private android.media.ImageReader imageReader;
    @org.jetbrains.annotations.Nullable()
    private android.os.HandlerThread backgroundThread;
    @org.jetbrains.annotations.Nullable()
    private android.os.Handler backgroundHandler;
    @org.jetbrains.annotations.Nullable()
    private android.media.projection.MediaProjection.Callback projectionCallback;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isSharing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSharing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _hasReceivedFrame = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> hasReceivedFrame = null;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> onFrameCallback;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<kotlin.Unit> onStoppedListener;
    private long lastFrameTime = 0L;
    @kotlin.jvm.Volatile()
    private volatile long lastBitmapTime = 0L;
    private long minFrameIntervalMs = 1000L;
    private int framesSent = 0;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile android.graphics.Bitmap latestBitmap;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object bitmapLock = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.vision.ScreenCaptureManager.Companion Companion = null;
    
    private ScreenCaptureManager() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSharing() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getHasReceivedFrame() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnStoppedListener() {
        return null;
    }
    
    public final void setOnStoppedListener(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> p0) {
    }
    
    public final boolean isScreenShareActive() {
        return false;
    }
    
    public final boolean hasRecentFrame(long maxAgeMs) {
        return false;
    }
    
    @android.annotation.SuppressLint(value = {"WrongConstant"})
    public final boolean startCapture(@org.jetbrains.annotations.NotNull()
    android.media.projection.MediaProjection projection, @org.jetbrains.annotations.NotNull()
    android.util.DisplayMetrics metrics, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> frameListener) {
        return false;
    }
    
    private final void handleImageAvailable(android.media.ImageReader reader, int width, int height) {
    }
    
    /**
     * Captures a single current snapshot of the screen as JPEG bytes.
     * Ideal for immediate verification after an action was executed.
     */
    @org.jetbrains.annotations.Nullable()
    public final byte[] captureSnapshotJpeg(int quality) {
        return null;
    }
    
    private final byte[] compressBitmapToJpeg(android.graphics.Bitmap bitmap, int quality) {
        return null;
    }
    
    public final void setStreamingInterval(long intervalMs) {
    }
    
    public final void stopCapture() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jarvis/assistant/vision/ScreenCaptureManager$Companion;", "", "<init>", "()V", "TAG", "", "instance", "Lcom/jarvis/assistant/vision/ScreenCaptureManager;", "getInstance", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.vision.ScreenCaptureManager getInstance() {
            return null;
        }
    }
}