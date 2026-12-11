package com.jarvis.assistant.ui.settings

import android.app.TimePickerDialog
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.autoreply.NotificationIntelligenceStore
import com.jarvis.assistant.ai.PersonaEngine
import com.jarvis.assistant.util.HopeSpeech
import com.jarvis.assistant.util.ThemeManager
import com.jarvis.assistant.voice.AIVoiceOutputManager
import java.util.UUID

class VoiceOutputSettingsActivity : AppCompatActivity() {
    private val preferences by lazy { JarvisApp.instance.preferences }
    private lateinit var statusText: TextView
    private lateinit var personaText: TextView
    private lateinit var quietHoursText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        AIVoiceOutputManager.initialize(this)
        setContentView(buildContent())
        ThemeManager.applyDynamicBackground(findViewById(android.R.id.content))
        refreshStatus()
    }

    override fun onResume() {
        super.onResume()
        if (::personaText.isInitialized) {
            updatePersona()
            refreshStatus()
        }
    }

    private fun buildContent(): View {
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(18), dp(20), dp(24))
        }
        val scroll = ScrollView(this).apply { isFillViewport = true }
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 0, 0, dp(24))
        }
        scroll.addView(column)
        content.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        ))
        content.addView(Button(this).apply {
            text = "Back"
            setOnClickListener { finish() }
        }, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ))

        column.addView(title("Voice Engine Settings"))
        column.addView(body("Standalone speech uses Gemini-generated audio. Gemini Live conversation audio remains on its existing streaming playback path."))
        column.addView(sectionTitle("Voice engine"))
        column.addView(switch("Allow Android TextToSpeech fallback", preferences.isSystemTtsFallbackEnabled) {
            preferences.isSystemTtsFallbackEnabled = it
            if (it) HopeSpeech.initialize(this)
            refreshStatus()
        })
        column.addView(body("Off by default. When enabled, local Android speech is used only after Gemini audio fails and is identified as fallback."))

        column.addView(sectionTitle("Active persona voice"))
        personaText = body("")
        column.addView(personaText)
        column.addView(Button(this).apply {
            text = "Choose persona and voice"
            setOnClickListener { startActivity(android.content.Intent(this@VoiceOutputSettingsActivity, PersonaActivity::class.java)) }
        })
        updatePersona()

        column.addView(sectionTitle("Speech priority"))
        column.addView(body("Automatic by source: user-directed response, important authorized alert, notification announcement, startup greeting/news. Higher-priority speech cancels lower-priority playback."))
        column.addView(sectionTitle("Speech settings"))
        column.addView(switch(
            "Notification announcements",
            NotificationIntelligenceStore.areAnnouncementsEnabled(this)
        ) { enabled ->
            NotificationIntelligenceStore.setAnnouncementsEnabled(this, enabled)
        })
        column.addView(switch("Privacy mode — omit notification message contents", preferences.isNotificationPrivacyModeEnabled) {
            preferences.isNotificationPrivacyModeEnabled = it
        })
        column.addView(switch("Startup greeting", preferences.isStartupGreetingEnabled) {
            preferences.isStartupGreetingEnabled = it
        })
        column.addView(switch("Startup news briefing", preferences.isStartupNewsEnabled) {
            preferences.isStartupNewsEnabled = it
        })

        column.addView(sectionTitle("Quiet hours"))
        quietHoursText = body("")
        column.addView(quietHoursText)
        column.addView(Button(this).apply {
            text = "Set quiet hours"
            setOnClickListener { chooseQuietHour(isStart = true) }
        })
        column.addView(Button(this).apply {
            text = "Clear quiet hours"
            setOnClickListener {
                NotificationIntelligenceStore.setQuietHours(this@VoiceOutputSettingsActivity, null, null)
                updateQuietHours()
            }
        })
        updateQuietHours()

        column.addView(sectionTitle("Test voice"))
        column.addView(Button(this).apply {
            text = "Play test voice"
            setOnClickListener {
                val persona = PersonaEngine.resolve(preferences.personality)
                val phrase = "${persona.displayName} voice test."
                val accepted = HopeSpeech.speak(
                    this@VoiceOutputSettingsActivity,
                    phrase,
                    preferences.language,
                    "voice-engine-test-${UUID.randomUUID()}",
                    queueMode = android.speech.tts.TextToSpeech.QUEUE_FLUSH
                ) { success ->
                    Toast.makeText(
                        this@VoiceOutputSettingsActivity,
                        if (success) "Test audio played." else "Voice test failed. See engine status.",
                        Toast.LENGTH_SHORT
                    ).show()
                    refreshStatus()
                }
                if (!accepted) {
                    Toast.makeText(this@VoiceOutputSettingsActivity, "Voice test could not be queued.", Toast.LENGTH_SHORT).show()
                }
            }
        })
        statusText = body("")
        column.addView(statusText)
        return content
    }

    private fun updatePersona() {
        if (!::personaText.isInitialized) return
        val status = AIVoiceOutputManager.getVoiceStatus()
        personaText.text = "${status.activePersona} • ${preferences.voice}"
    }

    private fun refreshStatus() {
        if (!::statusText.isInitialized) return
        val status = AIVoiceOutputManager.getVoiceStatus()
        val output = if (status.generatedByGemini) {
            "Last completed audio: generated by Gemini."
        } else {
            "Last completed audio: no Gemini playback verified in this session."
        }
        val state = when {
            status.isSpeaking -> "Speaking"
            status.isListening -> "Listening"
            else -> "Idle"
        }
        statusText.text = "Engine: ${status.engine}\nState: $state\n$output\n${status.message}"
    }

    private fun updateQuietHours() {
        if (!::quietHoursText.isInitialized) return
        val (start, end) = NotificationIntelligenceStore.quietHours(this)
        quietHoursText.text = if (start == null || end == null) {
            "Disabled"
        } else {
            "Active: ${formatTime(start)}–${formatTime(end)}"
        }
    }

    private fun chooseQuietHour(isStart: Boolean) {
        val (storedStart, storedEnd) = NotificationIntelligenceStore.quietHours(this)
        val initial = if (isStart) storedStart ?: 22 * 60 else storedEnd ?: 7 * 60
        TimePickerDialog(
            this,
            { _, hour, minute ->
                val selected = hour * 60 + minute
                val start = if (isStart) selected else storedStart ?: 22 * 60
                val end = if (isStart) storedEnd ?: 7 * 60 else selected
                if (start == end) {
                    Toast.makeText(this, "Quiet-hour start and end must differ.", Toast.LENGTH_SHORT).show()
                    return@TimePickerDialog
                }
                NotificationIntelligenceStore.setQuietHours(this, start, end)
                updateQuietHours()
            },
            initial / 60,
            initial % 60,
            android.text.format.DateFormat.is24HourFormat(this)
        ).show()
    }

    private fun switch(label: String, checked: Boolean, onChange: (Boolean) -> Unit): SwitchCompat =
        SwitchCompat(this).apply {
            text = label
            isChecked = checked
            setPadding(0, dp(12), 0, dp(12))
            setOnCheckedChangeListener { _, enabled -> onChange(enabled) }
        }

    private fun title(value: String): TextView = TextView(this).apply {
        text = value
        textSize = 23f
        setPadding(0, 0, 0, dp(8))
    }

    private fun sectionTitle(value: String): TextView = TextView(this).apply {
        text = value
        textSize = 17f
        setPadding(0, dp(18), 0, dp(6))
    }

    private fun body(value: String): TextView = TextView(this).apply {
        text = value
        textSize = 14f
        gravity = Gravity.START
        setPadding(0, dp(6), 0, dp(10))
    }

    private fun formatTime(minute: Int): String =
        "%02d:%02d".format(minute / 60, minute % 60)

    private fun dp(value: Int): Int = (resources.displayMetrics.density * value).toInt()
}
