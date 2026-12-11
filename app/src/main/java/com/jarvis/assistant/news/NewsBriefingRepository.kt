package com.jarvis.assistant.news

import android.util.Xml
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.xmlpull.v1.XmlPullParser
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit

class NewsBriefingRepository(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .callTimeout(20, TimeUnit.SECONDS)
        .build()
) {
    suspend fun fetchTopThree(now: Long = System.currentTimeMillis()): Result<List<NewsItem>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val request = Request.Builder()
                    .url("https://news.google.com/rss?hl=en-IN&gl=IN&ceid=IN:en")
                    .header("User-Agent", "HOPE-AI/3.3")
                    .build()
                val response = client.newCall(request).execute()
                response.use {
                    if (!it.isSuccessful) error("News RSS returned HTTP ${it.code}")
                    val body = it.body?.byteStream() ?: error("News RSS returned an empty response")
                    val parsed = parseRss(body, now)
                    val top = NewsBriefingPolicy.deduplicate(
                        parsed.sortedWith(
                            compareByDescending<NewsItem> { priority(it, now) }
                                .thenByDescending { it.publishedAt }
                        )
                    )
                    if (top.size != 3) error("The live news feed did not provide three verified recent stories.")
                    top
                }
            }
        }

    private fun parseRss(stream: java.io.InputStream, now: Long): List<NewsItem> {
        val parser = Xml.newPullParser()
        parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, false)
        parser.setInput(stream, Charsets.UTF_8.name())
        val items = mutableListOf<NewsItem>()
        var event = parser.eventType
        var inItem = false
        var headline = ""
        var summary = ""
        var publisher = ""
        var sourceUrl = ""
        var publishedAt = 0L
        while (event != XmlPullParser.END_DOCUMENT) {
            if (event == XmlPullParser.START_TAG) {
                when (parser.name) {
                    "item" -> {
                        inItem = true
                        headline = ""
                        summary = ""
                        publisher = ""
                        sourceUrl = ""
                        publishedAt = 0L
                    }
                    "title" -> if (inItem) headline = parser.nextText().trim()
                    "description" -> if (inItem) summary = cleanText(parser.nextText())
                    "link" -> if (inItem) sourceUrl = parser.nextText().trim()
                    "source" -> if (inItem) publisher = parser.nextText().trim()
                    "pubDate" -> if (inItem) publishedAt = parseRssDate(parser.nextText())
                }
            } else if (event == XmlPullParser.END_TAG && parser.name == "item" && inItem) {
                val age = now - publishedAt
                if (headline.isNotBlank() && publisher.isNotBlank() &&
                    sourceUrl.startsWith("https://") && publishedAt > 0L &&
                    age in 0L..(36L * 60L * 60L * 1000L)
                ) {
                    items.add(
                        NewsItem(
                            headline = headline.take(180),
                            summary = summary.take(220).ifBlank { "Recent development reported by $publisher." },
                            publisher = publisher.take(80),
                            sourceUrl = sourceUrl,
                            publishedAt = publishedAt
                        )
                    )
                }
                inItem = false
            }
            event = parser.next()
        }
        return items
    }

    private fun priority(item: NewsItem, now: Long): Int {
        val text = (item.headline + " " + item.summary).lowercase(Locale.ROOT)
        val india = text.contains("india") || text.contains("indian") || text.contains("delhi") ||
            text.contains("modi") || text.contains("rbi")
        val technology = text.contains("ai") || text.contains("technology") || text.contains("tech") ||
            text.contains("google") || text.contains("microsoft") || text.contains("openai")
        val world = text.contains("world") || text.contains("global") || text.contains("international")
        val freshness = ((now - item.publishedAt) / (60L * 60L * 1000L)).coerceAtMost(36L)
        return (if (india) 300 else 0) + (if (technology) 200 else 0) +
            (if (world) 100 else 0) - freshness.toInt()
    }

    private fun parseRssDate(value: String): Long =
        runCatching {
            SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", Locale.US).parse(value)?.time ?: 0L
        }.getOrDefault(0L)

    private fun cleanText(value: String): String =
        value.replace(Regex("<[^>]*>"), " ")
            .replace(Regex("&nbsp;|&#160;", RegexOption.IGNORE_CASE), " ")
            .replace(Regex("&amp;", RegexOption.IGNORE_CASE), "&")
            .replace(Regex("\\s+"), " ")
            .trim()
}
