package com.jarvis.assistant.automation.phone;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\u0018\u0000 82\u00020\u0001:\u00018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011J\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010\u001e\u001a\u00020\u0011J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011J\u001c\u0010\"\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110$H\u0086@\u00a2\u0006\u0002\u0010%J\u001c\u0010&\u001a\u00020\u00112\f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00110$H\u0086@\u00a2\u0006\u0002\u0010%J\u000e\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0011J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110$2\u0006\u0010+\u001a\u00020\u0011J\u0010\u0010,\u001a\u0004\u0018\u00010\u00112\u0006\u0010)\u001a\u00020\u0011J\u000e\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0011J\u0012\u0010/\u001a\u0004\u0018\u00010\u00112\u0006\u0010)\u001a\u00020\u0011H\u0002J\u0018\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0011H\u0002J\u0018\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000206H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u00a8\u00069"}, d2 = {"Lcom/jarvis/assistant/automation/phone/PhoneControlManager;", "", "context", "Landroid/content/Context;", "contactResolver", "Lcom/jarvis/assistant/automation/contacts/ContactResolver;", "<init>", "(Landroid/content/Context;Lcom/jarvis/assistant/automation/contacts/ContactResolver;)V", "audioManager", "Landroid/media/AudioManager;", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "isFlashlightOn", "", "isTorchOn", "()Z", "setBrightnessPercent", "", "percent", "", "adjustBrightness", "increase", "setVolumePercent", "adjustVolume", "muteVolume", "mute", "makePhoneCall", "contactOrNumber", "setFlashlight", "enabled", "toggleFlashlight", "findTorchCameraId", "openUrl", "rawUrl", "openUrlsInChromeTabs", "urls", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openMultipleUrls", "rawUrls", "searchWeb", "query", "extractUrlsFromText", "input", "parseTargetUrl", "openApp", "appNameOrPackage", "resolveInstalledPackageByName", "calculateStringSimilarity", "", "s1", "s2", "levenshtein", "lhs", "", "rhs", "Companion", "app_debug"})
public final class PhoneControlManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.Nullable()
    private final com.jarvis.assistant.automation.contacts.ContactResolver contactResolver = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "PhoneControlManager";
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.lang.String> POPULAR_APP_PACKAGES = null;
    @org.jetbrains.annotations.NotNull()
    private final android.media.AudioManager audioManager = null;
    @org.jetbrains.annotations.NotNull()
    private final android.hardware.camera2.CameraManager cameraManager = null;
    @kotlin.jvm.Volatile()
    private volatile boolean isFlashlightOn = false;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.phone.PhoneControlManager.Companion Companion = null;
    
    public PhoneControlManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    com.jarvis.assistant.automation.contacts.ContactResolver contactResolver) {
        super();
    }
    
    public final boolean isTorchOn() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String setBrightnessPercent(int percent) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String adjustBrightness(boolean increase) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String setVolumePercent(int percent) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String adjustVolume(boolean increase) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String muteVolume(boolean mute) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String makePhoneCall(@org.jetbrains.annotations.NotNull()
    java.lang.String contactOrNumber) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String setFlashlight(boolean enabled) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String toggleFlashlight() {
        return null;
    }
    
    private final java.lang.String findTorchCameraId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String openUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String rawUrl) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object openUrlsInChromeTabs(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> urls, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object openMultipleUrls(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> rawUrls, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String searchWeb(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> extractUrlsFromText(@org.jetbrains.annotations.NotNull()
    java.lang.String input) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String parseTargetUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String openApp(@org.jetbrains.annotations.NotNull()
    java.lang.String appNameOrPackage) {
        return null;
    }
    
    private final java.lang.String resolveInstalledPackageByName(java.lang.String query) {
        return null;
    }
    
    private final float calculateStringSimilarity(java.lang.String s1, java.lang.String s2) {
        return 0.0F;
    }
    
    private final int levenshtein(java.lang.CharSequence lhs, java.lang.CharSequence rhs) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jarvis/assistant/automation/phone/PhoneControlManager$Companion;", "", "<init>", "()V", "TAG", "", "POPULAR_APP_PACKAGES", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}