package com.jarvis.assistant.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class GeneralFileAnalysisPolicyTest {
    @Test
    fun recognizesSupportedCommonDocumentImageAndTextFiles() {
        assertEquals(GeneralFileKind.PDF, GeneralFileAnalysisPolicy.classify("application/pdf", "brief.pdf"))
        assertEquals(GeneralFileKind.TEXT, GeneralFileAnalysisPolicy.classify("text/csv", "data.csv"))
        assertEquals(GeneralFileKind.TEXT, GeneralFileAnalysisPolicy.classify("application/octet-stream", "source.kt"))
        assertEquals(GeneralFileKind.IMAGE, GeneralFileAnalysisPolicy.classify("image/webp", "diagram.webp"))
    }

    @Test
    fun rejectsUnsupportedBinaryFileTypes() {
        assertNull(GeneralFileAnalysisPolicy.classify("application/vnd.ms-excel", "sheet.xls"))
        assertNull(GeneralFileAnalysisPolicy.classify("application/octet-stream", "archive.zip"))
    }

    @Test
    fun recognizesSupportedAudioMimeTypesAndFileExtensions() {
        assertEquals(GeneralFileKind.AUDIO, GeneralFileAnalysisPolicy.classify("audio/ogg", "voice.ogg"))
        assertEquals(GeneralFileKind.AUDIO, GeneralFileAnalysisPolicy.classify("audio/wav", "voice.wav"))
        assertEquals(GeneralFileKind.AUDIO, GeneralFileAnalysisPolicy.classify("audio/mpeg", "voice.mp3"))
        assertEquals(GeneralFileKind.AUDIO, GeneralFileAnalysisPolicy.classify("audio/mp4", "voice.m4a"))
        assertEquals(GeneralFileKind.AUDIO, GeneralFileAnalysisPolicy.classify(null, "voice.opus"))
        assertNull(GeneralFileAnalysisPolicy.classify("audio/aac", "voice.aac"))
    }
}
