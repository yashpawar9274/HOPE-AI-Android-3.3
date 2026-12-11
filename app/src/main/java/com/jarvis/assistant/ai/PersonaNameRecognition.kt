package com.jarvis.assistant.ai

import java.util.Locale

enum class PersonaRequestIntent {
    ACTIVE_PERSONA_NAME,
    ADDRESSED_PERSONA_NAME,
    PERSONA_SWITCH_REQUEST,
    TASK_REQUEST,
    GENERAL_CONVERSATION
}

data class PersonaAddressingResult(
    val activePersona: AssistantPersona,
    val mentionedPersona: AssistantPersona?,
    val addressedPersona: AssistantPersona?,
    val intent: PersonaRequestIntent,
    val includesTaskRequest: Boolean
)

object PersonaNameRecognition {
    private const val WORD_START = """(?<![\p{L}\p{N}_])"""
    private const val WORD_END = """(?![\p{L}\p{N}_])"""
    private val taskLanguage = Regex(
        """$WORD_START(?:remind|schedule|set|start|stop|check|show|tell|find|organize|plan|open|create|add|delete|move|finish|complete|timer|task|pending|calendar|deadline|karo|kijiye|lagao|batao|dikhao|yaad|rakho|banao|chalao|dekho|mujhe|लगाओ|बताओ|दिखाओ|याद|रखो|बनाओ|चलाओ|देखो|जांचो|प्लान|शेड्यूल)$WORD_END""",
        RegexOption.IGNORE_CASE
    )
    private val requestAfterName = Regex(
        """(?:please|can|could|would|what|where|when|how|why|who|my|remind|schedule|set|start|stop|check|show|tell|find|organize|plan|open|create|add|delete|move|finish|complete|timer|task|ek|kya|kaise|karo|kijiye|lagao|batao|dikhao|yaad|rakho|banao|chalao|mera|meri)$WORD_END|(?:क्या|कैसे|मेरा|मेरी|मुझे|लगाओ|बताओ|दिखाओ|याद|रखो|बनाओ|चलाओ|देखो|जांचो|प्लान|शेड्यूल)""",
        RegexOption.IGNORE_CASE
    )

    fun classify(text: String, activePersona: String?): PersonaAddressingResult {
        val active = PersonaEngine.resolve(activePersona)
        val clean = text.trim()
        val explicitTarget = AssistantPersona.entries.firstOrNull {
            isExplicitSwitchRequest(clean, it)
        }
        val mentioned = AssistantPersona.entries.firstOrNull { namePattern(it).containsMatchIn(clean) }
        val addressed = AssistantPersona.entries.firstOrNull { isVocative(clean, it) }
        val taskIntent = taskLanguage.containsMatchIn(clean)
        val intent = when {
            explicitTarget != null -> PersonaRequestIntent.PERSONA_SWITCH_REQUEST
            addressed == active -> PersonaRequestIntent.ACTIVE_PERSONA_NAME
            addressed != null -> PersonaRequestIntent.ADDRESSED_PERSONA_NAME
            taskIntent -> PersonaRequestIntent.TASK_REQUEST
            else -> PersonaRequestIntent.GENERAL_CONVERSATION
        }
        return PersonaAddressingResult(active, mentioned, addressed, intent, taskIntent)
    }

    fun explicitSwitchTarget(text: String): AssistantPersona? =
        AssistantPersona.entries.firstOrNull { isExplicitSwitchRequest(text, it) }

    fun identityAwarenessInstructions(activePersona: AssistantPersona): String = """
[CROSS-PERSONA NAME RECOGNITION]
- Your active identity is ${activePersona.displayName}. Recognize HOPE, ULTRON, EDITH, and FRIDAY as distinct assistant names, including natural Hindi, English, and Hinglish speech.
- Distinguish a direct form of address from an ordinary mention. Do not interrupt or correct the user when a name is merely discussed (for example, "I hope it works" or "Friday is busy").
- If the user clearly addresses a different persona, do not switch or execute the attached task yet. Briefly say which persona they addressed and which persona is active, then ask whether they want to switch or want you to handle the request. Preserve the full task request in conversation context.
- Switch only after a clear user instruction. Never infer a switch from a name alone. When the live persona-switch tool is available, call it only for an explicit switch or clear confirmation.
- Do not claim another persona is active. Never introduce yourself using another persona's name. Ask at most one concise handoff question for a request.
""".trimIndent()

