package com.jarvis.assistant.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PersonaNameRecognitionTest {
    @Test
    fun recognizesAllTwelveCrossPersonaVocatives() {
        AssistantPersona.entries.forEach { active ->
            AssistantPersona.entries.filterNot { it == active }.forEach { addressed ->
                val result = PersonaNameRecognition.classify(
                    "${addressed.displayName}, remind me tomorrow at 7 AM.",
                    active.displayName
                )
                assertEquals(active, result.activePersona)
                assertEquals(addressed, result.addressedPersona)
                assertEquals(PersonaRequestIntent.ADDRESSED_PERSONA_NAME, result.intent)
                assertTrue(result.includesTaskRequest)
            }
        }
    }

    @Test
    fun recognizesOwnNameWithoutMistakingOrdinaryMentionsForAddress() {
        val ownName = PersonaNameRecognition.classify(
            "Hey EDITH, what's my schedule?",
            AssistantPersona.EDITH.displayName
        )
        val ordinaryMention = PersonaNameRecognition.classify(
            "I hope Friday is a good day.",
            AssistantPersona.ULTRON.displayName
        )

        assertEquals(PersonaRequestIntent.ACTIVE_PERSONA_NAME, ownName.intent)
        assertEquals(AssistantPersona.EDITH, ownName.addressedPersona)
        assertEquals(PersonaRequestIntent.GENERAL_CONVERSATION, ordinaryMention.intent)
        assertEquals(null, ordinaryMention.addressedPersona)
    }

    @Test
    fun separatesTaskRequestsAndGeneralConversationWithoutPersonaNames() {
        val task = PersonaNameRecognition.classify("Show my pending tasks.", "ULTRON")
        val general = PersonaNameRecognition.classify("Friday is a good day.", "ULTRON")

        assertEquals(PersonaRequestIntent.TASK_REQUEST, task.intent)
        assertEquals(null, task.mentionedPersona)
        assertEquals(PersonaRequestIntent.GENERAL_CONVERSATION, general.intent)
        assertEquals(AssistantPersona.FRIDAY, general.mentionedPersona)
        assertEquals(null, general.addressedPersona)
    }

    @Test
    fun detectsExplicitSwitchPhrasesAndSpeechRecognitionVariants() {
        assertTrue(
            PersonaNameRecognition.isExplicitSwitchRequest(
                "Switch to ULTRON.",
                AssistantPersona.ULTRON
            )
        )
        assertTrue(
            PersonaNameRecognition.isExplicitSwitchRequest(
                "HOPE, come online.",
                AssistantPersona.HOPE
            )
        )
        assertTrue(
            PersonaNameRecognition.isExplicitSwitchRequest(
                "Mujhe Friday chahiye.",
                AssistantPersona.FRIDAY
            )
        )
        assertTrue(
            PersonaNameRecognition.classify(
                "Fryday, set a timer for ten minutes.",
                AssistantPersona.ULTRON.displayName
            ).addressedPersona == AssistantPersona.FRIDAY
        )
        assertTrue(
            PersonaNameRecognition.classify(
                "U L T R O N, check my pending tasks.",
                AssistantPersona.HOPE.displayName
            ).addressedPersona == AssistantPersona.ULTRON
        )
        assertFalse(
            PersonaNameRecognition.isExplicitSwitchRequest(
                "I hope this Friday works.",
                AssistantPersona.HOPE
            )
        )
        assertTrue(PersonaNameRecognition.isAffirmative("Yes, switch to HOPE."))
        assertTrue(PersonaNameRecognition.isActivePersonaConfirmation("No, you handle it."))
    }

    @Test
    fun recognizesHindiAndMiddleSentenceAddressing() {
        val hindi = PersonaNameRecognition.classify(
            "HOPE, ek timer lagao.",
            AssistantPersona.ULTRON.displayName
        )
        val middle = PersonaNameRecognition.classify(
            "Please remind me, FRIDAY, to call Mom.",
            AssistantPersona.EDITH.displayName
        )

        assertEquals(AssistantPersona.HOPE, hindi.addressedPersona)
        assertEquals(AssistantPersona.FRIDAY, middle.addressedPersona)

        val devanagari = PersonaNameRecognition.classify(
            "होप, कल सुबह का schedule बना दो।",
            AssistantPersona.ULTRON.displayName
        )
        assertEquals(AssistantPersona.HOPE, devanagari.addressedPersona)
        assertTrue(
            PersonaNameRecognition.isExplicitSwitchRequest(
                "मुझे फ्राइडे चाहिए।",
                AssistantPersona.FRIDAY
            )
        )
    }
}
