package com.jarvis.assistant.finance.domain

import java.time.ZoneId

enum class Metric { BALANCE, SPENT, INCOME, BIGGEST, REPORT }

data class FinanceIntent(val metric: Metric, val periodKey: String)

/**
 * Hinglish/Hindi/English sawal ko samajhta hai. Number hamesha database se aata hai,
 * LLM ko andaza lagane ka mauka nahi milta.
 */
object FinanceAssistant {
    fun interpret(q: String): FinanceIntent? {
        val s = q.lowercase()
        fun has(vararg w: String) = w.any { s.contains(it) }
        val period = when {
            has("pichle mahine", "last month", "पिछले महीने") -> "last_month"
            has("kal ", "kal?", "yesterday", "कल") || s.trim().endsWith("kal") -> "yesterday"
            has("hafte", "hafta", "week", "हफ्ते") -> "week"
            has("aaj", "today", "आज") -> "today"
            else -> "month"
        }
        val metric = when {
            has("balance", "bal ", "बैलेंस", "kitne paise bache", "kitna bacha") -> Metric.BALANCE
            has("sabse bada", "sabse zyada kharch", "biggest", "largest") -> Metric.BIGGEST
            has("report", "summary", "hisab", "हिसाब") -> Metric.REPORT
            has("kharch", "kharcha", "spent", "spend", "expense", "debit", "खर्च") -> Metric.SPENT
            has("aaya", "aaye", "income", "received", "credit", "kamai", "आए") -> Metric.INCOME
            else -> return null
        }
        return FinanceIntent(metric, period)
    }

    fun period(key: String, now: Long, z: ZoneId): Period = when (key) {
        "today" -> Periods.today(now, z)
        "yesterday" -> Periods.yesterday(now, z)
        "week" -> Periods.thisWeek(now, z)
        "last_month" -> Periods.lastMonth(now, z)
        else -> Periods.thisMonth(now, z)
    }

    fun respond(i: FinanceIntent, txns: List<Txn>, balances: List<AccBal>, now: Long, z: ZoneId): String {
        if (i.metric == Metric.BALANCE) {
            if (balances.isEmpty()) return "Abhi koi account add nahi hai. Pehle account aur balance daalo."
            return balances.joinToString(" ") {
                val tag = if (it.known) "" else " (balance set nahi hai)"
                "${it.name}: ₹${Money.rupees(it.balancePaise)}$tag."
            }
        }
        val r = ReportCalc.build(period(i.periodKey, now, z), txns)
        return when (i.metric) {
            Metric.SPENT -> "${r.period.label} aapne ₹${Money.rupees(r.expensePaise)} kharch kiye."
            Metric.INCOME -> "${r.period.label} ₹${Money.rupees(r.incomePaise)} aaye."
            Metric.BIGGEST -> r.biggestExpense?.let {
                "${r.period.label} sabse bada kharch ₹${Money.rupees(it.amountPaise)}" +
                    (it.counterparty?.let { c -> " ($c)" } ?: "") + " raha."
            } ?: "${r.period.label} koi kharch nahi hua."
            else -> ReportCalc.text(r)
        }
    }
}
