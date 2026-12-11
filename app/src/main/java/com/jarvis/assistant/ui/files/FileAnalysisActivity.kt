package com.jarvis.assistant.ui.files

import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.R
import com.jarvis.assistant.ai.GeneralFileAnalysisRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FileAnalysisActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_START_PICKER = "file_analysis.start_picker"
        const val EXTRA_QUESTION = "file_analysis.question"
    }

    private val app by lazy { application as JarvisApp }
    private lateinit var status: TextView
    private lateinit var selectedFile: TextView
    private lateinit var result: TextView
    private lateinit var chooseButton: Button
    private lateinit var analyzeButton: Button
    private var selectedUri: Uri? = null
    private var analysisJob: kotlinx.coroutines.Job? = null

    private val filePicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) {
            status.text = "No file selected. You can choose a supported file to continue."
            return@registerForActivityResult
        }
        selectedUri = uri
        val repository = createRepository()
        selectedFile.text = repository.displayName(uri)
        analyzeButton.isEnabled = true
        status.text = "Review the selected file, then tap Analyze. HOPE will ask before sending it to Gemini."
        result.text = ""
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        com.jarvis.assistant.util.ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        com.jarvis.assistant.ai.CapabilityRegistry.refreshFileAnalysisStatus(app.preferences.apiKey.isNotBlank())
        setContentView(createContent())
        if (savedInstanceState == null && intent.getBooleanExtra(EXTRA_START_PICKER, false)) {
            window.decorView.post { launchPicker() }
        }
    }

    override fun onDestroy() {
        analysisJob?.cancel()
        super.onDestroy()
    }

    private fun createContent(): android.view.View {
        val padding = (20 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
            setBackgroundColor(ContextCompat.getColor(this@FileAnalysisActivity, R.color.bg_space))
        }
        root.addView(TextView(this).apply {
            text = "Analyze a file"
            textSize = 24f
            setTextColor(ContextCompat.getColor(this@FileAnalysisActivity, R.color.text_primary))
        })
        root.addView(TextView(this).apply {
            text = "Supported: PDF, text/code, CSV, JSON, XML, HTML, JPEG/PNG/WebP images, and OGG/WAV/MP3/M4A audio."
            textSize = 14f
            setPadding(0, padding / 3, 0, padding / 2)
            setTextColor(ContextCompat.getColor(this@FileAnalysisActivity, R.color.text_secondary))
        })
        status = TextView(this).apply {
            text = "Choose a file. Its contents stay on your device unless you confirm sending it to Gemini."
            textSize = 14f
            setTextColor(ContextCompat.getColor(this@FileAnalysisActivity, R.color.text_primary))
        }
        root.addView(status)
        selectedFile = TextView(this).apply {
            text = "No file selected"
            textSize = 16f
            setPadding(0, padding / 2, 0, padding / 2)
            setTextColor(ContextCompat.getColor(this@FileAnalysisActivity, R.color.text_primary))
        }
        root.addView(selectedFile)
        chooseButton = Button(this).apply {
            text = "Choose file"
            setOnClickListener { launchPicker() }
        }
        root.addView(chooseButton)
        analyzeButton = Button(this).apply {
            text = "Analyze with Gemini"
            isEnabled = false
            setOnClickListener { confirmAndAnalyze() }
        }
        root.addView(analyzeButton)
        val scrollView = ScrollView(this)
        result = TextView(this).apply {
            textSize = 15f
            gravity = Gravity.TOP
            setPadding(0, padding / 2, 0, padding)
            setTextColor(ContextCompat.getColor(this@FileAnalysisActivity, R.color.text_primary))
        }
        scrollView.addView(result)
        root.addView(
            scrollView,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
        )
        return root
    }

    private fun launchPicker() {
        filePicker.launch(com.jarvis.assistant.ai.GeneralFileAnalysisPolicy.supportedMimeTypes())
    }

    private fun confirmAndAnalyze() {
        val uri = selectedUri ?: return
        val repository = createRepository()
        val name = repository.displayName(uri)
        MaterialAlertDialogBuilder(this)
            .setTitle("Send file to Gemini?")
            .setMessage(
                "HOPE will send \"$name\" to Google Gemini to answer your request. " +
                    "The file is not saved by this analysis feature. Continue?"
            )
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Send and analyze") { _, _ -> analyze(uri) }
            .show()
    }

    private fun analyze(uri: Uri) {
        val repository = createRepository()
        val question = intent.getStringExtra(EXTRA_QUESTION).orEmpty()
        chooseButton.isEnabled = false
        analyzeButton.isEnabled = false
        status.text = "Analyzing the selected file with Gemini…"
        result.text = ""
        analysisJob = lifecycleScope.launch {
            try {
                val analysis = withContext(Dispatchers.IO) {
                    repository.analyze(uri, question)
                }
                selectedFile.text = analysis.fileName
                result.text = analysis.analysis
                status.text = "Analysis complete • ${analysis.mimeType}"
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                status.text = error.message ?: "File analysis failed."
            } finally {
                chooseButton.isEnabled = true
                analyzeButton.isEnabled = selectedUri != null
                analysisJob = null
            }
        }
    }

    private fun createRepository() = GeneralFileAnalysisRepository(
        contentResolver,
        app.geminiTextGeneration,
        app.clipboardImageProcessor
    )
}
