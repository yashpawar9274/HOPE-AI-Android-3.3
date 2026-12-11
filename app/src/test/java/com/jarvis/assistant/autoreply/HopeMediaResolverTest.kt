package com.jarvis.assistant.autoreply

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HopeMediaResolverTest {
    @Test
    fun validatesMimeAgainstFileSignatures() {
        assertTrue(MediaSignaturePolicy.matches(byteArrayOf(0xFF.toByte(), 0xD8.toByte(), 0xFF.toByte()), "image/jpeg"))
        assertTrue(MediaSignaturePolicy.matches("OggSdata".toByteArray(), "audio/ogg"))
        assertTrue(MediaSignaturePolicy.matches("RIFFxxxxWAVE".toByteArray(), "audio/wav"))
        assertTrue(MediaSignaturePolicy.matches(byteArrayOf(0xFF.toByte(), 0xFB.toByte()), "audio/mpeg"))
        assertFalse(MediaSignaturePolicy.matches("OggSdata".toByteArray(), "image/png"))
        assertFalse(MediaSignaturePolicy.matches(byteArrayOf(1, 2, 3), "image/jpeg"))
    }
}
