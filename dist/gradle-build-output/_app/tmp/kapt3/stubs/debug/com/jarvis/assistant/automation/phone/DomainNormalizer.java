package com.jarvis.assistant.automation.phone;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u000e\u001a\u00020\u0006J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jarvis/assistant/automation/phone/DomainNormalizer;", "", "<init>", "()V", "KNOWN_DOMAINS", "", "", "isKnownWebAlias", "", "target", "normalizeToUrl", "raw", "extractMultipleUrls", "", "input", "levenshtein", "", "s1", "s2", "app_debug"})
public final class DomainNormalizer {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.lang.String> KNOWN_DOMAINS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.automation.phone.DomainNormalizer INSTANCE = null;
    
    private DomainNormalizer() {
        super();
    }
    
    public final boolean isKnownWebAlias(@org.jetbrains.annotations.NotNull()
    java.lang.String target) {
        return false;
    }
    
    /**
     * Normalizes a raw string (spoken domain or website alias) into a full valid URL.
     * e.g. "wersel.com" -> "https://vercel.com"
     * e.g. "wersel" -> "https://vercel.com"
     * e.g. "github.com" -> "https://github.com"
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String normalizeToUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String raw) {
        return null;
    }
    
    /**
     * Extracts one or more target website URLs from a user speech string.
     * Handles:
     * - "open vercel.com and github.com" -> ["https://vercel.com", "https://github.com"]
     * - "open vercel, github and twitter" -> ["https://vercel.com", "https://github.com", "https://x.com"]
     * - "open youtube.com and chatgpt" -> ["https://youtube.com", "https://chatgpt.com"]
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> extractMultipleUrls(@org.jetbrains.annotations.NotNull()
    java.lang.String input) {
        return null;
    }
    
    private final int levenshtein(java.lang.String s1, java.lang.String s2) {
        return 0;
    }
}