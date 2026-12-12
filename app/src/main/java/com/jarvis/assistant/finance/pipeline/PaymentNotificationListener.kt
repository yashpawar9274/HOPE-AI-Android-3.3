package com.jarvis.assistant.finance.pipeline

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.jarvis.assistant.finance.data.SettingsStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * GPay / PhonePe / Paytm / BHIM ki notification padhta hai.
 * Agar HOPE mein pehle se NotificationListenerService hai, to ye class mat jodo:
 * uske onNotificationPosted se seedha PaymentNotificationListener.process(...) call kar do.
 */
class PaymentNotificationListener : NotificationListenerService() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        process(applicationContext, sbn, scope)
    }

    companion object {
        val UPI_APPS = setOf(
            "com.google.android.apps.nbu.paisa.user", // Google Pay
            "com.phonepe.app",
            "net.one97.paytm",
            "in.org.npci.upiapp" // BHIM
        )

        fun process(ctx: android.content.Context, sbn: StatusBarNotification, scope: CoroutineScope) {
            if (sbn.packageName !in UPI_APPS) return
            if (!SettingsStore(ctx).upiNotificationsEnabled) return
            val ex = sbn.notification.extras
            val title = ex.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
            val body = (ex.getCharSequence(Notification.EXTRA_BIG_TEXT) ?: ex.getCharSequence(Notification.EXTRA_TEXT))
                ?.toString().orEmpty()
            if (title.isEmpty() && body.isEmpty()) return
            scope.launch {
                try {
                    PaymentPipeline.handle(ctx, "$title. $body", "NOTIF", sbn.packageName)
                } catch (error: Exception) {
                    android.util.Log.e("HopeFinance", "UPI notification processing failed.", error)
                }
            }
        }
    }
}
