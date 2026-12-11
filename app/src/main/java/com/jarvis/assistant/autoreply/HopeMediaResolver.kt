package com.jarvis.assistant.autoreply

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Process
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.FileNotFoundException
import java.io.IOException

sealed interface NotificationMediaResolution {
    data class Available(val bytes: ByteArray, val mimeType: String) : NotificationMediaResolution
    data class Unavailable(val reason: String) : NotificationMediaResolution
}

object HopeMediaResolver {
    suspend fun resolve(
        context: Context,
        reference: NotificationMediaReference
    ): NotificationMediaResolution = withContext(Dispatchers.IO) {
        val uri = reference.uri
        if (uri.scheme != "content") {
            return@withContext NotificationMediaResolution.Unavailable("MEDIA_UNAVAILABLE")
        }
        val declaredMime = normalizeMime(reference.mimeType)
        val providerMime = normalizeMime(context.contentResolver.getType(uri).orEmpty())
        if (providerMime in SUPPORTED_MIME_TYPES && declaredMime in SUPPORTED_MIME_TYPES &&
            providerMime != declaredMime
        ) {
            return@withContext NotificationMediaResolution.Unavailable("UNSUPPORTED_MIME_TYPE")
        }
        val mimeType = providerMime.takeIf { it in SUPPORTED_MIME_TYPES }
            ?: declaredMime.takeIf { it in SUPPORTED_MIME_TYPES }
            ?: return@withContext NotificationMediaResolution.Unavailable("UNSUPPORTED_MIME_TYPE")
        val permission = context.checkUriPermission(
            uri,
            Process.myPid(),
            Process.myUid(),
            Intent.FLAG_GRANT_READ_URI_PERMISSION
        )
        if (permission != PackageManager.PERMISSION_GRANTED) {
            return@withContext NotificationMediaResolution.Unavailable("MEDIA_UNAVAILABLE")
        }

        try {
            val input = context.contentResolver.openInputStream(uri)
                ?: return@withContext NotificationMediaResolution.Unavailable("MEDIA_UNAVAILABLE")
            val bytes = input.use { readBounded(it, MAX_MEDIA_BYTES) }
            if (!MediaSignaturePolicy.matches(bytes, mimeType)) {
                return@withContext NotificationMediaResolution.Unavailable("INVALID_MEDIA_CONTENT")
            }
            NotificationMediaResolution.Available(bytes, mimeType)
        } catch (_: SecurityException) {
            NotificationMediaResolution.Unavailable("MEDIA_UNAVAILABLE")
        } catch (_: FileNotFoundException) {
            NotificationMediaResolution.Unavailable("MEDIA_UNAVAILABLE")
        } catch (error: IOException) {
            if (error.message == TOO_LARGE_MESSAGE) {
                NotificationMediaResolution.Unavailable("MEDIA_TOO_LARGE")
            } else {
                throw error
            }
        }
    }

    private fun readBounded(input: java.io.InputStream, maxBytes: Int): ByteArray {
        val output = ByteArrayOutputStream(minOf(maxBytes, INITIAL_BUFFER_SIZE))
        val buffer = ByteArray(BUFFER_SIZE)
        var total = 0
        while (true) {
            val count = input.read(buffer)
            if (count < 0) break
            total += count
            if (total > maxBytes) throw IOException(TOO_LARGE_MESSAGE)
            output.write(buffer, 0, count)
        }
        if (total == 0) throw IOException("The media attachment is empty.")
        return output.toByteArray()
    }

    private fun normalizeMime(value: String): String =
        value.substringBefore(';').trim().lowercase()

    private const val MAX_MEDIA_BYTES = 15 * 1024 * 1024
    private const val INITIAL_BUFFER_SIZE = 64 * 1024
    private const val BUFFER_SIZE = 16 * 1024
    private const val TOO_LARGE_MESSAGE = "Notification media exceeds the 15 MB processing limit."
    private val SUPPORTED_MIME_TYPES = setOf(
        "image/jpeg",
        "image/png",
        "image/webp",
        "audio/ogg",
        "audio/wav",
        "audio/mpeg",
        "audio/mp4"
    )
}

object MediaSignaturePolicy {
    fun matches(bytes: ByteArray, mimeType: String): Boolean = when (mimeType) {
        "image/jpeg" -> bytes.startsWith(0xFF, 0xD8, 0xFF)
        "image/png" -> bytes.startsWith(0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A)
        "image/webp" -> bytes.asciiAt(0, "RIFF") && bytes.asciiAt(8, "WEBP")
        "audio/ogg" -> bytes.asciiAt(0, "OggS")
        "audio/wav" -> bytes.asciiAt(0, "RIFF") && bytes.asciiAt(8, "WAVE")
        "audio/mpeg" -> bytes.asciiAt(0, "ID3") ||
            (bytes.size >= 2 &&
                (bytes[0].toInt() and 0xFF) == 0xFF &&
                (bytes[1].toInt() and 0xE0) == 0xE0)
        "audio/mp4" -> bytes.asciiAt(4, "ftyp")
        else -> false
    }

    private fun ByteArray.startsWith(vararg signature: Int): Boolean =
        size >= signature.size &&
            signature.indices.all { (this[it].toInt() and 0xFF) == signature[it] }

    private fun ByteArray.asciiAt(offset: Int, expected: String): Boolean =
        size >= offset + expected.length && expected.indices.all {
            this[offset + it].toInt().toChar() == expected[it]
        }
}
