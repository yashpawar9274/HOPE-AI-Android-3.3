package com.jarvis.assistant.finance.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jarvis.assistant.finance.HopeFinance
import com.jarvis.assistant.finance.data.PayeeEntity
import com.jarvis.assistant.finance.domain.FinanceAssistant
import com.jarvis.assistant.finance.domain.Money
import com.jarvis.assistant.finance.domain.PayDecision
import com.jarvis.assistant.finance.domain.Report
import com.jarvis.assistant.finance.domain.ReportCalc
import com.jarvis.assistant.finance.domain.AccBal
import com.jarvis.assistant.finance.pay.PaymentDraft
import com.jarvis.assistant.finance.pay.PaymentService
import com.jarvis.assistant.finance.voice.Announcer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.ZoneId

class FinanceViewModel(private val app: Application) : AndroidViewModel(app) {
    private val g = HopeFinance.get(app)
    private val pay = PaymentService(app)
    private val zone = ZoneId.systemDefault()

    private fun <T> kotlinx.coroutines.flow.Flow<T>.hot(initial: T) =
        stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), initial)

    val accounts = g.dao.accounts().hot(emptyList())
    val txns = g.dao.recent(2000).hot(emptyList())
    val payees = g.dao.payees().hot(emptyList())
    val draft: StateFlow<PaymentDraft?> = g.paymentDraft.asStateFlow()

    val settings get() = g.settings

    val periodKey = MutableStateFlow("month")
    val report: StateFlow<Report?> = combine(txns, periodKey) { list, key ->
        ReportCalc.build(FinanceAssistant.period(key, System.currentTimeMillis(), zone), list.map { it.toDomain() })
    }.hot(null)

    val answer = MutableStateFlow("")
    val message = MutableStateFlow<String?>(null)

    fun say(m: String) { message.value = m }

    fun ask(q: String, speak: Boolean) {
        val intent = FinanceAssistant.interpret(q)
        val text = if (intent == null) {
            "Ye sawal samajh nahi aaya. Aise pucho: 'aaj kitna kharch hua', 'balance kitna hai', 'is mahine ki report'."
        } else {
            FinanceAssistant.respond(
                intent, txns.value.map { it.toDomain() },
                accounts.value.map { AccBal(it.name, it.last4, it.balancePaise, it.balanceKnown) },
                System.currentTimeMillis(), zone
            )
        }
        answer.value = text
        if (speak) Announcer.speak(app, text)
    }

    fun addAccount(name: String, last4: String, opening: String) = viewModelScope.launch {
        if (name.isBlank()) { say("Account ka naam likho."); return@launch }
        val p = Money.parseToPaise(opening)
        if (p == null) { say("Balance sahi nahi hai."); return@launch }
        g.repo.createAccount(name.trim(), last4.trim(), p)
        say("Account add ho gaya.")
    }

    fun setBalance(id: Long, text: String) = viewModelScope.launch {
        val p = Money.parseToPaise(text)
        if (p == null) say("Balance sahi nahi hai.") else { g.repo.setBalance(id, p); say("Balance update ho gaya.") }
    }

    fun addManual(accountId: Long?, amount: String, isCredit: Boolean, note: String) = viewModelScope.launch {
        val p = Money.parseToPaise(amount)
        if (p == null || p <= 0) { say("Amount sahi nahi hai."); return@launch }
        g.repo.addManual(accountId, p, isCredit, note, note.ifBlank { null }, System.currentTimeMillis())
        say("Entry add ho gayi.")
    }

    fun addPayee(name: String, upi: String) = viewModelScope.launch {
        if (name.isBlank() || !upi.contains("@")) { say("Naam aur sahi UPI ID (name@bank) likho."); return@launch }
        g.dao.insertPayee(PayeeEntity(name = name.trim(), upiId = upi.trim()))
        say("Payee save ho gaya.")
    }

    fun deletePayee(p: PayeeEntity) = viewModelScope.launch { g.dao.deletePayee(p) }

    fun createDraft(payeeId: Long, amount: String, note: String) = viewModelScope.launch {
        val p = Money.parseToPaise(amount)
        if (p == null) { say("Amount sahi nahi hai."); return@launch }
        pay.createDraft(payeeId, p, note, origin = "USER").onFailure { say(it.message ?: "Block ho gaya.") }
    }

    fun cancelDraft() = pay.cancelDraft()

    /** Sirf Confirm button se. Limit dubara check hoti hai, phir onAllowed() mein UPI app khulti hai. */
    fun confirm(d: PaymentDraft, onAllowed: () -> Unit) = viewModelScope.launch {
        when (val r = pay.markInitiated(d)) {
            is PayDecision.Allowed -> onAllowed()
            is PayDecision.Blocked -> say(r.reason)
        }
    }
}
