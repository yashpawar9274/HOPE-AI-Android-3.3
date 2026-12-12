package com.jarvis.assistant.finance.pay

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import com.jarvis.assistant.finance.data.PayeeEntity
import com.jarvis.assistant.finance.domain.Money

/** UPI intent kholta hai. PIN user khud UPI app mein daalta hai. */
object PaymentLauncher {
    fun buildUri(payee: PayeeEntity, amountPaise: Long, note: String): Uri =
        Uri.Builder()
            .scheme("upi").authority("pay")
            .appendQueryParameter("pa", payee.upiId)
            .appendQueryParameter("pn", payee.name)
            .appendQueryParameter("am", Money.fixed2(amountPaise))
            .appendQueryParameter("cu", "INR")
            .appendQueryParameter("tn", note.take(50))
            .build()

    fun launch(activity: Activity, payee: PayeeEntity, amountPaise: Long, note: String): Boolean =
        try {
            val i = Intent(Intent.ACTION_VIEW, buildUri(payee, amountPaise, note))
            activity.startActivity(Intent.createChooser(i, "UPI app chuno"))
            true
        } catch (e: ActivityNotFoundException) {
            false
        }
}
