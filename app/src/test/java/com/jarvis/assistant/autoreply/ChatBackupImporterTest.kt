package com.jarvis.assistant.autoreply

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream

class ChatBackupImporterTest {
    @Test
    fun parsesUtf8ParticipantsMultilineMessagesAndDirection() {
        val backupText = """
            12/10/25, 9:15 PM - Me: नमस्ते yaar 😂
            continued line
            12/10/25, 9:16 PM - Asha: हाँ, ठीक है
        """.trimIndent()

        val backup = ChatBackupImporter.parse(
            ByteArrayInputStream(backupText.toByteArray(Charsets.UTF_8)),
            setOf("Me")
        )

        assertEquals(listOf("Me", "Asha"), backup.participants)
        assertEquals(ImportedMessageDirection.OUTGOING, backup.messages[0].direction)
        assertEquals("नमस्ते yaar 😂\ncontinued line", backup.messages[0].text)
        assertEquals(ImportedMessageDirection.INCOMING, backup.messages[1].direction)
        assertEquals("12/10/25, 9:16 PM", backup.messages[1].timestampText)
    }

    @Test
    fun profileProposalsDoNotAssumeRelationshipsOrActivateProfiles() {
        val backup = ChatBackupImporter.parse(
            ByteArrayInputStream(
                "2026-12-10, 21:15 - Me: please call me\n2026-12-10, 21:16 - Asha: yaar hai 😂".toByteArray()
            ),
            setOf("Me")
        )

        val proposal = CommunicationStyleAnalyzer.proposeProfiles(backup, setOf("Me"))

        assertEquals("Me", proposal.userProfile?.displayName)
        assertFalse(proposal.userProfile!!.confirmed)
        assertEquals("Asha", proposal.relationshipProfiles.single().displayName)
        assertNull(proposal.relationshipProfiles.single().category)
        assertFalse(proposal.contactProfiles.single().confirmed)
        assertTrue(proposal.contactProfiles.single().summary.emojiCount > 0)
    }

    @Test
    fun rejectsExcessivelyLargeChatExports() {
        val oversizedLine = "x".repeat(20_000_001)
        val error = org.junit.Assert.assertThrows(IllegalArgumentException::class.java) {
            ChatBackupImporter.parse(ByteArrayInputStream(oversizedLine.toByteArray()))
        }
        assertTrue(error.message!!.contains("20 million"))
    }
}
