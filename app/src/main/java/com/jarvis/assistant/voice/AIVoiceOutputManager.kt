package com.jarvis.assistant.voice

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.ai.PersonaEngine
import com.jarvis.assistant.data.model.GeminiConstants
import com.jarvis.assistant.data.preferences.AppPreferences
import com.jarvis.assistant.util.HopeSpeech
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.PriorityQueue
import java.util.concurrent.atomic.AtomicLong
import kotlin.coroutines.resume

enum class SpeechPriority(val rank: Int) {
    STARTUP(0),
    NOTIFICATION(1),
    IMPORTANT_ALERT(2),
    USER_DIRECTED(3)
}

enum class SpeechSource {
    CONVERSATION,
    SMART_CLIPBOARD,
    CALL_PROMPT,
    NOTIFICATION,
    STARTUP_GREETING,
    NEWS_BRIEFING,
    SYSTEM_ALERT,
    OTHER
}

data class VoiceStatus(
    val engine: String,
    val activePersona: String,
    val isSpeaking: Boolean,
    val isListening: Boolean,
    val generatedByGemini: Boolean,
    val message: String
)

object AIVoiceOutputManager {
    private data class Request(
        val text: String,
        val personaId: String,
        val voiceName: String,
        val priority: SpeechPriority,
        val source: SpeechSource,
        val language: String,
        val sequence: Long,
        val requestId: String,
        val completion: CompletableDeferred<Boolean>,
        val onComplete: ((Boolean) -> Unit)?
    ) {
        val key = "${personaId.lowercase()}|${voiceName.lowercase()}|${text.trim().lowercase()}"
    }

    private data class Active(val request: Request, val job: Job)

    private val lock = Any()
    private val sequence = AtomicLong()
    private val mainHandler = Handler(Looper.getMainLooper())
    private val queue = PriorityQueue<Request>(
        compareByDescending<Request> { it.priority.rank }.thenBy { it.sequence }
    )
    private val queuedKeys = mutableSetOf<String>()
    private val recentlySpoken = linkedMapOf<String, Long>()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var appContext: Context? = null
    private var preferences: AppPreferences? = null
    private var provider: GeminiVoiceProvider? = null
    private var playback: AudioPlaybackManager? = null
    private var active: Active? = null
    private var activePersonaId = "HOPE"
    @Volatile private var message = "Gemini AI voice is ready when a Gemini API key is configured."
    @Volatile private var lastOutputWasGemini = false

    fun initialize(context: Context) {
        synchronized(lock) {
            if (appContext != null) return
            val applicationContext = context.applicationContext
            val app = applicationContext as? JarvisApp
                ?: error("AIVoiceOutputManager requires the HOPE application context.")
            appContext = applicationContext
            preferences = app.preferences
            provider = GeminiVoiceProvider(app.preferences)
            playback = AudioPlaybackManager(applicationContext)
            activePersonaId = app.preferences.personality
        }
    }

    suspend fun speak(
        text: String,
        personaId: String,
        priority: SpeechPriority,
        source: SpeechSource
    ) {
        if (appContext == null) initialize(JarvisApp.instance)
        val completion = CompletableDeferred<Boolean>()
        check(enqueueInternal(text, personaId, priority, source, "Auto", "", false, null, completion)) {
            "The speech request was empty, duplicated, or could not be queued."
        }
        check(completion.await()) { message }
    }

    fun enqueue(
        context: Context,
        text: String,
        personaId: String,
        priority: SpeechPriority,
        source: SpeechSource,
        onComplete: (Boolean) -> Unit,
        requestId: String = "",
        flushQueue: Boolean = false,
        language: String = "Auto"
    ): Boolean {
        initialize(context)
        val completion = CompletableDeferred<Boolean>()
        return enqueueInternal(
            text, personaId, priority, source, language, requestId, flushQueue, onComplete, completion
        )
    }

    fun stopSpeaking(requestId: String? = null) {
        val stopped = synchronized(lock) {
            val current = active?.takeIf { requestId == null || it.request.requestId == requestId }
            val queued = queue.filter { requestId == null || it.requestId == requestId }
            if (requestId == null) {
                queue.clear()
                queuedKeys.clear()
            } else {
                queue.removeAll(queued.toSet())
                queued.forEach { queuedKeys.remove(it.key) }
            }
            current?.job?.cancel()
            if (current != null) active = null
            current to queued
        }
        if (stopped.first != null || requestId == null) playback?.stop()
        stopped.second.forEach { complete(it, false) }
        stopped.first?.let { complete(it.request, false) }
        updateMessage("Speech stopped.")
    }

