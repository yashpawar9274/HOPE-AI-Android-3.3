package com.jarvis.assistant.finance.data

import android.content.Context
import com.jarvis.assistant.finance.domain.PayLimits

/** Saari limits aur switches. Paise mein store hote hain. */
class SettingsStore(ctx: Context) {
    private val sp = ctx.applicationContext.getSharedPreferences("hope_finance_settings", Context.MODE_PRIVATE)

    var announceEnabled: Boolean
        get() = sp.getBoolean("announce", false)
        set(v) = sp.edit().putBoolean("announce", v).apply()

    /** Sirf bank-style sender (AX-HDFCBK) ke SMS maane jayein; dost ka "Rs 500 received" nahi. */
    var bankSenderOnly: Boolean
        get() = sp.getBoolean("bank_sender_only", true)
        set(v) = sp.edit().putBoolean("bank_sender_only", v).apply()

    var upiNotificationsEnabled: Boolean
        get() = sp.getBoolean("upi_notifications_enabled", false)
        set(v) = sp.edit().putBoolean("upi_notifications_enabled", v).apply()

    var bigDebitPaise: Long
        get() = sp.getLong("big_debit", 200_000L)
        set(v) = sp.edit().putLong("big_debit", v).apply()

    var quietEnabled: Boolean
        get() = sp.getBoolean("quiet", true)
        set(v) = sp.edit().putBoolean("quiet", v).apply()
    var quietStartHour: Int
        get() = sp.getInt("quiet_start", 23)
        set(v) = sp.edit().putInt("quiet_start", v).apply()
    var quietEndHour: Int
        get() = sp.getInt("quiet_end", 7)
        set(v) = sp.edit().putInt("quiet_end", v).apply()

    var perPaymentPaise: Long
        get() = sp.getLong("per_payment", 50_000L)
        set(v) = sp.edit().putLong("per_payment", v).apply()
    var dailyPaise: Long
        get() = sp.getLong("daily", 200_000L)
        set(v) = sp.edit().putLong("daily", v).apply()
    var biometricAbovePaise: Long
        get() = sp.getLong("bio_above", 100_000L)
        set(v) = sp.edit().putLong("bio_above", v).apply()

    fun payLimits() = PayLimits(perPaymentPaise, dailyPaise, biometricAbovePaise)
}
