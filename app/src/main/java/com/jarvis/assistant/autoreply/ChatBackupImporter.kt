package com.jarvis.assistant.autoreply

import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets
import java.util.Locale

enum class ImportedMessageDirection {
    INCOMING,
    OUTGOING,
    UNKNOWN
}

data class ImportedChatMessage(
    val timestampText: String,
    val sender: String,
    val text: String,
    val direction: ImportedMessageDirection
)

data class ImportedChatBackup(
    val participants: List<String>,
    val messages: List<ImportedChatMessage>
)

data class CommunicationStyleSummary(
    val detectedLanguage: String,
    val averageWordsPerMessage: Double,
    val emojiCount: Int,
    val formality: String,
    val humorSignals: Int,
    val commonPhrases: List<String>
)

data class UserCommunicationProfile(
    val displayName: String,
    val summary: CommunicationStyleSummary,
    val confirmed: Boolean = false
)

data class ContactCommunicationProfile(
    val displayName: String,
    val summary: CommunicationStyleSummary,
    val confirmed: Boolean = false
)

data class ContactRelationshipProfile(
    val displayName: String,
    val category: String? = null,
    val confirmed: Boolean = false
)

data class CommunicationProfileProposal(
    val userProfile: UserCommunicationProfile?,
    val contactProfiles: List<ContactCommunicationProfile>,
    val relationshipProfiles: List<ContactRelationshipProfile>
)

object ChatBackupImporter {
    private val datedLine = Regex("""^(?:\[(.+?)\]|(.+?))\s+-\s+(.*)$""")
    private val senderLine = Regex("""^([^:]{1,120}):\s?(.*)$""")

    fun parse(
        input: InputStream,
        userNames: Set<String> = emptySet()
    ): ImportedChatBackup {
        val normalizedUserNames = userNames.map { it.trim().lowercase(Locale.ROOT) }
            .filter(String::isNotBlank)
            .toSet()
        val messages = ArrayList<ImportedChatMessage>()
        var totalCharacters = 0L
        var previousIndex = -1

        BufferedReader(InputStreamReader(input, StandardCharsets.UTF_8)).use { reader ->
            while (true) {
                val line = reader.readLine() ?: break
                totalCharacters += line.length
                require(totalCharacters <= MAX_BACKUP_CHARACTERS) {
                    "Chat backup exceeds the 20 million character import limit."
                }

                val dated = datedLine.matchEntire(line)
                if (dated == null) {
                    if (previousIndex >= 0 && line.isNotBlank()) {
                        val previous = messages[previousIndex]
                        messages[previousIndex] = previous.copy(text = "${previous.text}\n$line")
                    }
                    continue
                }

                val timestamp = dated.groupValues[1].ifBlank { dated.groupValues[2] }.trim()
                val body = dated.groupValues[3]
                val senderMatch = senderLine.matchEntire(body) ?: continue
                val sender = senderMatch.groupValues[1].trim()
                if (sender.isBlank()) continue

                val direction = when (sender.lowercase(Locale.ROOT)) {
                    in normalizedUserNames -> ImportedMessageDirection.OUTGOING
                    else -> if (normalizedUserNames.isEmpty()) ImportedMessageDirection.UNKNOWN
                    else ImportedMessageDirection.INCOMING
                }
                messages.add(
                    ImportedChatMessage(
                        timestampText = timestamp,
                        sender = sender,
                        text = senderMatch.groupValues[2],
                        direction = direction
                    )
                )
                require(messages.size <= MAX_MESSAGES) {
                    "Chat backup exceeds the 250,000 message import limit."
                }
                previousIndex = messages.lastIndex
            }
        }

        return ImportedChatBackup(
            participants = messages.asSequence().map(ImportedChatMessage::sender).distinct().toList(),
            messages = messages.toList()
        )
    }

    private const val MAX_BACKUP_CHARACTERS = 20_000_000L
    private const val MAX_MESSAGES = 250_000
}

