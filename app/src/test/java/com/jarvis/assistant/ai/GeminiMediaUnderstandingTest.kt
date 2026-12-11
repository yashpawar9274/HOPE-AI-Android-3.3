package com.jarvis.assistant.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test

class GeminiMediaUnderstandingTest {
    @Test
    fun acceptsSupportedImageAndAudioMimeTypes() {
        GeminiMediaInputPolicy.requireImage(byteArrayOf(1), "image/webp")
        GeminiMediaInputPolicy.requireAudio(byteArrayOf(1), "audio/ogg")
    }

    @Test
    fun rejectsUnsupportedMimeTypesAndEmptyMedia() {
        assertThrows(IllegalArgumentException::class.java) {
            GeminiMediaInputPolicy.requireImage(byteArrayOf(1), "image/gif")
        }
        assertThrows(IllegalArgumentException::class.java) {
            GeminiMediaInputPolicy.requireAudio(byteArrayOf(1), "audio/aac")
        }
        assertThrows(IllegalArgumentException::class.java) {
            GeminiMediaInputPolicy.requireImage(byteArrayOf(), "image/png")
        }
        assertThrows(IllegalArgumentException::class.java) {
            GeminiMediaInputPolicy.requireAudio(byteArrayOf(), "audio/wav")
        }
    }

    @Test
    fun parsesStructuredVisionAndAudioWithoutInventingOptionalSpeakerData() {
        val vision = HopeGeminiVisionService.parseVisionResult(
            """{"description":"A red cup","extracted_text":"","detected_objects":["cup"],"visual_context":"Table","uncertainty":"None","limitations":"","suggested_response_context":"Ask about the cup"}"""
        )
        val audio = HopeGeminiAudioService.parseAudioResult(
            """{"transcript":"नमस्ते","detected_language":"Hindi","summary":"Greeting","speaker_information":"","user_requests":[],"uncertainty":"Last word unclear","response_context":"Reply in Hindi"}"""
        )

        assertEquals("A red cup", vision.description)
        assertEquals(listOf("cup"), vision.detectedObjects)
        assertEquals("नमस्ते", audio.transcript)
        assertNull(audio.speakerInformation)
        assertFalse(audio.uncertainty.isBlank())
    }

    @Test
    fun rejectsMalformedStructuredOutput() {
        assertThrows(IllegalStateException::class.java) {
            HopeGeminiAudioService.parseAudioResult("not json")
        }
    }
}