    fun interruptSpeaking() = stopSpeaking()

    fun setActivePersona(personaId: String) {
        synchronized(lock) { activePersonaId = PersonaEngine.resolve(personaId).displayName }
    }

    fun getVoiceStatus(): VoiceStatus {
        val prefs = preferences
        val persona = prefs?.personality ?: activePersonaId
        val liveConversationState = runCatching {
            com.jarvis.assistant.background.JarvisConversationService.conversationState.value
        }.getOrNull()
        val speaking = synchronized(lock) { active != null } ||
            liveConversationState == com.jarvis.assistant.data.model.ConversationState.SPEAKING
        val listening = runCatching {
            com.jarvis.assistant.background.JarvisConversationService.isSessionOn.value &&
                com.jarvis.assistant.background.JarvisConversationService.conversationState.value ==
                com.jarvis.assistant.data.model.ConversationState.LISTENING
        }.getOrDefault(false)
        val engine = if (prefs?.isSystemTtsFallbackEnabled == true) {
            "Gemini AI; explicit Android TTS fallback enabled"
        } else {
            "Gemini AI"
        }
        val currentMessage = if (message == INITIAL_STATUS &&
            prefs?.apiKey.isNullOrBlank() && prefs?.isSystemTtsFallbackEnabled != true
        ) {
            "Configure a Gemini API key to generate speech. Android TTS fallback is disabled."
        } else message
        return VoiceStatus(engine, persona, speaking, listening, lastOutputWasGemini, currentMessage)
    }

    fun isSpeaking(): Boolean = synchronized(lock) { active != null }

    fun canGenerateAudio(context: Context): Boolean {
        initialize(context)
        return preferences?.apiKey?.isNotBlank() == true ||
            preferences?.isSystemTtsFallbackEnabled == true
    }

    private fun enqueueInternal(
        text: String,
        personaId: String,
        priority: SpeechPriority,
        source: SpeechSource,
        language: String,
        requestId: String,
        flushQueue: Boolean,
        onComplete: ((Boolean) -> Unit)?,
        completion: CompletableDeferred<Boolean>
    ): Boolean {
        val cleanText = text.trim().take(MAX_TEXT)
        if (cleanText.isBlank()) return false
        val persona = PersonaEngine.resolve(personaId)
        val activePersona = preferences?.personality?.let(PersonaEngine::resolve)
        val voiceName = if (activePersona == persona) {
            preferences?.voice ?: persona.defaultVoice
        } else {
            persona.defaultVoice
        }
        val request = Request(
            cleanText,
            persona.displayName,
            voiceName,
            priority,
            source,
            language,
            sequence.incrementAndGet(),
            requestId,
            completion,
            onComplete
        )
        synchronized(lock) {
            val now = System.currentTimeMillis()
            recentlySpoken.entries.removeAll { now - it.value > DEDUP_WINDOW_MS }
            if (request.key in queuedKeys || recentlySpoken.containsKey(request.key)) return false
            if (flushQueue) {
                val oldActive = active
                active = null
                oldActive?.job?.cancel()
                queue.forEach { queued ->
                    queuedKeys.remove(queued.key)
                    complete(queued, false)
                }
                queue.clear()
                oldActive?.let { complete(it.request, false) }
                playback?.stop()
            }
            queuedKeys.add(request.key)
            queue.add(request)
            val current = active
            if (current != null && request.priority.rank > current.request.priority.rank) {
                current.job.cancel()
                playback?.stop()
            }
            startNextLocked()
        }
        return true
    }

