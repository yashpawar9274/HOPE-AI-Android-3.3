package com.jarvis.assistant.news

data class NewsItem(
    val headline: String,
    val summary: String,
    val publisher: String,
    val sourceUrl: String,
    val publishedAt: Long
)

data class NewsBriefing(
    val dateKey: String,
    val fetchedAt: Long,
    val items: List<NewsItem>
) {
    val isComplete: Boolean get() = items.size == 3 &&
        items.all { it.headline.isNotBlank() && it.publisher.isNotBlank() && it.sourceUrl.startsWith("https://") }
}
