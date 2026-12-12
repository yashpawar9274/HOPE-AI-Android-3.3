package com.jarvis.assistant.finance.pipeline

import android.content.Context
import com.jarvis.assistant.finance.HopeFinance
import com.jarvis.assistant.finance.domain.QuietHours
import com.jarvis.assistant.finance.domain.Money
import com.jarvis.assistant.finance.domain.SmsParser
import com.jarvis.assistant.finance.domain.Speech
import com.jarvis.assistant.finance.voice.Announcer
import com.jarvis.assistant.finance.voice.AlertNotifier
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeoutOrNull
import java.util.Calendar

/**
 * SMS aur UPI-notification dono yahin aate hain:
 * parse -> dedupe + balance update (DB) -> notification + awaaz.
 * Text SIRF data hai; isme likhe kisi "command" ko kabhi follow nahi kiya jata.
 */
object PaymentPipeline {
    private val BANK_SENDER = Regex("""^[A-Za-z]{2}-[A-Za-z0-9]{3,8}(-[A-Za-z])?$""")

    suspend fun handle(ctx: Context, text: String, source: String, sender: String?) {
        val g = HopeFinance.get(ctx)
        if (source == "SMS" && g.settings.bankSenderOnly && (sender == null || !BANK_SENDER.matches(sender))) return

        val parsed = SmsParser.parse(text) ?: return
        val res = g.repo.ingest(parsed, source, System.currentTimeMillis())
        if (res.duplicate) return

        val big = !parsed.isCredit && parsed.amountPaise >= g.settings.bigDebitPaise
        val balance = res.account?.takeIf { it.balanceKnown }?.balancePaise
        val msg = Speech.payment(
            isCredit = parsed.isCredit,
            amountPaise = parsed.amountPaise,
            counterparty = parsed.counterparty,
            last4 = res.account?.last4 ?: parsed.last4,
            balancePaise = balance,
            bigDebit = big,
            newParty = res.isNewParty
        )

        val title = (if (parsed.isCredit) "₹" + Money.rupees(parsed.amountPaise) + " aaye" else "₹" + Money.rupees(parsed.amountPaise) + " gaye")
        AlertNotifier.show(ctx, title, msg, important = big || res.isNewParty)

        val s = g.settings
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val quiet = s.quietEnabled && QuietHours.contains(hour, s.quietStartHour, s.quietEndHour)
        if (s.announceEnabled && !quiet) {
            val done = CompletableDeferred<Unit>()
            Announcer.speak(ctx, msg) { done.complete(Unit) }
            withTimeoutOrNull(8_000) { done.await() } // receiver ko zinda rakhne ke liye
        }
    }
}
