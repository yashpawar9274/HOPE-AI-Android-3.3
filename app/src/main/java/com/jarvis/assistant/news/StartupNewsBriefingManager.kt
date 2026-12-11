package com.jarvis.assistant.news

import android.content.Context
import android.speech.tts.TextToSpeech
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.ai.AssistantPersona
import com.jarvis.assistant.ai.PersonaEngine
import com.jarvis.assistant.automation.agent.AgentTaskEngine
import com.jarvis.assistant.background.JarvisConversationService
import com.jarvis.assistant.telephony.HopeCallController
import com.jarvis.assistant.util.HopeSpeech
import com.jarvis.assistant.voice.AIVoiceOutputManager
import com.jarvis.assistant.voice.GeminiSpokenContentGenerator
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.WeakHashMap
import java.util.UUID
import kotlin.coroutines.resume

object StartupNewsBriefingManager {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val storeByContext = WeakHashMap<Context, NewsBriefingStore>()
    @Volatile private var startupSkipped = false
    @Volatile private var startupJob: Job? = null

    fun startIfNeeded(context: Context) {
        val appContext = context.applicationContext
        val prefs = (appContext as? JarvisApp)?.preferences ?: return
        val greetingEnabled = prefs.isStartupGreetingEnabled
        val newsEnabled = prefs.isStartupNewsEnabled
        if (!greetingEnabled && !newsEnabled) return
        if (JarvisConversationService.isSessionOn.value ||
            JarvisConversationService.isStandby.value ||
            AgentTaskEngine.current() != null ||
            HopeCallController.currentCall(appContext) != null
        ) return

        val now = System.currentTimeMillis()
        val dateKey = NewsBriefingPolicy.indiaDateKey(now)
        val store = store(appContext)
        if (store.hasStartupDelivered(dateKey) || !store.tryMarkStartupStarted(dateKey)) return

        startupSkipped = false
        startupJob = scope.launch {
            try {
                if (greetingEnabled) {
                    val greeted = speak(
                        appContext,
                        greeting(appContext),
                        prefs.newsBriefingLanguage,
                        "startup_greeting_$dateKey"
                    )
                    if (!greeted || startupSkipped) return@launch
                }
                if (startupSkipped) return@launch
                if (newsEnabled) {
                    deliverNews(
                        appContext,
                        now,
                        dateKey,
                        prefs.newsBriefingLanguage,
                        "daily_news_$dateKey"
                    )
                }
                if (!startupSkipped) store.markStartupDelivered(dateKey)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                android.util.Log.e(TAG, "Startup greeting or briefing failed.", error)
            }
        }
    }

