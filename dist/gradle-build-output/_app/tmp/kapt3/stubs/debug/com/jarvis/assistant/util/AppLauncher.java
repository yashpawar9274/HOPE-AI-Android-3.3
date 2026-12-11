package com.jarvis.assistant.util;

/**
 * Lets HOPE open any app installed on the device by spoken name,
 * e.g. "open YouTube", "open camera", "launch WhatsApp".
 *
 * Supports Dual Apps / Cloned Apps / Multi-user profiles (e.g. Samsung Dual Messenger,
 * Xiaomi Dual Apps, OnePlus Parallel Apps, Android Work Profile) by querying LauncherApps
 * across all active UserHandles.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bJ\'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bJ\'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bR \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher;", "", "<init>", "()V", "getLaunchableApps", "", "Lcom/jarvis/assistant/util/AppLauncher$InstalledApp;", "context", "Landroid/content/Context;", "SPOKEN_ALIASES", "", "", "findMatchingApps", "spokenName", "isDualAppEnabled", "", "packageName", "openAppResult", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "appNumber", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "openApp", "launchApp", "appName", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)Z", "launchInstalledApp", "app", "isAppInstalled", "InstalledApp", "OpenAppResult", "app_debug"})
public final class AppLauncher {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.util.List<java.lang.String>> SPOKEN_ALIASES = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.AppLauncher INSTANCE = null;
    
    private AppLauncher() {
        super();
    }
    
    /**
     * Returns every user-launchable app across all user profiles (main user + dual app profiles).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> getLaunchableApps(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * Finds matching launchable apps for a spoken query.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> findMatchingApps(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String spokenName) {
        return null;
    }
    
    /**
     * Checks if dual app / app cloning is enabled specifically for [packageName] on this device.
     */
    public final boolean isDualAppEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName) {
        return false;
    }
    
    /**
     * Attempts to open an app based on [spokenName] and optional [appNumber] (1 or 2).
     */
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.util.AppLauncher.OpenAppResult openAppResult(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String spokenName, @org.jetbrains.annotations.Nullable()
    java.lang.Integer appNumber) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.util.AppLauncher.InstalledApp openApp(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String spokenName) {
        return null;
    }
    
    public final boolean launchApp(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.Nullable()
    java.lang.Integer appNumber) {
        return false;
    }
    
    public final boolean launchInstalledApp(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.util.AppLauncher.InstalledApp app, int appNumber) {
        return false;
    }
    
    public final boolean isAppInstalled(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String spokenName) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014\u00a8\u0006 "}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher$InstalledApp;", "", "label", "", "packageName", "userHandle", "Landroid/os/UserHandle;", "componentName", "Landroid/content/ComponentName;", "isDualOrWorkProfile", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/UserHandle;Landroid/content/ComponentName;Z)V", "getLabel", "()Ljava/lang/String;", "getPackageName", "getUserHandle", "()Landroid/os/UserHandle;", "getComponentName", "()Landroid/content/ComponentName;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
    public static final class InstalledApp {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String label = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String packageName = null;
        @org.jetbrains.annotations.Nullable()
        private final android.os.UserHandle userHandle = null;
        @org.jetbrains.annotations.Nullable()
        private final android.content.ComponentName componentName = null;
        private final boolean isDualOrWorkProfile = false;
        
        public InstalledApp(@org.jetbrains.annotations.NotNull()
        java.lang.String label, @org.jetbrains.annotations.NotNull()
        java.lang.String packageName, @org.jetbrains.annotations.Nullable()
        android.os.UserHandle userHandle, @org.jetbrains.annotations.Nullable()
        android.content.ComponentName componentName, boolean isDualOrWorkProfile) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLabel() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getPackageName() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final android.os.UserHandle getUserHandle() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final android.content.ComponentName getComponentName() {
            return null;
        }
        
        public final boolean isDualOrWorkProfile() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final android.os.UserHandle component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final android.content.ComponentName component4() {
            return null;
        }
        
        public final boolean component5() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.util.AppLauncher.InstalledApp copy(@org.jetbrains.annotations.NotNull()
        java.lang.String label, @org.jetbrains.annotations.NotNull()
        java.lang.String packageName, @org.jetbrains.annotations.Nullable()
        android.os.UserHandle userHandle, @org.jetbrains.annotations.Nullable()
        android.content.ComponentName componentName, boolean isDualOrWorkProfile) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "", "<init>", "()V", "Success", "MultipleFound", "NotFound", "Failure", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$Failure;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$MultipleFound;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$NotFound;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$Success;", "app_debug"})
    public static abstract class OpenAppResult {
        
        private OpenAppResult() {
            super();
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$Failure;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "<init>", "()V", "app_debug"})
        public static final class Failure extends com.jarvis.assistant.util.AppLauncher.OpenAppResult {
            @org.jetbrains.annotations.NotNull()
            public static final com.jarvis.assistant.util.AppLauncher.OpenAppResult.Failure INSTANCE = null;
            
            private Failure() {
            }
        }
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$MultipleFound;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "appName", "", "matches", "", "Lcom/jarvis/assistant/util/AppLauncher$InstalledApp;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAppName", "()Ljava/lang/String;", "getMatches", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class MultipleFound extends com.jarvis.assistant.util.AppLauncher.OpenAppResult {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String appName = null;
            @org.jetbrains.annotations.NotNull()
            private final java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> matches = null;
            
            public MultipleFound(@org.jetbrains.annotations.NotNull()
            java.lang.String appName, @org.jetbrains.annotations.NotNull()
            java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> matches) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getAppName() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> getMatches() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> component2() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.util.AppLauncher.OpenAppResult.MultipleFound copy(@org.jetbrains.annotations.NotNull()
            java.lang.String appName, @org.jetbrains.annotations.NotNull()
            java.util.List<com.jarvis.assistant.util.AppLauncher.InstalledApp> matches) {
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
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$NotFound;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "appName", "", "<init>", "(Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class NotFound extends com.jarvis.assistant.util.AppLauncher.OpenAppResult {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String appName = null;
            
            public NotFound(@org.jetbrains.annotations.NotNull()
            java.lang.String appName) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getAppName() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.util.AppLauncher.OpenAppResult.NotFound copy(@org.jetbrains.annotations.NotNull()
            java.lang.String appName) {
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
        
        @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult$Success;", "Lcom/jarvis/assistant/util/AppLauncher$OpenAppResult;", "app", "Lcom/jarvis/assistant/util/AppLauncher$InstalledApp;", "<init>", "(Lcom/jarvis/assistant/util/AppLauncher$InstalledApp;)V", "getApp", "()Lcom/jarvis/assistant/util/AppLauncher$InstalledApp;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class Success extends com.jarvis.assistant.util.AppLauncher.OpenAppResult {
            @org.jetbrains.annotations.NotNull()
            private final com.jarvis.assistant.util.AppLauncher.InstalledApp app = null;
            
            public Success(@org.jetbrains.annotations.NotNull()
            com.jarvis.assistant.util.AppLauncher.InstalledApp app) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.util.AppLauncher.InstalledApp getApp() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.util.AppLauncher.InstalledApp component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.jarvis.assistant.util.AppLauncher.OpenAppResult.Success copy(@org.jetbrains.annotations.NotNull()
            com.jarvis.assistant.util.AppLauncher.InstalledApp app) {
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
}