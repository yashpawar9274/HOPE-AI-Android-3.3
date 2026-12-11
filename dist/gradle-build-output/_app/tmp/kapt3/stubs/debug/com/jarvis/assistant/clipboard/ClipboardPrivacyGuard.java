package com.jarvis.assistant.clipboard;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/jarvis/assistant/clipboard/ClipboardPrivacyGuard;", "", "<init>", "()V", "sensitivePatterns", "", "Lkotlin/text/Regex;", "isSensitive", "", "text", "", "app_debug"})
public final class ClipboardPrivacyGuard {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.text.Regex> sensitivePatterns = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.clipboard.ClipboardPrivacyGuard INSTANCE = null;
    
    private ClipboardPrivacyGuard() {
        super();
    }
    
    public final boolean isSensitive(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
}