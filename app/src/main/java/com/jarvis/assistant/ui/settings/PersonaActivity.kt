package com.jarvis.assistant.ui.settings

import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AlertDialog
import androidx.core.view.setPadding
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.ai.PersonaEngine
import com.jarvis.assistant.ai.VoicePersonaRegistry
import com.jarvis.assistant.data.model.GeminiConstants
import com.jarvis.assistant.databinding.ActivityPersonaBinding
import com.jarvis.assistant.util.ThemeManager

class PersonaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPersonaBinding
    private val preferences by lazy { JarvisApp.instance.preferences }

    private var currentSelectedPersona = GeminiConstants.PERSONALITY_ASSISTANT

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityPersonaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ThemeManager.applyDynamicBackground(binding.root)

        setupUI()
        loadInitialState()
        setupListeners()
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener {
            finish()
        }
        binding.btnVoiceOutputSettings.setOnClickListener {
            startActivity(android.content.Intent(this, VoiceOutputSettingsActivity::class.java))
        }
    }

    private fun loadInitialState() {
        val initialPersona = preferences.personality
        selectPersona(initialPersona, updateVoiceDefault = false)

        binding.etUserName.setText(preferences.userName.ifBlank { "YASH" })

        populateVoiceChoices()
        selectVoice(preferences.voice)
        binding.switchAutomaticPersona.isChecked = preferences.isAutomaticPersonaSwitchingEnabled
        updatePersonaPreview()
        binding.scrollPersona.post { binding.scrollPersona.scrollTo(0, 0) }
    }

    private fun setupListeners() {
        binding.etUserName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = updatePersonaPreview()
            override fun afterTextChanged(s: Editable?) = Unit
        })
        binding.cardPersonaJarvis.setOnClickListener {
            selectPersona(GeminiConstants.PERSONALITY_HOPE, updateVoiceDefault = true)
        }

        binding.cardPersonaEdith.setOnClickListener {
            selectPersona(GeminiConstants.PERSONALITY_EDITH, updateVoiceDefault = true)
        }

        binding.cardPersonaFriday.setOnClickListener {
            selectPersona(GeminiConstants.PERSONALITY_FRIDAY, updateVoiceDefault = true)
        }

        binding.cardPersonaUltron.setOnClickListener {
            selectPersona(GeminiConstants.PERSONALITY_ULTRON, updateVoiceDefault = true)
        }

        binding.btnCustomizePersona.setOnClickListener { showCustomizePersonaDialog() }
        binding.switchAutomaticPersona.setOnCheckedChangeListener { _, enabled ->
            preferences.isAutomaticPersonaSwitchingEnabled = enabled
            Toast.makeText(
                this,
                if (enabled) "Automatic expertise adaptation enabled" else "Selected voice persona will be used for every request",
                Toast.LENGTH_SHORT
            ).show()
        }
        binding.rgVoiceGroup.setOnCheckedChangeListener { _, _ -> updatePersonaPreview() }

        binding.btnActivatePersona.setOnClickListener {
            saveAndActivate()
        }
    }

    private fun populateVoiceChoices() {
        binding.rgVoiceGroup.removeAllViews()
        VoicePersonaRegistry.profiles.forEachIndexed { index, profile ->
            if (index > 0) {
                binding.rgVoiceGroup.addView(View(this).apply {
                    setBackgroundResource(com.jarvis.assistant.R.color.border_subtle)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        (resources.displayMetrics.density).toInt().coerceAtLeast(1)
                    )
                })
            }
            binding.rgVoiceGroup.addView(RadioButton(this).apply {
                id = View.generateViewId()
                tag = profile.voiceName
                text = "${profile.voiceName} — ${profile.personaName.substringAfter("—").trim()}\n${profile.primaryExpertise}"
                textSize = 13f
                setPadding(
                    (resources.displayMetrics.density * 4).toInt(),
                    (resources.displayMetrics.density * 8).toInt(),
                    (resources.displayMetrics.density * 4).toInt(),
                    (resources.displayMetrics.density * 8).toInt()
                )
            })
        }
    }

    private fun selectPersona(personaKey: String, updateVoiceDefault: Boolean) {
        currentSelectedPersona = personaKey

        binding.rbSelectJarvis.isChecked =
            (personaKey == GeminiConstants.PERSONALITY_ASSISTANT ||
                personaKey == GeminiConstants.PERSONALITY_HOPE)
        binding.rbSelectEdith.isChecked = personaKey == GeminiConstants.PERSONALITY_EDITH
        binding.rbSelectFriday.isChecked = personaKey == GeminiConstants.PERSONALITY_FRIDAY
        binding.rbSelectUltron.isChecked = personaKey == GeminiConstants.PERSONALITY_ULTRON

        if (updateVoiceDefault) {
            selectVoice(PersonaEngine.resolve(personaKey).defaultVoice)
        }
        if (::binding.isInitialized) updatePersonaPreview()
    }

    private fun updatePersonaPreview() {
        if (!::binding.isInitialized) return
        val persona = PersonaEngine.resolve(currentSelectedPersona).displayName
        val operator = binding.etUserName.text?.toString()?.trim().takeUnless { it.isNullOrBlank() } ?: "YASH"
        val profile = VoicePersonaRegistry.profileForVoice(getSelectedVoice())
        val customName = preferences.getVoicePersonaCustomization(profile.voiceName, "name")
        binding.tvPersonaPreview.text = "$persona · ${customName.ifBlank { profile.personaName }} (${profile.voiceName})"
        binding.tvPersonaGreeting.text =
            "${profile.primaryExpertise}. Ready to help, $operator."
    }

    private fun showCustomizePersonaDialog() {
        val voice = getSelectedVoice()
        val profile = VoicePersonaRegistry.profileForVoice(voice)
        val fields = listOf(
            Triple("Persona name", "name", preferences.getVoicePersonaCustomization(voice, "name")),
            Triple("Primary expertise", "expertise", preferences.getVoicePersonaCustomization(voice, "expertise")),
            Triple("Communication tone", "tone", preferences.getVoicePersonaCustomization(voice, "tone"))
        )
        val inputs = fields.map { (label, _, currentValue) ->
            EditText(this).apply {
                hint = label
                setText(currentValue)
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
                setSingleLine(true)
            }
        }
        val form = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((resources.displayMetrics.density * 24).toInt())
            inputs.forEachIndexed { index, input ->
                input.hint = "${fields[index].first} (default: ${
                    when (fields[index].second) {
                        "name" -> profile.personaName
                        "expertise" -> profile.primaryExpertise
                        else -> profile.communicationStyle
                    }
                })"
                addView(input)
            }
        }
        AlertDialog.Builder(this)
            .setTitle("Customize $voice persona")
            .setView(form)
            .setPositiveButton("Save") { _, _ ->
                fields.forEachIndexed { index, field ->
                    preferences.setVoicePersonaCustomization(voice, field.second, inputs[index].text.toString())
                }
                updatePersonaPreview()
                Toast.makeText(this, "$voice persona saved", Toast.LENGTH_SHORT).show()
            }
            .setNeutralButton("Reset") { _, _ ->
                fields.forEach { (_, field, _) ->
                    preferences.setVoicePersonaCustomization(voice, field, "")
                }
                updatePersonaPreview()
                Toast.makeText(this, "$voice persona restored to default", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun selectVoice(voiceName: String) {
        val matching = (0 until binding.rgVoiceGroup.childCount)
            .mapNotNull { binding.rgVoiceGroup.getChildAt(it) as? RadioButton }
            .firstOrNull { (it.tag as? String).equals(voiceName, ignoreCase = true) }
        val default = (0 until binding.rgVoiceGroup.childCount)
            .mapNotNull { binding.rgVoiceGroup.getChildAt(it) as? RadioButton }
            .firstOrNull { (it.tag as? String) == GeminiConstants.DEFAULT_VOICE }
        (matching ?: default)?.isChecked = true
    }

    private fun getSelectedVoice(): String {
        return binding.rgVoiceGroup.findViewById<RadioButton>(binding.rgVoiceGroup.checkedRadioButtonId)
            ?.tag as? String ?: GeminiConstants.DEFAULT_VOICE
    }

    private fun saveAndActivate() {
        val userName = binding.etUserName.text?.toString()?.trim()
        if (!userName.isNullOrBlank()) {
            preferences.userName = userName
        } else {
            preferences.userName = "YASH"
        }

        val voice = getSelectedVoice()
        preferences.voice = voice
        preferences.personality = currentSelectedPersona
        preferences.smartAutoReplyPersona = currentSelectedPersona
        val selectedPersona = PersonaEngine.resolve(currentSelectedPersona)

        Toast.makeText(
            this,
            "${selectedPersona.activationMessage} Voice: $voice.",
            Toast.LENGTH_LONG
        ).show()

        finish()
    }
}
