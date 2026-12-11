package com.jarvis.assistant.util;

/**
 * Status checks and Settings shortcuts for the extra permissions on the Permissions screen:
 * personal files, location all the time, secure settings (adb) and the SMS / call-info group.
 * Android never lets an app grant itself these: the owner switches them on in the Android screens
 * these helpers open.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0011\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jarvis/assistant/util/PermissionExtras;", "", "<init>", "()V", "ADB_COMMAND", "", "mediaPermissions", "", "()[Ljava/lang/String;", "missingMediaPermissions", "", "context", "Landroid/content/Context;", "hasMediaAccess", "", "hasAllFilesAccess", "hasFilesAccess", "allFilesIntent", "Landroid/content/Intent;", "allFilesFallbackIntent", "hasForegroundLocation", "hasBackgroundLocation", "callAndSmsPermissions", "missingCallAndSms", "hasWriteSecureSettings", "granted", "permission", "app_debug"})
public final class PermissionExtras {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ADB_COMMAND = "adb shell pm grant com.jarvis.assistant android.permission.WRITE_SECURE_SETTINGS";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.PermissionExtras INSTANCE = null;
    
    private PermissionExtras() {
        super();
    }
    
    /**
     * Runtime permissions for photos, videos and audio (Android 13+) or storage read (older).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String[] mediaPermissions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> missingMediaPermissions(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final boolean hasMediaAccess(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * "All files access" (Android 11+). Older versions use the storage read permission only.
     */
    public final boolean hasAllFilesAccess() {
        return false;
    }
    
    public final boolean hasFilesAccess(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.content.Intent allFilesIntent(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * Fallback for phones that have no per-app "all files" screen.
     */
    @org.jetbrains.annotations.NotNull()
    public final android.content.Intent allFilesFallbackIntent() {
        return null;
    }
    
    public final boolean hasForegroundLocation(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * "Allow all the time" location. Before Android 10 foreground location already works in the background.
     */
    public final boolean hasBackgroundLocation(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * SMS (Meeting Mode texts), call log and phone state (call detection).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String[] callAndSmsPermissions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> missingCallAndSms(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * True only after the owner ran the adb command (see [ADB_COMMAND]).
     */
    public final boolean hasWriteSecureSettings(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    private final boolean granted(android.content.Context context, java.lang.String permission) {
        return false;
    }
}