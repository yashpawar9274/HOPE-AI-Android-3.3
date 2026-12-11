package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006JB\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0012\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/jarvis/assistant/autoreply/DirectQueryAlertEngine;", "", "<init>", "()V", "questionWords", "", "", "requestWords", "importantWords", "promotionalWords", "classify", "Lcom/jarvis/assistant/autoreply/DirectQueryIntent;", "message", "categorize", "Lcom/jarvis/assistant/autoreply/MessageCategory;", "isGroup", "", "summarize", "language", "create", "Lcom/jarvis/assistant/autoreply/DirectQueryAlert;", "notificationKey", "packageName", "sender", "receivedAt", "", "app_debug"})
public final class DirectQueryAlertEngine {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> questionWords = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> requestWords = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> importantWords = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> promotionalWords = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.DirectQueryAlertEngine INSTANCE = null;
    
    private DirectQueryAlertEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.autoreply.DirectQueryIntent classify(@org.jetbrains.annotations.NotNull()
    java.lang.String message) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.autoreply.MessageCategory categorize(@org.jetbrains.annotations.NotNull()
    java.lang.String message, boolean isGroup) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String summarize(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    java.lang.String language) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.autoreply.DirectQueryAlert create(@org.jetbrains.annotations.NotNull()
    java.lang.String notificationKey, @org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String message, boolean isGroup, long receivedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String language) {
        return null;
    }
}