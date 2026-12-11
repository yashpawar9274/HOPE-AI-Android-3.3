package com.jarvis.assistant.telephony;

/**
 * Caller-specific background: the contact photo (blurred and dimmed) or a colour set from the name.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J(\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ \u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/jarvis/assistant/telephony/CallerBackground;", "", "<init>", "()V", "TAG", "", "gradientFor", "", "name", "loadBlurredPhoto", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "number", "targetWidth", "", "targetHeight", "blur", "source", "width", "height", "app_debug"})
public final class CallerBackground {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "CallerBackground";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.telephony.CallerBackground INSTANCE = null;
    
    private CallerBackground() {
        super();
    }
    
    /**
     * Three colours (top, middle, bottom) that are the same for the same caller every time.
     */
    @org.jetbrains.annotations.NotNull()
    public final int[] gradientFor(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
        return null;
    }
    
    /**
     * Blocking: call from a background thread. Returns null when the caller has no photo.
     */
    @org.jetbrains.annotations.Nullable()
    public final android.graphics.Bitmap loadBlurredPhoto(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String number, int targetWidth, int targetHeight) {
        return null;
    }
    
    /**
     * Cheap, dependency-free blur: shrink a lot, then scale back up with filtering.
     */
    private final android.graphics.Bitmap blur(android.graphics.Bitmap source, int width, int height) {
        return null;
    }
}