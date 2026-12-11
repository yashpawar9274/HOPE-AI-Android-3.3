package com.jarvis.assistant.news

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class NewsBriefingStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun load(): NewsBriefing? {
        val raw = prefs.getString(KEY_BRIEFING, null) ?: return null
        return try {
            val root = JSONObject(raw)
            val items = mutableListOf<NewsItem>()
            val array = root.optJSONArray("items") ?: JSONArray()
            for (i in 0 until array.length()) {
                val item = array.optJSONObject(i) ?: continue
                val url = item.optString("sourceUrl")
                if (!url.startsWith("https://")) continue
                items.add(
                    NewsItem(
                        headline = item.optString("headline").trim(),
                        summary = item.optString("summary").trim(),
                        publisher = item.optString("publisher").trim(),
                        sourceUrl = url,
                        publishedAt = item.optLong("publishedAt")
                    )
                )
            }
            val briefing = NewsBriefing(
                dateKey = root.optString("dateKey"),
                fetchedAt = root.optLong("fetchedAt"),
                items = NewsBriefingPolicy.deduplicate(items)
            )
            briefing.takeIf { it.isComplete }
        } catch (_: Exception) {
            null
        }
    }

    fun save(briefing: NewsBriefing) {
        require(briefing.isComplete) { "A cached briefing must contain exactly three verified RSS items." }
        val root = JSONObject()
            .put("dateKey", briefing.dateKey)
            .put("fetchedAt", briefing.fetchedAt)
            .put("items", JSONArray().apply {
                briefing.items.forEach {
                    put(JSONObject()
                        .put("headline", it.headline)
                        .put("summary", it.summary)
                        .put("publisher", it.publisher)
                        .put("sourceUrl", it.sourceUrl)
                        .put("publishedAt", it.publishedAt))
                }
            })
        check(prefs.edit().putString(KEY_BRIEFING, root.toString()).commit()) {
            "Could not cache the daily news briefing."
        }
        prefs.edit().putString(KEY_HISTORY_PREFIX + briefing.dateKey, root.toString()).apply()
    }

    fun isCurrentForToday(now: Long): Boolean {
        val cached = load() ?: return false
        val age = (now - cached.fetchedAt).coerceAtLeast(0L)
        return cached.dateKey == NewsBriefingPolicy.indiaDateKey(now) && age <= CACHE_TTL_MS
    }

    fun clear() {
        prefs.edit().remove(KEY_BRIEFING).commit()
    }

    fun hasStartupDelivered(dateKey: String): Boolean =
        prefs.getBoolean(KEY_STARTUP_DELIVERED_PREFIX + dateKey, false)

    fun markStartupStarted(dateKey: String) {
        tryMarkStartupStarted(dateKey)
    }

    @Synchronized
    fun tryMarkStartupStarted(dateKey: String): Boolean {
        val key = KEY_STARTUP_STARTED_PREFIX + dateKey
        if (prefs.getBoolean(key, false)) return false
        check(prefs.edit().putBoolean(key, true).commit()) {
            "Could not persist the startup briefing claim."
        }
        return true
    }

    fun hasStartupStarted(dateKey: String): Boolean =
        prefs.getBoolean(KEY_STARTUP_STARTED_PREFIX + dateKey, false)

    fun markStartupDelivered(dateKey: String) {
        prefs.edit().putBoolean(KEY_STARTUP_DELIVERED_PREFIX + dateKey, true).apply()
    }

    companion object {
        private const val PREFS = "hope_news_briefing"
        private const val KEY_BRIEFING = "current_briefing"
        private const val KEY_HISTORY_PREFIX = "history_"
        private const val KEY_STARTUP_STARTED_PREFIX = "startup_started_"
        private const val KEY_STARTUP_DELIVERED_PREFIX = "startup_delivered_"
        const val CACHE_TTL_MS = 6L * 60L * 60L * 1000L
    }
}
