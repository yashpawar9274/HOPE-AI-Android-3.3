package com.jarvis.assistant.ui.news

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.SpannableString
import android.text.Spanned
import android.text.style.URLSpan
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.R
import com.jarvis.assistant.news.NewsBriefingStore
import com.jarvis.assistant.news.StartupNewsBriefingManager
import com.jarvis.assistant.util.ThemeManager

class NewsBriefingActivity : AppCompatActivity() {
    private lateinit var briefingView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(32))
        }
        val scroll = ScrollView(this).apply { addView(root) }
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(dp(18) + bars.left, dp(18) + bars.top, dp(18) + bars.right, dp(32) + bars.bottom)
            insets
        }
        setContentView(scroll)
        ThemeManager.applyDynamicBackground(root)

        root.addView(title("DAILY NEWS BRIEFING"))
        root.addView(description(
            "HOPE requests recent headlines from Google News RSS, verifies the source metadata, and caches up to three stories. It does not invent or replace source facts."
        ))

        val prefs = (application as JarvisApp).preferences
        val enabled = SwitchCompat(this).apply {
            isChecked = prefs.isStartupNewsEnabled
            text = "Automatic startup briefing"
            setOnCheckedChangeListener { _, checked ->
                prefs.isStartupNewsEnabled = checked
            }
        }
        root.addView(enabled)

        val language = Button(this).apply {
            text = "Briefing language: ${prefs.newsBriefingLanguage}"
            setOnClickListener { showLanguageDialog() }
        }
        root.addView(language)
        root.addView(Button(this).apply {
            text = "Fetch latest news now"
            setOnClickListener { StartupNewsBriefingManager.manualLatestNews(this@NewsBriefingActivity) }
        })

        briefingView = TextView(this).apply {
            textSize = 13f
            setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            setPadding(0, dp(12), 0, dp(12))
            movementMethod = LinkMovementMethod.getInstance()
        }
        root.addView(briefingView)
        renderCached()
    }

    private fun showLanguageDialog() {
        val prefs = (application as JarvisApp).preferences
        val choices = arrayOf("English", "Hindi", "Hinglish")
        val selected = choices.indexOf(prefs.newsBriefingLanguage).coerceAtLeast(0)
        AlertDialog.Builder(this)
            .setTitle("Briefing language")
            .setSingleChoiceItems(choices, selected) { dialog, index ->
                prefs.newsBriefingLanguage = choices[index]
                dialog.dismiss()
                recreate()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun renderCached() {
        val briefing = NewsBriefingStore(this).load()
        if (briefing == null || !briefing.isComplete) {
            briefingView.text = "No verified cached briefing is available."
            return
        }
        val text = buildString {
            append("Cached briefing • ${briefing.dateKey}\n\n")
            briefing.items.forEachIndexed { index, item ->
                append("${index + 1}. ${item.headline}\n")
                append("${item.summary}\n")
                append("Source: ${item.publisher}\n")
                append("${item.sourceUrl}\n\n")
            }
        }
        val span = SpannableString(text)
        briefing.items.forEach { item ->
            val start = text.indexOf(item.sourceUrl)
            if (start >= 0) {
                span.setSpan(URLSpan(item.sourceUrl), start, start + item.sourceUrl.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
        }
        briefingView.text = span
    }

    private fun title(text: String) = TextView(this).apply {
        this.text = text
        textSize = 22f
        setTypeface(typeface, android.graphics.Typeface.BOLD)
        setTextColor(ContextCompat.getColor(context, R.color.text_primary))
        setPadding(0, dp(8), 0, dp(8))
    }

    private fun description(text: String) = TextView(this).apply {
        this.text = text
        textSize = 13f
        setTextColor(ContextCompat.getColor(context, R.color.text_muted))
        setPadding(0, dp(8), 0, dp(12))
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