    private fun startNextLocked() {
        if (active != null) return
        val request = queue.poll() ?: return
        val job = scope.launch {
            var successful = false
            try {
                val prefs = checkNotNull(preferences) { "Voice preferences are not initialized." }
                val voiceProvider = checkNotNull(provider) { "Gemini voice provider is not initialized." }
                val player = checkNotNull(playback) { "Audio playback is not initialized." }
                lastOutputWasGemini = false
                if (request.priority == SpeechPriority.USER_DIRECTED) {
                    com.jarvis.assistant.background.JarvisConversationService.interruptLivePlaybackOnly()
                }
                updateMessage("Generating Gemini audio with ${voiceProviderModel()}.")
                try {
                    val pcm = voiceProvider.generate(
                        request.text,
                        request.personaId,
                        request.voiceName,
                        request.language
                    )
                    player.play(pcm)
                    lastOutputWasGemini = true
                    updateMessage("Audio generated by ${GeminiConstants.TTS_MODEL}.")
                    successful = true
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (error: Exception) {
                    if (!prefs.isSystemTtsFallbackEnabled) throw error
                    lastOutputWasGemini = false
                    updateMessage("Gemini generation or playback failed; using the explicitly enabled Android TTS fallback.")
                    playSystemFallback(request.text)
                    successful = true
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                val detail = "Gemini voice output failed: ${error.message ?: "audio generation or playback error"}"
                updateMessage(detail)
                Log.e(TAG, "Speech request failed (${request.source}).", error)
                val activity = (appContext as? JarvisApp)?.currentResumedActivity
                if (activity != null) {
                    mainHandler.post {
                        if (!activity.isFinishing) {
                            Toast.makeText(activity, "Gemini voice could not be played. Check Voice Engine Settings.", Toast.LENGTH_LONG).show()
                        }
                    }
                }
            } finally {
                complete(request, successful)
                synchronized(lock) {
                    queuedKeys.remove(request.key)
                    if (successful) recentlySpoken[request.key] = System.currentTimeMillis()
                    if (active?.request === request) active = null
                    startNextLocked()
                }
            }
        }
        active = Active(request, job)
    }

    private suspend fun playSystemFallback(text: String) {
        val context = checkNotNull(appContext)
        suspendCancellableCoroutine { continuation ->
            val accepted = HopeSpeech.speakSystemFallback(context, text, "Auto", "voice-output-fallback") {
                if (continuation.isActive) continuation.resume(it)
            }
            if (!accepted && continuation.isActive) continuation.resume(false)
            continuation.invokeOnCancellation {
                HopeSpeech.stopSystemFallback("voice-output-fallback")
            }
        }.also { success ->
            check(success) { "The explicitly enabled Android TTS fallback failed." }
        }
    }

    private fun complete(request: Request, result: Boolean) {
        if (!request.completion.complete(result)) return
        request.onComplete?.let { callback ->
            mainHandler.post {
                try {
                    callback(result)
                } catch (error: Exception) {
                    Log.e(TAG, "Speech completion callback failed.", error)
                }
            }
        }
    }

    private fun updateMessage(value: String) {
        message = value.take(180)
    }

    private fun voiceProviderModel(): String = GeminiConstants.TTS_MODEL

    private fun sourcePriority(source: SpeechSource): SpeechPriority = when (source) {
        SpeechSource.NOTIFICATION -> SpeechPriority.NOTIFICATION
        SpeechSource.SYSTEM_ALERT -> SpeechPriority.IMPORTANT_ALERT
        SpeechSource.STARTUP_GREETING, SpeechSource.NEWS_BRIEFING -> SpeechPriority.STARTUP
        else -> SpeechPriority.USER_DIRECTED
    }

    fun legacyPriority(utteranceId: String, queueFlush: Boolean): Pair<SpeechPriority, SpeechSource> {
        if (queueFlush) return SpeechPriority.USER_DIRECTED to SpeechSource.CONVERSATION
        val value = utteranceId.lowercase()
        val source = when {
            value.contains("notification") -> SpeechSource.NOTIFICATION
            value.contains("startup_greeting") -> SpeechSource.STARTUP_GREETING
            value.contains("daily_news") -> SpeechSource.NEWS_BRIEFING
            value.contains("call") || value.contains("incoming") -> SpeechSource.CALL_PROMPT
            value.contains("clipboard") -> SpeechSource.SMART_CLIPBOARD
            value.contains("task_done") -> SpeechSource.SYSTEM_ALERT
            else -> SpeechSource.OTHER
        }
        return sourcePriority(source) to source
    }

    private const val TAG = "AIVoiceOutput"
    private const val MAX_TEXT = 4000
    private const val DEDUP_WINDOW_MS = 2500L
    private const val INITIAL_STATUS =
        "Gemini AI voice is ready when a Gemini API key is configured."
}