object CommunicationStyleAnalyzer {
    fun proposeProfiles(
        backup: ImportedChatBackup,
        userNames: Set<String>
    ): CommunicationProfileProposal {
        val userNameSet = userNames.map { it.trim().lowercase(Locale.ROOT) }
            .filter(String::isNotBlank)
            .toSet()
        val userMessages = backup.messages.filter {
            it.direction == ImportedMessageDirection.OUTGOING ||
                (it.direction == ImportedMessageDirection.UNKNOWN &&
                    it.sender.lowercase(Locale.ROOT) in userNameSet)
        }
        val contacts = backup.participants.filterNot { it.lowercase(Locale.ROOT) in userNameSet }
        return CommunicationProfileProposal(
            userProfile = userMessages.takeIf { it.isNotEmpty() }?.let {
                UserCommunicationProfile(
                    displayName = userNames.firstOrNull().orEmpty(),
                    summary = summarize(it)
                )
            },
            contactProfiles = contacts.map { name ->
                ContactCommunicationProfile(
                    displayName = name,
                    summary = summarize(backup.messages.filter { it.sender.equals(name, ignoreCase = true) })
                )
            },
            relationshipProfiles = contacts.map(::ContactRelationshipProfile)
        )
    }

    private fun summarize(messages: List<ImportedChatMessage>): CommunicationStyleSummary {
        val texts = messages.map(ImportedChatMessage::text)
        val words = texts.flatMap { it.lowercase(Locale.ROOT).split(WORD_SEPARATOR) }
            .filter { it.length >= 2 && it !in COMMON_WORDS }
        val averageWords = if (texts.isEmpty()) 0.0 else
            texts.sumOf { it.split(WORD_SEPARATOR).count(String::isNotBlank) }.toDouble() / texts.size
        val devanagari = texts.sumOf { text ->
            text.count { it.code in DEVANAGARI_START..DEVANAGARI_END }
        }
        val latin = texts.sumOf { text -> text.count(Char::isLetter) } - devanagari
        val joined = texts.joinToString(" ").lowercase(Locale.ROOT)
        val detectedLanguage = when {
            devanagari > 0 && latin > 0 -> "Hindi/English mixed"
            devanagari > 0 && MARATHI_MARKERS.any(joined::contains) -> "Marathi"
            devanagari > 0 -> "Hindi"
            WORD_BOUNDARY.containsMatchIn(joined) ->
                "Hinglish"
            else -> "English"
        }
        val emojiCount = texts.sumOf { text ->
            text.codePoints().toArray().count(::isEmojiCodePoint)
        }
        val formalSignals = FORMAL_MARKERS.count(joined::contains)
        val casualSignals = CASUAL_MARKERS.count(joined::contains)
        val formality = when {
            formalSignals > casualSignals -> "Formal-leaning"
            casualSignals > 0 -> "Casual-leaning"
            else -> "Not enough evidence"
        }
        return CommunicationStyleSummary(
            detectedLanguage = detectedLanguage,
            averageWordsPerMessage = averageWords,
            emojiCount = emojiCount,
            formality = formality,
            humorSignals = HUMOR_MARKERS.count(joined::contains),
            commonPhrases = commonPhrases(texts)
        )
    }

    private fun commonPhrases(texts: List<String>): List<String> {
        val counts = HashMap<String, Int>()
        texts.forEach { text ->
            val words = text.lowercase(Locale.ROOT).split(WORD_SEPARATOR)
                .filter { it.length >= 2 && it !in COMMON_WORDS }
            words.zipWithNext().forEach { (first, second) ->
                counts["$first $second"] = (counts["$first $second"] ?: 0) + 1
            }
        }
        return counts.entries.asSequence()
            .filter { it.value >= 2 }
            .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })
            .take(MAX_COMMON_PHRASES)
            .map { it.key }
            .toList()
    }

    private fun isEmojiCodePoint(codePoint: Int): Boolean =
        codePoint in 0x1F300..0x1FAFF || codePoint in 0x2600..0x27BF

    private val WORD_SEPARATOR = Regex("""[^\p{L}\p{N}']+""")
    private val WORD_BOUNDARY = Regex("""\b(hai|nahi|kya|mujhe|aap|kaise)\b""")
    private val COMMON_WORDS = setOf("the", "and", "you", "that", "this", "hai", "ka", "ki", "to", "a", "i")
    private val MARATHI_MARKERS = listOf("आहे", "नाही", "म्हणजे", "तुम्ही", "करायचं", "असतं")
    private val FORMAL_MARKERS = listOf("please", "kindly", "regards", "नमस्कार", "कृपया", "धन्यवाद")
    private val CASUAL_MARKERS = listOf("lol", "haha", "bro", "yaar", "अरे", "अच्छा")
    private val HUMOR_MARKERS = listOf("lol", "lmao", "haha", "😂", "🤣", "joke")
    private const val DEVANAGARI_START = 0x0900
    private const val DEVANAGARI_END = 0x097F
    private const val MAX_COMMON_PHRASES = 10
}
