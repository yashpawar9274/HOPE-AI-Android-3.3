package com.jarvis.assistant.ui.integrations

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jarvis.assistant.R
import com.jarvis.assistant.autoreply.NotificationIntelligenceStore
import com.jarvis.assistant.background.JarvisConversationService
import com.jarvis.assistant.util.PermissionHelper
import com.jarvis.assistant.util.ThemeManager

class BatteryHealthActivity : AppCompatActivity() {
    private lateinit var statusView: TextView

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

        root.addView(titleText("BACKGROUND RELIABILITY"))
        root.addView(descriptionText(
            "Reports Android-visible health only. HOPE does not claim protected battery settings or services changed unless Android confirms the state."
        ))
        statusView = descriptionText("")
        root.addView(statusView)
        root.addView(actionButton("Open battery optimization settings") {
            PermissionHelper.requestBatteryOptimization(this)
        })
        root.addView(actionButton("Open app permission settings") {
            PermissionHelper.openAppSettings(this)
        })
        root.addView(actionButton("Open Notification Access settings") {
            PermissionHelper.openNotificationListenerSettings(this)
        })
        root.addView(actionButton("Open Accessibility settings") {
            PermissionHelper.openAccessibilitySettings(this)
        })
        root.addView(actionButton("Refresh health status") { updateStatus() })
        updateStatus()
    }

    override fun onResume() {
        super.onResume()
        if (::statusView.isInitialized) updateStatus()
    }

    private fun updateStatus() {
        val batteryWhitelisted = PermissionHelper.hasBatteryOptimizationPermission(this)
        val microphone = PermissionHelper.hasRecordAudioPermission(this)
        val notification = PermissionHelper.hasNotificationPermission(this)
        val listener = PermissionHelper.isNotificationListenerEnabled(this)
        val accessibility = PermissionHelper.isAccessibilityServiceEnabled(this)
        val overlay = PermissionHelper.hasOverlayPermission(this)
        val listenerConnected = NotificationIntelligenceStore.isListenerConnected(this)
        val serviceActive = JarvisConversationService.isSessionOn.value
        val standby = JarvisConversationService.isStandby.value
        val missing = buildList {
            if (!microphone) add("Microphone")
            if (!notification) add("Notification")
            if (!listener) add("Notification Access")
            if (!batteryWhitelisted) add("Battery optimization allowance")
        }
        statusView.text = buildString {
            append("Battery optimization exemption: ")
            append(if (batteryWhitelisted) "verified GRANTED" else "NOT granted")
            append("\nMicrophone: ").append(if (microphone) "granted" else "missing")
            append("\nNotification permission: ").append(if (notification) "granted" else "missing")
            append("\nNotification listener: ").append(if (listener) "enabled" else "disabled")
            append(" (${if (listenerConnected) "connected" else "not connected"})")
            append("\nAccessibility service: ").append(if (accessibility) "enabled" else "disabled")
            append("\nOverlay permission: ").append(if (overlay) "granted" else "missing")
            append("\nVoice foreground session: ").append(if (serviceActive) "active" else "off")
            append("\nStandby listener: ").append(if (standby) "active" else "off")
            append("\n\nMissing or incomplete: ")
            append(if (missing.isEmpty()) "none reported" else missing.joinToString())
        }
        statusView.setTextColor(ContextCompat.getColor(
            this,
            if (missing.isEmpty()) R.color.status_green else R.color.accent_sapphire
        ))
    }

    private fun titleText(text: String) = TextView(this).apply {
        this.text = text
        textSize = 22f
        setTypeface(typeface, android.graphics.Typeface.BOLD)
        setTextColor(ContextCompat.getColor(context, R.color.text_primary))
        setPadding(0, dp(10), 0, dp(8))
    }

    private fun descriptionText(text: String) = TextView(this).apply {
        this.text = text
        textSize = 13f
        setTextColor(ContextCompat.getColor(context, R.color.text_muted))
        setPadding(0, dp(8), 0, dp(10))
    }

    private fun actionButton(text: String, action: () -> Unit) = Button(this).apply {
        this.text = text
        setOnClickListener { action() }
        setPadding(dp(12), dp(10), dp(12), dp(10))
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
