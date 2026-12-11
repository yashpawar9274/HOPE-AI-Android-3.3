package com.jarvis.assistant.ui.integrations

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.jarvis.assistant.ai.CapabilityRegistry
import com.jarvis.assistant.media.SpotifyAction
import com.jarvis.assistant.media.SpotifyMediaController
import com.jarvis.assistant.ui.common.HopeButtonStyler
import com.jarvis.assistant.ui.permission.PermissionActivity
import com.jarvis.assistant.ui.settings.NotificationAppsActivity
import com.jarvis.assistant.ui.news.NewsBriefingActivity
import com.jarvis.assistant.util.ThemeManager

class AdvancedIntegrationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(32))
        }
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(dp(18) + bars.left, dp(18) + bars.top, dp(18) + bars.right, dp(32) + bars.bottom)
            insets
        }
        scroll.addView(root)
        setContentView(scroll)
        ThemeManager.applyDynamicBackground(root)

        root.addView(TextView(this).apply {
            text = "ADVANCED INTEGRATIONS"
            textSize = 22f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        })
        root.addView(TextView(this).apply {
            text = "Actual integration and permission status. Placeholder integrations are never shown as available."
            textSize = 13f
            setPadding(0, dp(8), 0, dp(12))
        })
        root.addView(cardButton("Permission Manager", HopeButtonStyler.Variant.PRIMARY) {
            startActivity(Intent(this, PermissionActivity::class.java))
        })
        root.addView(cardButton("Notification Intelligence", HopeButtonStyler.Variant.PRIMARY) {
            startActivity(Intent(this, NotificationAppsActivity::class.java))
        })
        root.addView(cardButton("Battery Health & Reliability") {
            startActivity(Intent(this, BatteryHealthActivity::class.java))
        })
        root.addView(cardButton("Daily News Briefing") {
            startActivity(Intent(this, NewsBriefingActivity::class.java))
        })
        root.addView(cardButton("Open Spotify", HopeButtonStyler.Variant.PRIMARY) {
            SpotifyMediaController(this).execute(SpotifyAction.OPEN)
        })
        root.addView(cardButton("Spotify Play / Pause") {
            SpotifyMediaController(this).execute(SpotifyAction.PLAY_PAUSE)
        })
        root.addView(cardButton("Spotify Next") {
            SpotifyMediaController(this).execute(SpotifyAction.NEXT)
        })
        root.addView(cardButton("Spotify Previous") {
            SpotifyMediaController(this).execute(SpotifyAction.PREVIOUS)
        })
        root.addView(TextView(this).apply {
            text = "\nCAPABILITY STATUS"
            textSize = 16f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        })
        CapabilityRegistry.capabilities.forEach { capability ->
            root.addView(TextView(this).apply {
                text = "${capability.capabilityName}: ${CapabilityRegistry.getCapabilityStatus(capability.id)}"
                textSize = 13f
                setPadding(0, dp(8), 0, dp(8))
            })
        }
    }

    private fun cardButton(
        text: String,
        variant: HopeButtonStyler.Variant = HopeButtonStyler.Variant.OUTLINED,
        action: () -> Unit
    ) = MaterialButton(this).apply {
        this.text = text
        HopeButtonStyler.apply(this, variant)
        setOnClickListener { action() }
        layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { bottomMargin = dp(8) }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
