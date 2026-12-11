package com.jarvis.assistant.ai

import com.jarvis.assistant.data.model.GeminiConstants
import com.jarvis.assistant.util.PromptGenerator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PersonaEngineTest {
    @Test
    fun allSupportedPersonasResolveToIndependentProfiles() {
        val personas = listOf(
            GeminiConstants.PERSONALITY_HOPE to AssistantPersona.HOPE,
            GeminiConstants.PERSONALITY_ULTRON to AssistantPersona.ULTRON,
            GeminiConstants.PERSONALITY_EDITH to AssistantPersona.EDITH,
            GeminiConstants.PERSONALITY_FRIDAY to AssistantPersona.FRIDAY
        )

        personas.forEach { (name, expected) ->
            assertEquals(expected, PersonaEngine.resolve(name))
        }
        assertEquals(
            personas.size,
            personas.map { PersonaEngine.promptFor(it.first) }.distinct().size
        )
        assertEquals(
            personas.size,
            personas.map { PersonaEngine.resolve(it.first).defaultVoice }.distinct().size
        )
    }

    @Test
    fun eachPromptPreservesItsPersonaIdentity() {
        listOf(
            GeminiConstants.PERSONALITY_HOPE,
            GeminiConstants.PERSONALITY_ULTRON,
            GeminiConstants.PERSONALITY_EDITH,
            GeminiConstants.PERSONALITY_FRIDAY
        ).forEach { name ->
            assertTrue(PersonaEngine.promptFor(name, "Yash").contains("[PERSONA: $name]"))
        }
        assertTrue(PersonaEngine.promptFor(GeminiConstants.PERSONALITY_ULTRON).contains("Never identify as HOPE"))
        assertTrue(PersonaEngine.promptFor(GeminiConstants.PERSONALITY_EDITH).contains("Always identify as EDITH"))
        assertTrue(PersonaEngine.promptFor(GeminiConstants.PERSONALITY_FRIDAY).contains("Always identify as FRIDAY"))
    }

    @Test
    fun generatedConversationPromptUsesTheActiveIdentity() {
        GeminiConstants.SUPPORTED_PERSONALITIES.forEach { name ->
            val persona = PersonaEngine.resolve(name)
            val prompt = PromptGenerator.generateSystemPrompt(
                personality = name,
                userName = "Yash",
                voiceName = persona.defaultVoice,
                automaticPersonaSwitchingEnabled = false
            )
            assertTrue(prompt.contains("You are ${persona.displayName}, HOPE's active assistant."))
        }
    }
}
