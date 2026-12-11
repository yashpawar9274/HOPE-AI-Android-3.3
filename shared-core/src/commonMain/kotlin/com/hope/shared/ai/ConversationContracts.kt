package com.hope.shared.ai

import com.hope.shared.persona.PersonaId

enum class MessageRole {
    USER,
    ASSISTANT
}

data class ConversationMessage(
    val id: String,
    val role: MessageRole,
    val text: String,
    val createdAtEpochMillis: Long
)

data class AiRequest(
    val requestId: String,
    val personaId: PersonaId,
    val messages: List<ConversationMessage>,
    val liveAudioRequested: Boolean = false
)

data class AiTextResponse(
    val requestId: String,
    val text: String,
    val model: String,
    val generatedAtEpochMillis: Long
)

enum class AiConnectionState {
    NOT_CONFIGURED,
    DISCONNECTED,
    CONNECTING,
    READY,
    FAILED
}
