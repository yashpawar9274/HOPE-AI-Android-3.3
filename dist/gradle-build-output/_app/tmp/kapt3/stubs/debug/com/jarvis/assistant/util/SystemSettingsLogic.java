package com.jarvis.assistant.util;

/**
 * Pure parsing rules for HOPE's "open a settings screen / change a system setting" tools.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u0006J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0015J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u001bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/jarvis/assistant/util/SystemSettingsLogic;", "", "<init>", "()V", "pageAliases", "", "", "Lcom/jarvis/assistant/util/SystemSettingsLogic$Page;", "knownPages", "", "getKnownPages", "()Ljava/util/List;", "normalizeKey", "raw", "pageFor", "settingAliases", "Lcom/jarvis/assistant/util/SystemSettingsLogic$Setting;", "settingFor", "parseBrightnessPercent", "", "value", "(Ljava/lang/String;)Ljava/lang/Integer;", "percentToBrightness", "percent", "parseTimeoutSeconds", "parseOnOff", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Page", "Setting", "app_debug"})
public final class SystemSettingsLogic {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, com.jarvis.assistant.util.SystemSettingsLogic.Page> pageAliases = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> knownPages = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, com.jarvis.assistant.util.SystemSettingsLogic.Setting> settingAliases = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.SystemSettingsLogic INSTANCE = null;
    
    private SystemSettingsLogic() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getKnownPages() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String normalizeKey(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.util.SystemSettingsLogic.Page pageFor(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.util.SystemSettingsLogic.Setting settingFor(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    /**
     * "70", "70%", "70 percent", "max"/"full" -> 100, "min"/"lowest" -> 1. Result is 1..100.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer parseBrightnessPercent(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    public final int percentToBrightness(int percent) {
        return 0;
    }
    
    /**
     * "30", "30s", "30 seconds", "2 min", "1 minute", "1.5 minutes". Result in 5..1800 seconds.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer parseTimeoutSeconds(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean parseOnOff(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/jarvis/assistant/util/SystemSettingsLogic$Page;", "", "<init>", "(Ljava/lang/String;I)V", "WIFI", "INTERNET", "BLUETOOTH", "AIRPLANE", "DISPLAY", "SOUND", "BATTERY", "LOCATION", "NFC", "APPS", "NOTIFICATION_ACCESS", "ACCESSIBILITY", "DEFAULT_APPS", "DATE_TIME", "LANGUAGE", "STORAGE", "PRIVACY", "SECURITY", "MOBILE_NETWORK", "DEVELOPER", "ALL", "app_debug"})
    public static enum Page {
        /*public static final*/ WIFI /* = new WIFI() */,
        /*public static final*/ INTERNET /* = new INTERNET() */,
        /*public static final*/ BLUETOOTH /* = new BLUETOOTH() */,
        /*public static final*/ AIRPLANE /* = new AIRPLANE() */,
        /*public static final*/ DISPLAY /* = new DISPLAY() */,
        /*public static final*/ SOUND /* = new SOUND() */,
        /*public static final*/ BATTERY /* = new BATTERY() */,
        /*public static final*/ LOCATION /* = new LOCATION() */,
        /*public static final*/ NFC /* = new NFC() */,
        /*public static final*/ APPS /* = new APPS() */,
        /*public static final*/ NOTIFICATION_ACCESS /* = new NOTIFICATION_ACCESS() */,
        /*public static final*/ ACCESSIBILITY /* = new ACCESSIBILITY() */,
        /*public static final*/ DEFAULT_APPS /* = new DEFAULT_APPS() */,
        /*public static final*/ DATE_TIME /* = new DATE_TIME() */,
        /*public static final*/ LANGUAGE /* = new LANGUAGE() */,
        /*public static final*/ STORAGE /* = new STORAGE() */,
        /*public static final*/ PRIVACY /* = new PRIVACY() */,
        /*public static final*/ SECURITY /* = new SECURITY() */,
        /*public static final*/ MOBILE_NETWORK /* = new MOBILE_NETWORK() */,
        /*public static final*/ DEVELOPER /* = new DEVELOPER() */,
        /*public static final*/ ALL /* = new ALL() */;
        
        Page() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.util.SystemSettingsLogic.Page> getEntries() {
            return null;
        }
    }
    
    /**
     * Settings HOPE can change directly (needs "Modify system settings").
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/jarvis/assistant/util/SystemSettingsLogic$Setting;", "", "<init>", "(Ljava/lang/String;I)V", "BRIGHTNESS_PERCENT", "SCREEN_TIMEOUT_SECONDS", "AUTO_ROTATE", "app_debug"})
    public static enum Setting {
        /*public static final*/ BRIGHTNESS_PERCENT /* = new BRIGHTNESS_PERCENT() */,
        /*public static final*/ SCREEN_TIMEOUT_SECONDS /* = new SCREEN_TIMEOUT_SECONDS() */,
        /*public static final*/ AUTO_ROTATE /* = new AUTO_ROTATE() */;
        
        Setting() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.jarvis.assistant.util.SystemSettingsLogic.Setting> getEntries() {
            return null;
        }
    }
}