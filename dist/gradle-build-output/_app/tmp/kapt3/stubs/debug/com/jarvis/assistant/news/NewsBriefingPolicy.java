package com.jarvis.assistant.news;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJ\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0015"}, d2 = {"Lcom/jarvis/assistant/news/NewsBriefingPolicy;", "", "<init>", "()V", "indiaZone", "Ljava/time/ZoneId;", "getIndiaZone", "()Ljava/time/ZoneId;", "periodAt", "Lcom/jarvis/assistant/news/BriefingPeriod;", "epochMillis", "", "greetingAt", "", "indiaDateKey", "normalizeHeadline", "value", "deduplicate", "", "Lcom/jarvis/assistant/news/NewsItem;", "items", "app_debug"})
public final class NewsBriefingPolicy {
    @org.jetbrains.annotations.NotNull()
    private static final java.time.ZoneId indiaZone = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.news.NewsBriefingPolicy INSTANCE = null;
    
    private NewsBriefingPolicy() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.ZoneId getIndiaZone() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.news.BriefingPeriod periodAt(long epochMillis) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String greetingAt(long epochMillis) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String indiaDateKey(long epochMillis) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String normalizeHeadline(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jarvis.assistant.news.NewsItem> deduplicate(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.news.NewsItem> items) {
        return null;
    }
}