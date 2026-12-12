package com.jarvis.assistant.finance.domain

import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

data class Period(val label: String, val fromMs: Long, val toMs: Long)

object Periods {
    private fun start(d: LocalDate, z: ZoneId) = d.atStartOfDay(z).toInstant().toEpochMilli()

    fun today(now: Long, z: ZoneId): Period {
        val d = Instant.ofEpochMilli(now).atZone(z).toLocalDate()
        return Period("aaj", start(d, z), start(d.plusDays(1), z) - 1)
    }

    fun yesterday(now: Long, z: ZoneId): Period {
        val d = Instant.ofEpochMilli(now).atZone(z).toLocalDate().minusDays(1)
        return Period("kal", start(d, z), start(d.plusDays(1), z) - 1)
    }

    fun thisWeek(now: Long, z: ZoneId): Period {
        val d = Instant.ofEpochMilli(now).atZone(z).toLocalDate()
        val monday = d.with(DayOfWeek.MONDAY)
        return Period("is hafte", start(monday, z), start(monday.plusDays(7), z) - 1)
    }

    fun thisMonth(now: Long, z: ZoneId): Period {
        val d = Instant.ofEpochMilli(now).atZone(z).toLocalDate().withDayOfMonth(1)
        return Period("is mahine", start(d, z), start(d.plusMonths(1), z) - 1)
    }

    fun lastMonth(now: Long, z: ZoneId): Period {
        val d = Instant.ofEpochMilli(now).atZone(z).toLocalDate().withDayOfMonth(1).minusMonths(1)
        return Period("pichle mahine", start(d, z), start(d.plusMonths(1), z) - 1)
    }
}

data class Report(
    val period: Period,
    val incomePaise: Long,
    val expensePaise: Long,
    val count: Int,
    val byCategory: List<Pair<String, Long>>,
    val topMerchants: List<Pair<String, Long>>,
    val biggestExpense: Txn?
) {
    val netPaise: Long get() = incomePaise - expensePaise
}

object ReportCalc {
    fun build(period: Period, all: List<Txn>): Report {
        val t = all.filter { it.timestamp in period.fromMs..period.toMs }
        val debits = t.filter { !it.isCredit }
        return Report(
            period = period,
            incomePaise = t.filter { it.isCredit }.sumOf { it.amountPaise },
            expensePaise = debits.sumOf { it.amountPaise },
            count = t.size,
            byCategory = debits.groupBy { it.category }
                .map { it.key to it.value.sumOf { x -> x.amountPaise } }
                .sortedByDescending { it.second },
            topMerchants = debits.mapNotNull { txn ->
                txn.counterparty?.let { it to txn.amountPaise }
            }
                .groupBy({ it.first }, { it.second })
                .map { it.key to it.value.sum() }
                .sortedByDescending { it.second }
                .take(5),
            biggestExpense = debits.maxByOrNull { it.amountPaise }
        )
    }

    fun text(r: Report): String {
        if (r.count == 0) return "${r.period.label} koi transaction nahi hui."
        val sb = StringBuilder()
        sb.append("${r.period.label}: kharch ₹${Money.rupees(r.expensePaise)}, aaya ₹${Money.rupees(r.incomePaise)}")
        sb.append(", bacha ₹${Money.rupees(r.netPaise)}. ")
        r.byCategory.firstOrNull()?.let { sb.append("Sabse zyada kharch ${it.first} mein (₹${Money.rupees(it.second)}). ") }
        r.biggestExpense?.let {
            sb.append("Sabse bada kharch ₹${Money.rupees(it.amountPaise)}")
            if (it.counterparty != null) sb.append(" (${it.counterparty})")
            sb.append(".")
        }
        return sb.toString().trim()
    }
}
