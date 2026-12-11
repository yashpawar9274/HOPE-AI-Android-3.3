package com.jarvis.assistant.autoreply

import java.util.Locale

enum class DirectQueryIntent {
    QUESTION,
    REQUEST,
    INFORMATION,
    NONE
}

enum class MessageCategory {
    PERSONAL,
    GROUP,
    PROMOTIONAL,
    IMPORTANT
}

data class DirectQueryAlert(
    val notificationKey: String,
    val packageName: String,
    val sender: String,
    val intent: DirectQueryIntent,
    val category: MessageCategory,
    val summary: String,
    val receivedAt: Long
)

object DirectQueryAlertEngine {
    private val questionWords = setOf(
        "what", "why", "where", "when", "who", "which", "how", "can", "could", "would",
        "will", "should", "is", "are",
        "क्या", "कब", "कौन", "कहाँ", "कैसे", "क्यों", "क्या", "बताओ"
    )
    private val requestWords = setOf(
        "please", "send", "share", "call", "reply", "message", "check", "confirm",
        "बताओ", "भेजो", "करना", "कॉल", "bhej", "bhejo", "karo", "kar", "do"
    )
    private val importantWords = setOf(
        "urgent", "asap", "emergency", "important", "deadline", "payment", "otp",
        "जल्द", "जरूरी", "तुरंत", "आपात"
    )
    private val promotionalWords = setOf(
        "offer", "sale", "discount", "coupon", "subscribe", "promotion",
        "ऑफर", "छूट", "डिस्काउंट"
    )

    fun classify(message: String): DirectQueryIntent {
        val normalized = message.lowercase(Locale("en")).trim()
        if (normalized.isBlank()) return DirectQueryIntent.NONE
        val tokens = normalized.split(Regex("[^\\p{L}\\p{N}]+")).filter(String::isNotBlank)
        return when {
            normalized.endsWith("?") || tokens.any(questionWords::contains) ->
                DirectQueryIntent.QUESTION
            tokens.any(requestWords::contains) -> DirectQueryIntent.REQUEST
            else -> DirectQueryIntent.INFORMATION
        }
    }

    fun categorize(message: String, isGroup: Boolean): MessageCategory {
        val normalized = message.lowercase(Locale("en"))
        if (isGroup) return MessageCategory.GROUP
        val tokens = normalized.split(Regex("[^\\p{L}\\p{N}]+")).filter(String::isNotBlank)
        return when {
            tokens.any(importantWords::contains) -> MessageCategory.IMPORTANT
            tokens.any(promotionalWords::contains) -> MessageCategory.PROMOTIONAL
            else -> MessageCategory.PERSONAL
        }
    }

    fun summarize(message: String, language: String = "Hinglish"): String {
        val clean = message.replace(Regex("\\s+"), " ").trim().take(180)
        if (clean.isBlank()) return "A new attention-needed message arrived."
        val prefix = when (language.lowercase(Locale.ROOT)) {
            "hindi", "hi" -> "संदेश: "
            "english", "en" -> "Message: "
            else -> "Message/Hindi: "
        }
        return (prefix + clean).take(220)
    }

    fun create(
        notificationKey: String,
        packageName: String,
        sender: String,
        message: String,
        isGroup: Boolean,
        receivedAt: Long,
        language: String = "Hinglish"
    ): DirectQueryAlert? {
        val intent = classify(message)
        if (intent == DirectQueryIntent.INFORMATION || intent == DirectQueryIntent.NONE) return null
        return DirectQueryAlert(
            notificationKey = notificationKey,
            packageName = packageName,
            sender = sender.take(120),
            intent = intent,
            category = categorize(message, isGroup),
            summary = summarize(message, language),
            receivedAt = receivedAt
        )
    }
}
