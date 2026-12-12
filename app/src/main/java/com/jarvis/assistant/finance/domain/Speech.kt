package com.jarvis.assistant.finance.domain

/** TTS ke liye Hindi (Devanagari) announcement text. */
object Speech {
    fun payment(
        isCredit: Boolean,
        amountPaise: Long,
        counterparty: String?,
        last4: String?,
        balancePaise: Long?,
        bigDebit: Boolean,
        newParty: Boolean
    ): String {
        val amt = Money.rupees(amountPaise)
        val acct = if (last4 != null) "खाते $last4" else "खाते"
        val sb = StringBuilder()
        if (!isCredit && bigDebit) sb.append("ध्यान दें, बड़ा भुगतान. ")
        if (isCredit) {
            sb.append("आपके $acct में $amt रुपये आए")
            if (counterparty != null) sb.append(", $counterparty की तरफ़ से")
        } else {
            sb.append("आपके $acct से $amt रुपये कट गए")
            if (counterparty != null) sb.append(", $counterparty को")
        }
        sb.append(". ")
        if (!isCredit && newParty) sb.append("यह नया रिसीवर है. ")
        if (balancePaise != null) sb.append("बैलेंस ${Money.rupees(balancePaise)} रुपये है.")
        return sb.toString().trim()
    }
}

object QuietHours {
    fun contains(hour: Int, startHour: Int, endHour: Int): Boolean =
        if (startHour == endHour) false
        else if (startHour < endHour) hour in startHour until endHour
        else hour >= startHour || hour < endHour
}
