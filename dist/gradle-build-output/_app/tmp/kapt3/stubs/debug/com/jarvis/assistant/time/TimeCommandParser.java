package com.jarvis.assistant.time;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u001f\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\u0015"}, d2 = {"Lcom/jarvis/assistant/time/TimeCommandParser;", "", "<init>", "()V", "parseDateTime", "Ljava/time/ZonedDateTime;", "value", "", "zoneId", "Ljava/time/ZoneId;", "parseInstantMillis", "", "(Ljava/lang/String;Ljava/time/ZoneId;)Ljava/lang/Long;", "parseTimerDurationMinutes", "(Ljava/lang/String;)Ljava/lang/Long;", "nextOccurrence", "localTime", "Ljava/time/LocalDateTime;", "recurrence", "now", "Ljava/time/Instant;", "app_debug"})
public final class TimeCommandParser {
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.time.TimeCommandParser INSTANCE = null;
    
    private TimeCommandParser() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.ZonedDateTime parseDateTime(@org.jetbrains.annotations.NotNull()
    java.lang.String value, @org.jetbrains.annotations.NotNull()
    java.time.ZoneId zoneId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long parseInstantMillis(@org.jetbrains.annotations.NotNull()
    java.lang.String value, @org.jetbrains.annotations.NotNull()
    java.time.ZoneId zoneId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long parseTimerDurationMinutes(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.ZonedDateTime nextOccurrence(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime localTime, @org.jetbrains.annotations.NotNull()
    java.lang.String recurrence, @org.jetbrains.annotations.NotNull()
    java.time.Instant now, @org.jetbrains.annotations.NotNull()
    java.time.ZoneId zoneId) {
        return null;
    }
}