    fun isExplicitSwitchRequest(text: String, target: AssistantPersona): Boolean {
        val name = nameExpression(target)
        val patterns = listOf(
            Regex("""$WORD_START(?:switch|change|move)\s+(?:me\s+)?(?:to|into|over\s+to)\s+$name$WORD_END""", RegexOption.IGNORE_CASE),
            Regex("""$WORD_START(?:activate|enable|start|use|select|choose)\s+$name$WORD_END""", RegexOption.IGNORE_CASE),
            Regex("""$WORD_START(?:i\s+want|want|mujhe|मुझे)\s+$name(?:\s+(?:persona|assistant))?$WORD_END""", RegexOption.IGNORE_CASE),
            Regex("""$WORD_START$name\s*[,!:]?\s+(?:come\s+online|go\s+online|be\s+active|activate|come\s+on|online\s+ho|active\s+ho|aa\s+jao|aao|kar\s+do|karo|ऑनलाइन\s+आ\s+जाओ|सक्रिय\s+हो\s+जाओ)$WORD_END""", RegexOption.IGNORE_CASE),
            Regex("""$WORD_START$name\s+(?:pe|par|पर)\s+(?:switch|स्विच)\s+(?:karo|kar|करो|please)$WORD_END""", RegexOption.IGNORE_CASE),
            Regex("""$WORD_START(?:switch|change)\s+(?:to|into)\s+$name$WORD_END""", RegexOption.IGNORE_CASE)
        )
        return patterns.any { it.containsMatchIn(text.trim()) }
    }

    fun isAffirmative(text: String): Boolean {
        val normalized = text.trim().lowercase(Locale.ROOT)
        return normalized in setOf(
            "yes", "yes please", "please switch", "switch", "confirm", "confirmed",
            "go ahead", "haan", "han", "haanji", "theek hai", "kar do", "sure", "okay", "ok"
        ) || normalized.matches(Regex("^(yes|yeah|yep|sure|okay|ok|haan|han)([, ].*)?$"))
    }

    fun isActivePersonaConfirmation(text: String): Boolean =
        Regex(
            """\b(?:no[, ]*)?(?:you handle|let (?:you|the active persona) handle|handle it|just do it|tum kar do|aap kar do|active persona|stay with you)\b""",
            RegexOption.IGNORE_CASE
        ).containsMatchIn(text.trim())

    private fun isVocative(text: String, persona: AssistantPersona): Boolean {
        if (text.isBlank()) return false
        val name = nameExpression(persona)
        val greeting = Regex(
            """^\s*(?:hey|hi|hello|okay|ok|yo)\s*[, ]+\s*$name$WORD_END""",
            RegexOption.IGNORE_CASE
        )
        if (greeting.containsMatchIn(text)) return true

        val directCall = Regex(
            """(?:^|[\n,;.!?])\s*$name$WORD_END(?:\s*[,!:]\s*|\s+(?=${requestAfterName.pattern}))""",
            RegexOption.IGNORE_CASE
        )
        if (directCall.containsMatchIn(text)) return true
        return text.trim().matches(Regex("""^$name\s*[.!?,]*$""", RegexOption.IGNORE_CASE))
    }

    private fun namePattern(persona: AssistantPersona): Regex =
        Regex("""$WORD_START${nameExpression(persona)}$WORD_END""", RegexOption.IGNORE_CASE)

    private fun nameExpression(persona: AssistantPersona): String = when (persona) {
        AssistantPersona.HOPE -> """(?:hope|hoap|होप)"""
        AssistantPersona.ULTRON -> """(?:ul[\s-]*tron|u[\s.-]*l[\s.-]*t[\s.-]*r[\s.-]*o[\s.-]*n|अल्ट्रॉन|अल्ट्रोन)"""
        AssistantPersona.EDITH -> """(?:edith|e[\s.-]*d[\s.-]*i[\s.-]*t[\s.-]*h|एडिथ)"""
        AssistantPersona.FRIDAY -> """(?:friday|fryday|f[\s.-]*r[\s.-]*i[\s.-]*d[\s.-]*a[\s.-]*y|फ्राइडे)"""
    }
}
