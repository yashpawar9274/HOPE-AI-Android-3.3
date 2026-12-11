package com.jarvis.assistant.autoreply;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\'\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u0011J8\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0013\u00a8\u0006\u001a"}, d2 = {"Lcom/jarvis/assistant/autoreply/NotificationRuleEngine;", "", "<init>", "()V", "authorizedAutoReplyRule", "Lcom/jarvis/assistant/autoreply/NotificationRule;", "rules", "", "matchingRules", "input", "Lcom/jarvis/assistant/autoreply/NotificationRuleInput;", "isQuietAt", "", "startMinute", "", "endMinute", "nowMinute", "(Ljava/lang/Integer;Ljava/lang/Integer;I)Z", "renderTemplate", "", "template", "appName", "sender", "message", "time", "suggestedReply", "app_debug"})
public final class NotificationRuleEngine {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.autoreply.NotificationRuleEngine INSTANCE = null;
    
    private NotificationRuleEngine() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jarvis.assistant.autoreply.NotificationRule authorizedAutoReplyRule(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.autoreply.NotificationRule> rules) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.autoreply.NotificationRule> matchingRules(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.autoreply.NotificationRuleInput input, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.autoreply.NotificationRule> rules) {
        return null;
    }
    
    public final boolean isQuietAt(@org.jetbrains.annotations.Nullable()
    java.lang.Integer startMinute, @org.jetbrains.annotations.Nullable()
    java.lang.Integer endMinute, int nowMinute) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String renderTemplate(@org.jetbrains.annotations.NotNull()
    java.lang.String template, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    java.lang.String time, @org.jetbrains.annotations.NotNull()
    java.lang.String suggestedReply) {
        return null;
    }
}