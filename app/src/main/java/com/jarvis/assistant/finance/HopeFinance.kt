package com.jarvis.assistant.finance

import android.content.Context
import com.jarvis.assistant.finance.data.FinanceDb
import com.jarvis.assistant.finance.data.FinanceRepository
import com.jarvis.assistant.finance.data.SettingsStore
import com.jarvis.assistant.finance.pay.PaymentDraft
import kotlinx.coroutines.flow.MutableStateFlow

/** Chhota service-locator. Application class edit karne ki zarurat nahi: kahin se bhi HopeFinance.get(context). */
class HopeFinance private constructor(ctx: Context) {
    val db = FinanceDb.get(ctx)
    val dao = db.dao()
    val repo = FinanceRepository(dao)
    val settings = SettingsStore(ctx)

    /** Agent/UI jo payment taiyar karte hain wo yahan aata hai. Paisa sirf Confirm button se jata hai. */
    val paymentDraft = MutableStateFlow<PaymentDraft?>(null)

    companion object {
        @Volatile private var instance: HopeFinance? = null
        fun get(ctx: Context): HopeFinance = instance ?: synchronized(this) {
            instance ?: HopeFinance(ctx.applicationContext).also { instance = it }
        }
    }
}
