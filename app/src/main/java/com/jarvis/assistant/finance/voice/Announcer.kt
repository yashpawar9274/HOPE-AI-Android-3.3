package com.jarvis.assistant.finance.voice

import android.content.Context
import android.media.AudioAttributes
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * Android TextToSpeech wrapper. Hindi voice pehle try karta hai, phir English-India.
 * Natural awaaz ke liye: Settings > Text-to-speech > Google engine > Hindi neural voice download karo.
 * Agar HOPE mein pehle se TTS engine hai (ElevenLabs/Google Cloud), to speak() ko usi se replace kar do.
 */
object Announcer {
    private const val TAG = "HopeFinanceVoice"
    private var tts: TextToSpeech? = null
    private var ready = false
    private val pending = ArrayDeque<Pair<String, () -> Unit>>()
    private val callbacks = ConcurrentHashMap<String, () -> Unit>()

    @Synchronized
    fun speak(context: Context, text: String, onDone: () -> Unit = {}) {
        if (ready && tts != null) { say(text, onDone); return }
        pending.addLast(text to onDone)
        if (tts == null) {
            tts = TextToSpeech(context.applicationContext) { status -> onInit(status) }
        }
    }

    @Synchronized
    private fun onInit(status: Int) {
        val engine = tts
        if (status != TextToSpeech.SUCCESS || engine == null) {
            pending.forEach { it.second() }
            pending.clear()
            tts = null
            return
        }
        configure(engine)
        ready = true
        while (pending.isNotEmpty()) {
            val (t, cb) = pending.removeFirst()
            say(t, cb)
        }
    }

    private fun configure(engine: TextToSpeech) {
        val hi = Locale("hi", "IN")
        val locale = when {
            engine.isLanguageAvailable(hi) >= TextToSpeech.LANG_AVAILABLE -> hi
            engine.isLanguageAvailable(Locale("en", "IN")) >= TextToSpeech.LANG_AVAILABLE -> Locale("en", "IN")
            else -> Locale.getDefault()
        }
        engine.language = locale
        // Sabse achhi quality ki offline voice chuno (neural voices ki quality zyada hoti hai).
        try {
            engine.voices
                ?.filter { it.locale.language == locale.language && !it.isNetworkConnectionRequired }
                ?.maxByOrNull { it.quality }
                ?.let { engine.voice = it }
        } catch (error: Exception) {
            Log.w(TAG, "Could not select an offline Hindi voice; keeping the Android TTS default.", error)
        }
        engine.setSpeechRate(0.95f)
        engine.setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANT)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
        )
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {}
            override fun onDone(utteranceId: String?) { callbacks.remove(utteranceId)?.invoke() }
            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) { callbacks.remove(utteranceId)?.invoke() }
        })
    }

    private fun say(text: String, onDone: () -> Unit) {
        val id = UUID.randomUUID().toString()
        callbacks[id] = onDone
        val r = tts?.speak(text, TextToSpeech.QUEUE_ADD, null, id)
        if (r != TextToSpeech.SUCCESS) callbacks.remove(id)?.invoke()
    }

    @Synchronized
    fun shutdown() {
        tts?.stop(); tts?.shutdown(); tts = null; ready = false
    }
}
