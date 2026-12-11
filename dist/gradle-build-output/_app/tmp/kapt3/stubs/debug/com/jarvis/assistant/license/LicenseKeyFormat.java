package com.jarvis.assistant.license;

/**
 * HOPE licence key format: HOPE-XXXXX-XXXXX-XXXXX-XXXXX
 * 20 symbols from the Crockford base32 alphabet (0-9 A-Z without I, L, O, U).
 * Like the server, we read O as 0 and I / L as 1 so pasting is forgiving.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/jarvis/assistant/license/LicenseKeyFormat;", "", "<init>", "()V", "PREFIX", "", "SYMBOL_COUNT", "", "GROUP_SIZE", "ALPHABET", "format", "raw", "symbols", "formatted", "isComplete", "", "isValid", "app_debug"})
public final class LicenseKeyFormat {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREFIX = "HOPE";
    public static final int SYMBOL_COUNT = 20;
    public static final int GROUP_SIZE = 5;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ";
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.license.LicenseKeyFormat INSTANCE = null;
    
    private LicenseKeyFormat() {
        super();
    }
    
    /**
     * Formats whatever the user typed or pasted into HOPE-XXXXX-XXXXX-XXXXX-XXXXX (as far as it goes).
     * Safe to call on every keystroke.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String format(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    /**
     * The 20 key symbols of an already formatted key (no prefix, no dashes).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String symbols(@org.jetbrains.annotations.NotNull()
    java.lang.String formatted) {
        return null;
    }
    
    /**
     * True only for a complete key with 20 valid symbols.
     */
    public final boolean isComplete(@org.jetbrains.annotations.NotNull()
    java.lang.String formatted) {
        return false;
    }
    
    public final boolean isValid(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return false;
    }
}