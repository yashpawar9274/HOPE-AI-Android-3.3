package com.jarvis.assistant.finance.pay

import android.content.Context
import com.jarvis.assistant.finance.HopeFinance
import com.jarvis.assistant.finance.data.PayeeEntity
import com.jarvis.assistant.finance.data.PaymentLogEntity
import com.jarvis.assistant.finance.domain.PayDecision
import com.jarvis.assistant.finance.domain.PaymentRules
import java.time.LocalDate
import java.time.ZoneId

data class PaymentDraft(
    val payee: PayeeEntity,
    val amountPaise: Long,
    val note: String,
    /** USER = tune khud banaya. Kuch aur (jaise "MAIL") = untrusted, UI laal warning dikhayega. */
    val origin: String,
    val decision: PayDecision.Allowed
)

/**
 * Agent ke liye sirf createDraft() hai. Payment chalane ka koi function yahan nahi hai:
 * paisa tabhi jata hai jab UI mein Confirm dabe aur UPI app mein tu khud PIN daale.
 */
class PaymentService(private val ctx: Context) {
    private val g get() = HopeFinance.get(ctx)

    private fun startOfToday(): Long =
        LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()

    suspend fun evaluate(payee: PayeeEntity?, amountPaise: Long): PayDecision {
        val today = g.dao.initiatedSince(startOfToday())
        return PaymentRules.evaluate(g.settings.payLimits(), payee != null, amountPaise, today)
    }

    /** Draft banata hai (agar rules allow karein). Null = block; reason PayDecision.Blocked mein. */
    suspend fun createDraft(payeeId: Long, amountPaise: Long, note: String, origin: String): Result<PaymentDraft> {
        val payee = g.dao.payeeById(payeeId)
            ?: return Result.failure(IllegalStateException("Ye payee saved/whitelist mein nahi hai."))
        return when (val d = evaluate(payee, amountPaise)) {
            is PayDecision.Blocked -> Result.failure(IllegalStateException(d.reason))
            is PayDecision.Allowed -> {
                val draft = PaymentDraft(payee, amountPaise, note, origin, d)
                g.paymentDraft.value = draft
                Result.success(draft)
            }
        }
    }

    fun cancelDraft() { g.paymentDraft.value = null }

    /** UI Confirm ke baad hi call hota hai. Limit dubara check hoti hai (race se bachne ke liye). */
    suspend fun markInitiated(draft: PaymentDraft): PayDecision {
        val d = evaluate(draft.payee, draft.amountPaise)
        if (d is PayDecision.Allowed) {
            g.dao.insertPaymentLog(
                PaymentLogEntity(
                    payeeId = draft.payee.id, amountPaise = draft.amountPaise,
                    note = draft.note, createdAt = System.currentTimeMillis()
                )
            )
            g.paymentDraft.value = null
        }
        return d
    }
}
