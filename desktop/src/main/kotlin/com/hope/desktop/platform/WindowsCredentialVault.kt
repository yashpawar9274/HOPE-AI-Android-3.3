package com.hope.desktop.platform

import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.WString
import com.sun.jna.ptr.PointerByReference
import com.sun.jna.win32.StdCallLibrary
import com.sun.jna.win32.W32APIOptions
import java.nio.charset.StandardCharsets
import java.util.Base64
import java.util.prefs.Preferences

class WindowsCredentialVault(
    private val preferences: Preferences = Preferences.userRoot().node("com/hope/desktop/credentials")
) {
    fun store(key: String, value: String) {
        require(key.matches(Regex("^[a-zA-Z0-9._-]{1,80}$"))) { "Credential key is invalid." }
        require(value.isNotBlank()) { "Credential value cannot be empty." }
        ensureWindows()
        val protected = protect(value.toByteArray(StandardCharsets.UTF_8))
        preferences.put(key, Base64.getEncoder().encodeToString(protected))
        preferences.flush()
    }

    fun load(key: String): String? {
        require(key.matches(Regex("^[a-zA-Z0-9._-]{1,80}$"))) { "Credential key is invalid." }
        ensureWindows()
        val protected = preferences.get(key, null) ?: return null
        val encrypted = try {
            Base64.getDecoder().decode(protected)
        } catch (error: IllegalArgumentException) {
            throw IllegalStateException("The saved Windows credential is malformed.", error)
        }
        return String(unprotect(encrypted), StandardCharsets.UTF_8)
    }

    fun remove(key: String) {
        require(key.matches(Regex("^[a-zA-Z0-9._-]{1,80}$"))) { "Credential key is invalid." }
        preferences.remove(key)
        preferences.flush()
    }

    private fun protect(value: ByteArray): ByteArray = transform(value, protect = true)

    private fun unprotect(value: ByteArray): ByteArray = transform(value, protect = false)

    private fun transform(value: ByteArray, protect: Boolean): ByteArray {
        require(value.isNotEmpty() && value.size <= MAX_CREDENTIAL_BYTES) {
            "Credential data size is invalid."
        }
        val inputMemory = Memory(value.size.toLong())
        val output = DataBlob()
        var outputPointer: Pointer? = null
        try {
            inputMemory.write(0, value, 0, value.size)
            val input = DataBlob().apply {
                cbData = value.size
                pbData = inputMemory
                write()
            }
            val succeeded = if (protect) {
                crypt32().CryptProtectData(
                    input,
                    WString("HOPE AI device credential"),
                    null,
                    null,
                    null,
                    CRYPTPROTECT_UI_FORBIDDEN,
                    output
                )
            } else {
                crypt32().CryptUnprotectData(
                    input,
                    null,
                    null,
                    null,
                    null,
                    CRYPTPROTECT_UI_FORBIDDEN,
                    output
                )
            }
            if (!succeeded) {
                throw IllegalStateException(
                    "Windows could not ${if (protect) "protect" else "unprotect"} the device credential (error ${Native.getLastError()})."
                )
            }
            output.read()
            outputPointer = output.pbData
                ?: throw IllegalStateException("Windows returned an empty credential buffer.")
            if (output.cbData !in 1..MAX_CREDENTIAL_BYTES) {
                throw IllegalStateException("Windows returned a credential with an invalid size.")
            }
            return outputPointer.getByteArray(0, output.cbData)
        } finally {
            outputPointer?.let(kernel32()::LocalFree)
            inputMemory.close()
        }
    }

    private fun ensureWindows() {
        check(System.getProperty("os.name").startsWith("Windows", ignoreCase = true)) {
            "Device credentials are supported only on Windows."
        }
    }

    private class DataBlob : Structure() {
        @JvmField
        var cbData: Int = 0

        @JvmField
        var pbData: Pointer? = null

        override fun getFieldOrder(): List<String> = listOf("cbData", "pbData")
    }

    private interface Crypt32 : StdCallLibrary {
        fun CryptProtectData(
            dataIn: DataBlob,
            description: WString?,
            optionalEntropy: DataBlob?,
            reserved: Pointer?,
            prompt: Pointer?,
            flags: Int,
            dataOut: DataBlob
        ): Boolean

        fun CryptUnprotectData(
            dataIn: DataBlob,
            description: PointerByReference?,
            optionalEntropy: DataBlob?,
            reserved: Pointer?,
            prompt: Pointer?,
            flags: Int,
            dataOut: DataBlob
        ): Boolean
    }

    private interface Kernel32 : StdCallLibrary {
        fun LocalFree(memory: Pointer?): Pointer?
    }

    private companion object {
        const val MAX_CREDENTIAL_BYTES = 16_384
        const val CRYPTPROTECT_UI_FORBIDDEN = 0x1

        private val crypt32Instance: Crypt32 by lazy {
            Native.load("Crypt32", Crypt32::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }
        private val kernel32Instance: Kernel32 by lazy {
            Native.load("Kernel32", Kernel32::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }

        fun crypt32(): Crypt32 = crypt32Instance

        fun kernel32(): Kernel32 = kernel32Instance
    }
}
