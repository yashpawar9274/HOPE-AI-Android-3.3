package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J$\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001c\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/jarvis/assistant/autoreply/AutoReplyPolicy;", "", "<init>", "()V", "supportedPackages", "", "", "isSupportedPackage", "", "packageName", "defaultSmsPackage", "chatKey", "conversation", "isChatAllowed", "excludedChats", "", "Lcom/jarvis/assistant/autoreply/AutoReplyChat;", "notificationTextOrLatestMessage", "text", "incomingMessages", "sensitiveContentPattern", "Lkotlin/text/Regex;", "containsSensitiveContent", "app_debug"})
public final class AutoReplyPolicy {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> supportedPackages = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex sensitiveContentPattern = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.AutoReplyPolicy INSTANCE = null;
    
    private AutoReplyPolicy() {
        super();
    }
    
    public final boolean isSupportedPackage(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.Nullable()
    java.lang.String defaultSmsPackage) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String chatKey(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String conversation) {
        return null;
    }
    
    public final boolean isChatAllowed(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String conversation, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.autoreply.AutoReplyChat> excludedChats) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String notificationTextOrLatestMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> incomingMessages) {
        return null;
    }
    
    public final boolean containsSensitiveContent(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
}