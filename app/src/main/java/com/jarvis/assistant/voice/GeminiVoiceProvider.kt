package com.jarvis.assistant.voice

import com.jarvis.assistant.data.preferences.AppPreferences
import com.jarvis.assistant.data.model.GeminiConstants
import com.jarvis.assistant.ai.PersonaEngine
import kotlinx.coroutines.suspendCancellableCoroutine
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class GeminiVoiceProvider(
    private val preferences: AppPreferences,
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .callTimeout(60, TimeUnit.SECONDS)
        .build()
) {
    suspend fun generate(
        text: String,
        personaId: String,
        voiceName: String,
        language: String = "Auto"
    ): ByteArray {
        val apiKey = preferences.apiKey
        check(apiKey.isNotBlank()) { "Configure a Gemini API key to generate Gemini voice audio." }
        val persona = personaId.trim().uppercase()
        val voice = configuredVoice(persona, voiceName)
        val style = "${styleFor(persona)} ${languageStyle(language)}"
        val body = JSONObject()
            .put("model", MODEL)
            .put(
                "input",
                JSONArray().put(
                    JSONObject()
                        .put("type", "user_input")
                        .put(
                            "content",
                            JSONArray().put(
                                JSONObject()
                                    .put("type", "text")
                                    .put("text", text)
                                    .put(
                                        "annotations",
                                        JSONArray().put(
                                            JSONObject()
                                                .put("type", "speech_metadata")
                                                .put("style", style)
                                        )
                                    )
                            )
                        )
                )
            )
            .put(
                "response_format",
                JSONObject()
                    .put("type", "audio")
                    .put("mime_type", "audio/l16")
                    .put("sample_rate", SAMPLE_RATE)
            )
            .put(
                "generation_config",
                JSONObject().put(
                    "speech_config",
                    JSONArray().put(JSONObject().put("voice", voice))
                )
            )

        val request = Request.Builder()
            .url("$BASE_URL/interactions")
            .header("x-goog-api-key", apiKey)
            .post(body.toString().toRequestBody(JSON_MEDIA_TYPE))
            .build()
        val call = client.newCall(request)
        return suspendCancellableCoroutine { continuation ->
            continuation.invokeOnCancellation { call.cancel() }
            call.enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    if (continuation.isActive) continuation.resumeWithException(e)
                }

                override fun onResponse(call: Call, response: Response) {
                    try {
                        val pcm = response.use {
                            val responseText = it.body?.string().orEmpty()
                            if (!it.isSuccessful) {
                                val detail = runCatching {
                                    JSONObject(responseText).optJSONObject("error")
                                        ?.optString("message").orEmpty()
                                }.getOrDefault("")
                                error(
                                    "Gemini voice generation failed (HTTP ${it.code})" +
                                        if (detail.isNotBlank()) ": ${detail.take(180)}" else "."
                                )
                            }
                            extractAudio(JSONObject(responseText))
                        }
                        if (continuation.isActive) continuation.resume(pcm)
                    } catch (error: Exception) {
                        if (continuation.isActive) continuation.resumeWithException(error)
                    }
                }
            })
        }
    }

    private fun configuredVoice(persona: String, voiceName: String): String {
        val selected = voiceName
        if (selected in SUPPORTED_VOICES) return selected
        return PersonaEngine.resolve(persona).defaultVoice
    }

    private fun styleFor(persona: String): String = when (persona) {
        "FRIDAY" -> "Friendly, intelligent, natural, and warmly conversational."
        "EDITH" -> "Precise, strategic, composed, and concise."
        "ULTRON" -> "Confident, commanding, analytical, and controlled."
        else -> "Calm, professional, composed, and clear."
    }

    private fun languageStyle(language: String): String = when (language) {
        "Hindi" -> "Speak in natural Hindi using the original Hindi text."
        "Hinglish" -> "Speak in natural Indian Hinglish, preserving the original wording."
        "English" -> "Speak in natural English."
        else -> "Preserve the language and script of the supplied text, including Hindi, English, or Hinglish."
    }

    private fun extractAudio(root: JSONObject): ByteArray {
        val direct = root.optJSONObject("output_audio")?.optString("data").orEmpty()
        val encoded = direct.ifBlank {
            val steps = root.optJSONArray("steps") ?: JSONArray()
            (steps.length() - 1 downTo 0).asSequence()
                .mapNotNull { steps.optJSONObject(it)?.optJSONArray("content") }
                .flatMap { content ->
                    (0 until content.length()).asSequence().mapNotNull { content.optJSONObject(it) }
                }
                .firstOrNull { it.optString("type") == "audio" }
                ?.optString("data")
                .orEmpty()
        }
        check(encoded.isNotBlank()) { "Gemini returned no generated audio." }
        val pcm = android.util.Base64.decode(encoded, android.util.Base64.DEFAULT)
        check(pcm.isNotEmpty() && pcm.size >= 2 && pcm.size % 2 == 0) {
            "Gemini returned invalid 16-bit PCM audio."
        }
        return pcm
    }

    private companion object {
        const val MODEL = GeminiConstants.TTS_MODEL
        const val BASE_URL = GeminiConstants.API_BASE_URL
        const val SAMPLE_RATE = 24000
        val JSON_MEDIA_TYPE = "application/json".toMediaType()
        val SUPPORTED_VOICES = GeminiConstants.SUPPORTED_VOICES.toSet()
    }
}
