package com.jarvis.assistant.news

import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.Locale

enum class BriefingPeriod(val label: String) {
    MORNING("morning"),
    AFTERNOON("afternoon"),
    EVENING("evening"),
    NIGHT("night")
}

object NewsBriefingPolicy {
    val indiaZone: ZoneId = ZoneId.of("Asia/Kolkata")

    fun periodAt(epochMillis: Long): BriefingPeriod {
        val hour = ZonedDateTime.ofInstant(
            java.time.Instant.ofEpochMilli(epochMillis),
            indiaZone
        ).hour
        return when (hour) {
            in 5..11 -> BriefingPeriod.MORNING
            in 12..16 -> BriefingPeriod.AFTERNOON
            in 17..20 -> BriefingPeriod.EVENING
            else -> BriefingPeriod.NIGHT
        }
    }

    fun greetingAt(epochMillis: Long): String = when (periodAt(epochMillis)) {
        BriefingPeriod.MORNING -> "Good morning, Sir."
        BriefingPeriod.AFTERNOON -> "Good afternoon, Sir."
        BriefingPeriod.EVENING -> "Good evening, Sir."
        BriefingPeriod.NIGHT -> "Good night, Sir."
    }

    fun indiaDateKey(epochMillis: Long): String =
        java.time.Instant.ofEpochMilli(epochMillis).atZone(indiaZone)
            .toLocalDate().toString()

    fun normalizeHeadline(value: String): String =
        value.lowercase(Locale.ROOT)
            .replace(Regex("<[^>]*>"), " ")
            .replace(Regex("[^\\p{L}\\p{N}\\s]+"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

    fun deduplicate(items: List<NewsItem>): List<NewsItem> {
        val seen = linkedSetOf<String>()
        return items.filter {
            val key = normalizeHeadline(it.headline)
            if (key.isBlank() || key in seen) false else {
                seen.add(key)
                true
            }
        }.take(3)
    }
}
