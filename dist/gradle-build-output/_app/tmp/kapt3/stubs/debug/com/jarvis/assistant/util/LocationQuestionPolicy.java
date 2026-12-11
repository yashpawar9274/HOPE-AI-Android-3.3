package com.jarvis.assistant.util;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/jarvis/assistant/util/LocationQuestionPolicy;", "", "<init>", "()V", "currentLocationQuestion", "Lkotlin/text/Regex;", "locationRelevantQuestion", "isCurrentLocationQuestion", "", "text", "", "isLocationRelevant", "app_debug"})
public final class LocationQuestionPolicy {
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex currentLocationQuestion = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex locationRelevantQuestion = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.util.LocationQuestionPolicy INSTANCE = null;
    
    private LocationQuestionPolicy() {
        super();
    }
    
    public final boolean isCurrentLocationQuestion(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
    
    public final boolean isLocationRelevant(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
}