    fun manualLatestNews(context: Context) {
        val appContext = context.applicationContext
        val prefs = (appContext as? JarvisApp)?.preferences ?: return
        val now = System.currentTimeMillis()
        scope.launch {
            try {
                deliverNews(
                    appContext,
                    now,
                    NewsBriefingPolicy.indiaDateKey(now),
                    prefs.newsBriefingLanguage,
                    "manual_news_${UUID.randomUUID()}"
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                android.util.Log.e(TAG, "Manual news briefing failed.", error)
            }
        }
    }

    fun skipStartupNews(context: Context) {
        startupSkipped = true
        startupJob?.cancel()
        AIVoiceOutputManager.stopSpeaking()
        val appContext = context.applicationContext
        val prefs = (appContext as? JarvisApp)?.preferences
        val store = prefs?.let { store(appContext) }
        store?.markStartupDelivered(NewsBriefingPolicy.indiaDateKey(System.currentTimeMillis()))
    }

    private suspend fun deliverNews(
        context: Context,
        now: Long,
        dateKey: String,
        language: String,
        requestId: String
    ) {
        val store = store(context)
        val briefing = if (store.isCurrentForToday(now)) {
            store.load()
        } else {
            val result = NewsBriefingRepository().fetchTopThree(now)
            if (result.isFailure) {
                speakFailure(context, language, "I couldn't retrieve current news headlines.", requestId)
                return
            }
            val items = result.getOrNull()
                ?: error("News retrieval completed without headlines or a failure reason.")
            NewsBriefing(dateKey, now, NewsBriefingPolicy.deduplicate(items)).also(store::save)
        } ?: run {
            speakFailure(context, language, "I couldn't retrieve current news headlines.", requestId)
            return
        }
        val summary = try {
            GeminiSpokenContentGenerator.summarizeNews(context, briefing, language)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            android.util.Log.e(TAG, "Gemini news summary generation failed.", error)
            speakFailure(
                context,
                language,
                "I retrieved three current headlines, but couldn't prepare their Gemini summary.",
                requestId
            )
            return
        }
        speak(
            context,
            spokenText(briefing, language, summary),
            language,
            requestId
        )
    }

    private fun store(context: Context): NewsBriefingStore =
        synchronized(storeByContext) {
            storeByContext.get(context) ?: NewsBriefingStore(context).also { storeByContext[context] = it }
        }

    private fun greeting(context: Context): String {
        val prefs = (context.applicationContext as? JarvisApp)?.preferences
        val period = NewsBriefingPolicy.greetingAt(System.currentTimeMillis())
        return personaGreeting(persona = PersonaEngine.resolve(prefs?.personality), period = period)
    }

    fun personaGreeting(persona: AssistantPersona, period: String): String =
        when (persona) {
            AssistantPersona.HOPE -> "$period Welcome back to HOPE."
            AssistantPersona.ULTRON -> "$period ULTRON is here."
            AssistantPersona.EDITH -> "$period EDITH is here."
            AssistantPersona.FRIDAY -> "$period FRIDAY is here."
        }

    private suspend fun speak(
        context: Context,
        text: String,
        language: String,
        utteranceId: String
    ): Boolean = suspendCancellableCoroutine { continuation ->
        val accepted = HopeSpeech.speak(
            context,
            text,
            language,
            utteranceId,
            requireAudioFocus = true,
            queueMode = TextToSpeech.QUEUE_ADD
        ) { completed ->
            if (continuation.isActive) continuation.resume(completed)
        }
        if (!accepted && continuation.isActive) continuation.resume(false)
        continuation.invokeOnCancellation { HopeSpeech.stop(utteranceId) }
    }

    private suspend fun speakFailure(context: Context, language: String, detail: String, requestId: String) {
        val text = when (language) {
            "Hindi" -> "माफ़ कीजिए, $detail"
            "Hinglish" -> "Sorry, $detail"
            else -> "Sorry, $detail"
        }
        speak(context, text, language, "$requestId-failure-${UUID.randomUUID()}")
    }

    fun spokenText(briefing: NewsBriefing, language: String, generatedSummary: String = ""): String {
        val period = NewsBriefingPolicy.periodAt(System.currentTimeMillis()).label
        val intro = when (language) {
            "Hindi" -> "आज की तीन ताज़ा खबरें।"
            "Hinglish" -> "Aaj ki teen latest news headlines."
            else -> "Here are three current headlines for today."
        }
        val labels = when (language) {
            "Hindi" -> listOf("पहली खबर", "दूसरी खबर", "तीसरी खबर")
            "Hinglish" -> listOf("Pehli headline", "Doosri headline", "Teesri headline")
            else -> listOf("First headline", "Second headline", "Third headline")
        }
        val headlines = briefing.items.mapIndexed { index, item ->
            "${labels[index]}: ${item.headline}. Source: ${item.publisher}."
        }.joinToString(" ")
        val summaryLabel = when (language) {
            "Hindi" -> "संक्षेप में:"
            "Hinglish" -> "Short summary:"
            else -> "In brief:"
        }
        val summary = if (generatedSummary.isBlank()) "" else " $summaryLabel $generatedSummary"
        val ending = when (language) {
            "Hindi" -> "यह $period का समाचार संक्षेप था।"
            "Hinglish" -> "That's your $period briefing."
            else -> "That's your $period briefing."
        }
        return "$intro $headlines$summary $ending"
    }

    private const val TAG = "StartupNewsBriefing"
}
