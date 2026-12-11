package com.jarvis.assistant.news

import com.jarvis.assistant.ai.AssistantPersona
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.ZoneId
import java.time.ZonedDateTime

class NewsBriefingPolicyTest {
    private fun epoch(hour: Int, minute: Int = 0): Long =
        ZonedDateTime.of(2026, 12, 9, hour, minute, 0, 0, ZoneId.of("Asia/Kolkata"))
            .toInstant().toEpochMilli()

    @Test
    fun timeBasedGreetingsFollowIndiaRules() {
        assertEquals("Good morning, Sir.", NewsBriefingPolicy.greetingAt(epoch(5)))
        assertEquals("Good morning, Sir.", NewsBriefingPolicy.greetingAt(epoch(11, 59)))
        assertEquals("Good afternoon, Sir.", NewsBriefingPolicy.greetingAt(epoch(12)))
        assertEquals("Good afternoon, Sir.", NewsBriefingPolicy.greetingAt(epoch(16, 59)))
        assertEquals("Good evening, Sir.", NewsBriefingPolicy.greetingAt(epoch(17)))
        assertEquals("Good evening, Sir.", NewsBriefingPolicy.greetingAt(epoch(20, 59)))
        assertEquals("Good night, Sir.", NewsBriefingPolicy.greetingAt(epoch(21)))
        assertEquals("Good night, Sir.", NewsBriefingPolicy.greetingAt(epoch(4, 59)))
    }

    @Test
    fun duplicateHeadlinesAreRemovedAndExactlyThreeRemain() {
        val one = NewsItem("India launches new AI platform", "One summary", "Reuters", "https://example.com/one", 1)
        val duplicate = one.copy(sourceUrl = "https://example.com/duplicate")
        val two = NewsItem("World markets update", "Two summary", "BBC", "https://example.com/two", 2)
        val three = NewsItem("Technology satellites launch", "Three summary", "TechWire", "https://example.com/three", 3)
        val extra = NewsItem("Another story", "Extra", "Wire", "https://example.com/extra", 4)

        val result = NewsBriefingPolicy.deduplicate(listOf(one, duplicate, two, three, extra))
        assertEquals(3, result.size)
        assertEquals("India launches new AI platform", result[0].headline)
    }

    @Test
    fun incompleteAndInvalidBriefingsAreRejected() {
        val valid = NewsItem("Headline", "Summary", "Publisher", "https://example.com/story", 100)
        assertFalse(NewsBriefing("2026-12-09", 100, listOf(valid)).isComplete)
        assertFalse(NewsBriefing("2026-12-09", 100, listOf(valid, valid, valid.copy(sourceUrl = "http://bad"))).isComplete)
    }

    @Test
    fun personaGreetingsPreserveIdentityAndUltronNeverUsesHope() {
        val ultron = StartupNewsBriefingManager.personaGreeting(AssistantPersona.ULTRON, "Good morning, Sir.")
        val hope = StartupNewsBriefingManager.personaGreeting(AssistantPersona.HOPE, "Good morning, Sir.")
        val friday = StartupNewsBriefingManager.personaGreeting(AssistantPersona.FRIDAY, "Good morning, Sir.")
        val edith = StartupNewsBriefingManager.personaGreeting(AssistantPersona.EDITH, "Good morning, Sir.")

        assertTrue(ultron.contains("ULTRON"))
        assertFalse(ultron.contains("Welcome back to HOPE"))
        assertTrue(hope.contains("HOPE"))
        assertTrue(friday.contains("FRIDAY"))
        assertTrue(edith.contains("EDITH"))
    }

    @Test
    fun spokenBriefingAlwaysIncludesAllThreeVerifiedHeadlinesAndGeneratedSummary() {
        val briefing = NewsBriefing(
            "2026-12-09",
            epoch(9),
            listOf(
                NewsItem("Headline one", "RSS summary one", "Publisher One", "https://example.com/1", epoch(8)),
                NewsItem("Headline two", "RSS summary two", "Publisher Two", "https://example.com/2", epoch(8)),
                NewsItem("Headline three", "RSS summary three", "Publisher Three", "https://example.com/3", epoch(8))
            )
        )

        val speech = StartupNewsBriefingManager.spokenText(
            briefing,
            "English",
            "Gemini summary of the three stories."
        )

        listOf("Headline one", "Headline two", "Headline three", "Publisher One", "Publisher Two", "Publisher Three")
            .forEach { assertTrue(speech.contains(it)) }
        assertTrue(speech.contains("Gemini summary of the three stories."))
        assertFalse(speech.contains("RSS summary one"))
    }
}
