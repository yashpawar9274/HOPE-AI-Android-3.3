package com.jarvis.assistant.clipboard;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardImageProcessor;", "", "contentResolver", "Landroid/content/ContentResolver;", "<init>", "(Landroid/content/ContentResolver;)V", "loadPreview", "Landroid/graphics/Bitmap;", "uri", "Landroid/net/Uri;", "declaredMimeType", "", "toGeminiInput", "Lcom/jarvis/assistant/clipboard/GeminiImageInput;", "readImage", "Lcom/jarvis/assistant/clipboard/ClipboardImageProcessor$ImageBytes;", "matchesFormat", "", "bytes", "", "mimeType", "calculateInSampleSize", "", "width", "height", "maxEdge", "normalizeMimeType", "value", "ImageBytes", "Companion", "app_debug"})
public final class ClipboardImageProcessor {
    @org.jetbrains.annotations.NotNull()
    private final android.content.ContentResolver contentResolver = null;
    @java.lang.Deprecated()
    public static final int MAX_IMAGE_BYTES = 8388608;
    @java.lang.Deprecated()
    public static final long MAX_IMAGE_PIXELS = 40000000L;
    @java.lang.Deprecated()
    public static final int PREVIEW_MAX_EDGE = 720;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> SUPPORTED_MIME_TYPES = null;
    @org.jetbrains.annotations.NotNull()
    private static final byte[] PNG_SIGNATURE = {(byte)-119, (byte)80, (byte)78, (byte)71, (byte)13, (byte)10, (byte)26, (byte)10};
    @org.jetbrains.annotations.NotNull()
    private static final com.jarvis.assistant.clipboard.ClipboardImageProcessor.Companion Companion = null;
    
    public ClipboardImageProcessor(@org.jetbrains.annotations.NotNull()
    android.content.ContentResolver contentResolver) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.graphics.Bitmap loadPreview(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.Nullable()
    java.lang.String declaredMimeType) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.clipboard.GeminiImageInput toGeminiInput(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.Nullable()
    java.lang.String declaredMimeType) {
        return null;
    }
    
    private final com.jarvis.assistant.clipboard.ClipboardImageProcessor.ImageBytes readImage(android.net.Uri uri, java.lang.String declaredMimeType) {
        return null;
    }
    
    private final boolean matchesFormat(byte[] bytes, java.lang.String mimeType) {
        return false;
    }
    
    private final int calculateInSampleSize(int width, int height, int maxEdge) {
        return 0;
    }
    
    private final java.lang.String normalizeMimeType(java.lang.String value) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardImageProcessor$Companion;", "", "<init>", "()V", "MAX_IMAGE_BYTES", "", "MAX_IMAGE_PIXELS", "", "PREVIEW_MAX_EDGE", "SUPPORTED_MIME_TYPES", "", "", "getSUPPORTED_MIME_TYPES", "()Ljava/util/Set;", "PNG_SIGNATURE", "", "getPNG_SIGNATURE", "()[B", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Set<java.lang.String> getSUPPORTED_MIME_TYPES() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final byte[] getPNG_SIGNATURE() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardImageProcessor$ImageBytes;", "", "mimeType", "", "bytes", "", "<init>", "(Ljava/lang/String;[B)V", "getMimeType", "()Ljava/lang/String;", "getBytes", "()[B", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class ImageBytes {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String mimeType = null;
        @org.jetbrains.annotations.NotNull()
        private final byte[] bytes = null;
        
        public ImageBytes(@org.jetbrains.annotations.NotNull()
        java.lang.String mimeType, @org.jetbrains.annotations.NotNull()
        byte[] bytes) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMimeType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final byte[] getBytes() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final byte[] component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.clipboard.ClipboardImageProcessor.ImageBytes copy(@org.jetbrains.annotations.NotNull()
        java.lang.String mimeType, @org.jetbrains.annotations.NotNull()
        byte[] bytes) {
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
}