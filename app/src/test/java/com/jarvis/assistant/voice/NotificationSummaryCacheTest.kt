package com.jarvis.assistant.voice

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NotificationSummaryCacheTest {
    @Test
    fun cacheRetainsRecentlyUsedSummariesWithinItsCapacity() {
        val cache = NotificationSummaryCache(capacity = 2)
        cache.put("first", "First summary")
        cache.put("second", "Second summary")

        assertEquals("First summary", cache.get("first"))
        cache.put("third", "Third summary")

        assertEquals("First summary", cache.get("first"))
        assertNull(cache.get("second"))
        assertEquals("Third summary", cache.get("third"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun cacheRejectsEmptySummaryEntries() {
        NotificationSummaryCache(capacity = 1).put("notification", " ")
    }
}
