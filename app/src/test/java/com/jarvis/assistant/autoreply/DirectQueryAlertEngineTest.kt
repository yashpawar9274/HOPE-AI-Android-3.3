package com.jarvis.assistant.autoreply

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DirectQueryAlertEngineTest {
    @Test
    fun detectsEnglishQuestionsAndRequests() {
        assertEquals(DirectQueryIntent.QUESTION, DirectQueryAlertEngine.classify("When is the meeting?"))
        assertEquals(DirectQueryIntent.REQUEST, DirectQueryAlertEngine.classify("Please send the address"))
        assertEquals(DirectQueryIntent.INFORMATION, DirectQueryAlertEngine.classify("I reached home"))
        assertEquals(DirectQueryIntent.NONE, DirectQueryAlertEngine.classify(" "))
    }

    @Test
    fun detectsHindiAndHinglishQuestions() {
        assertEquals(DirectQueryIntent.QUESTION, DirectQueryAlertEngine.classify("आज meeting कब है"))
        assertEquals(DirectQueryIntent.REQUEST, DirectQueryAlertEngine.classify("Mujhe location bhej do"))
    }

    @Test
    fun categorizesImportantPromotionalAndGroupMessages() {
        assertEquals(MessageCategory.IMPORTANT, DirectQueryAlertEngine.categorize("Urgent payment OTP required", false))
        assertEquals(MessageCategory.PROMOTIONAL, DirectQueryAlertEngine.categorize("50 percent discount offer", false))
        assertEquals(MessageCategory.GROUP, DirectQueryAlertEngine.categorize("Can someone reply?", true))
        assertEquals(MessageCategory.PERSONAL, DirectQueryAlertEngine.categorize("Are you free?", false))
    }

    @Test
    fun createsOnlyAttentionAlertsAndBoundsSummary() {
        val question = DirectQueryAlertEngine.create(
            "key-1", "com.whatsapp", "Rahul",
            "Can you confirm the meeting location?", false, 1234L, "English"
        )
        assertNotNull(question)
        assertEquals(DirectQueryIntent.QUESTION, question?.intent)
        assertTrue(question?.summary?.startsWith("Message: ") == true)

        val information = DirectQueryAlertEngine.create(
            "key-2", "com.instagram.android", "Maya",
            "Reached safely.", false, 1235L
        )
        assertNull(information)

        assertTrue(DirectQueryAlertEngine.summarize("x".repeat(1000), "Hinglish").length <= 220)
    }
}
