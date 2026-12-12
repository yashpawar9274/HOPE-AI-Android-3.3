package com.jarvis.assistant.finance.domain

import java.math.BigDecimal
import java.math.RoundingMode

/** Saara paisa "paise" (Long) mein rakha jata hai taaki float ki galti na ho. */
object Money {
    fun parseToPaise(s: String): Long? = try {
        BigDecimal(s.replace(",", "").trim())
            .setScale(2, RoundingMode.HALF_UP)
            .movePointRight(2)
            .longValueExact()
    } catch (e: NumberFormatException) {
        null
    } catch (e: ArithmeticException) {
        null
    }

    /** 50000 -> "500", 12345 -> "123.45" */
    fun rupees(paise: Long): String {
        val abs = kotlin.math.abs(paise)
        val r = abs / 100
        val p = abs % 100
        val body = if (p == 0L) r.toString() else r.toString() + "." + p.toString().padStart(2, '0')
        return if (paise < 0) "-$body" else body
    }

    /** UPI link ke liye hamesha 2 decimal: "500.00" */
    fun fixed2(paise: Long): String {
        val r = paise / 100
        val p = kotlin.math.abs(paise % 100)
        return r.toString() + "." + p.toString().padStart(2, '0')
    }
}
