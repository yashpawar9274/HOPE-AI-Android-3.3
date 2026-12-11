package com.jarvis.assistant.news;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/news/NewsBriefingRepository;", "", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "fetchTopThree", "Lkotlin/Result;", "", "Lcom/jarvis/assistant/news/NewsItem;", "now", "", "fetchTopThree-gIAlu-s", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseRss", "stream", "Ljava/io/InputStream;", "priority", "", "item", "parseRssDate", "value", "", "cleanText", "app_debug"})
public final class NewsBriefingRepository {
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    
    public NewsBriefingRepository(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
    }
    
    private final java.util.List<com.jarvis.assistant.news.NewsItem> parseRss(java.io.InputStream stream, long now) {
        return null;
    }
    
    private final int priority(com.jarvis.assistant.news.NewsItem item, long now) {
        return 0;
    }
    
    private final long parseRssDate(java.lang.String value) {
        return 0L;
    }
    
    private final java.lang.String cleanText(java.lang.String value) {
        return null;
    }
    
    public NewsBriefingRepository() {
        super();
    }
}