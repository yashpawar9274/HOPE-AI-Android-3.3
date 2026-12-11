package com.jarvis.assistant.autoreply

import android.app.Notification
import android.net.Uri
import android.service.notification.StatusBarNotification
import androidx.core.app.NotificationCompat

data class NotificationMediaReference(
    val uri: Uri,
    val mimeType: String,
    val messageTimestamp: Long
)

data class ExtractedNotificationMessage(
    val sender: String,
    val text: String,
    val timestamp: Long,
    val media: NotificationMediaReference?
)

data class ExtractedNotificationEvent(
    val eventKey: String,
    val packageName: String,
    val postedAt: Long,
    val conversationTitle: String,
    val messages: List<ExtractedNotificationMessage>,
    val isGroup: Boolean
)

object HopeMessageExtractor {
    fun extract(sbn: StatusBarNotification, ownPackageName: String): ExtractedNotificationEvent? {
        val notification = sbn.notification
        if (sbn.packageName == ownPackageName ||
            notification.flags and Notification.FLAG_GROUP_SUMMARY != 0
        ) return null

        val extras = notification.extras
        val style = NotificationCompat.MessagingStyle.extractMessagingStyleFromNotification(notification)
        val incoming = style?.messages.orEmpty()
            .filter { message -> messageSender(message).isNotBlank() }
            .map { message ->
                val uri = message.dataUri
                val mimeType = message.dataMimeType?.substringBefore(';')?.trim()?.lowercase().orEmpty()
                ExtractedNotificationMessage(
                    sender = messageSender(message).take(120),
                    text = message.text?.toString()?.take(MAX_MESSAGE_CHARS).orEmpty(),
                    timestamp = message.timestamp,
                    media = uri?.takeIf { mimeType.isNotBlank() }?.let {
                        NotificationMediaReference(it, mimeType, message.timestamp)
                    }
                )
            }
        val title = (
            extras?.getCharSequence(Notification.EXTRA_CONVERSATION_TITLE)
                ?: extras?.getCharSequence(Notification.EXTRA_TITLE)
            )?.toString()?.trim()?.take(MAX_TITLE_CHARS).orEmpty()

        val fallbackText = sequenceOf(
            extras?.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString(),
            extras?.getCharSequence(Notification.EXTRA_TEXT)?.toString(),
            extras?.getCharSequenceArray(Notification.EXTRA_TEXT_LINES)?.joinToString("\n") { it.toString() }
        ).filterNotNull().map(String::trim).firstOrNull(String::isNotBlank).orEmpty()
        val messages = if (incoming.isNotEmpty()) incoming else if (fallbackText.isNotBlank()) {
            listOf(
                ExtractedNotificationMessage(
                    sender = title,
                    text = fallbackText.take(MAX_MESSAGE_CHARS),
                    timestamp = sbn.postTime,
                    media = null
                )
            )
        } else emptyList()

        return ExtractedNotificationEvent(
            eventKey = sbn.key,
            packageName = sbn.packageName,
            postedAt = sbn.postTime,
            conversationTitle = title,
            messages = messages,
            isGroup = extras?.getBoolean("android.isGroupConversation", false) == true
        )
    }

    @Suppress("DEPRECATION")
    private fun messageSender(message: NotificationCompat.MessagingStyle.Message): String =
        (message.person?.name ?: message.sender)?.toString()?.trim().orEmpty()

    private const val MAX_MESSAGE_CHARS = 2_000
    private const val MAX_TITLE_CHARS = 120
}
