package com.jarvis.assistant.finance.domain

/**
 * Bank SMS / UPI notification text se transaction nikalta hai (offline, regex).
 * OTP, future/pending, failed, promo wale message ignore hote hain (null return).
 */
object SmsParser {
    private val SKIP = Regex(
        """(?i)\b(otp|one[- ]?time|verification code|will be debited|will be credited|has been requested|collect request|requested money|failed|declined|unsuccessful|due on|minimum amount due|pre-?approved|loan offer|apply now)\b"""
    )
    private val AMOUNT = Regex("""(?i)(?:\brs\.?|\binr|₹)\s*([0-9][0-9,]*(?:\.[0-9]{1,2})?)""")
    private val DEBIT = Regex("""(?i)\b(debited|debit|spent|paid|sent|withdrawn|withdrawal|purchase|transferred|payment of)\b""")
    private val CREDIT = Regex("""(?i)\b(credited|credit|received|deposited|refund(?:ed)?)\b""")
    private val BAL_KEY = Regex("""(?i)\b(?:avl\.?\s*bal(?:ance)?|avail(?:able)?\.?\s*bal(?:ance)?|a/c\s*bal(?:ance)?|bal(?:ance)?)\b""")
    private val ACCT = Regex("""(?i)\b(?:a/c|acct?|account|card)\s*(?:no\.?|number)?\s*(?:ending(?:\s+with)?)?\s*[xX*]*\s*(\d{3,4})\b""")
    private val REF1 = Regex("""(?i)(?:upi\s*ref(?:erence)?(?:\s*(?:no|number|id))?|ref(?:erence)?\s*(?:no|number|id)?|rrn|txn\s*id|utr)\.?\s*[:\-]?\s*(\d{6,18})""")
    private val REF2 = Regex("""(?i)\bupi\s*[:\-]\s*(\d{9,18})""")
    private const val PARTY_END = """(?=\s+(?:on|via|ref|upi|using|avl|bal|from)\b|\s*[(,;]|\.\s|\.$|$)"""
    private val TO_PARTY = Regex("""(?i)\b(?:to|at|towards)\s+(?:vpa\s+)?([A-Za-z0-9@._& -]{2,40}?)$PARTY_END""")
    private val FROM_PARTY = Regex("""(?i)\bfrom\s+(?:vpa\s+)?([A-Za-z0-9@._& -]{2,40}?)$PARTY_END""")
    // GPay style: "Rahul paid you ₹200"
    private val PAID_YOU = Regex("""(?i)^\s*(?:[^.]{0,30}\.\s*)?([A-Za-z][A-Za-z0-9 ._&-]{1,40}?)\s+(?:paid|sent)\s+you\b""")

    fun parse(raw: String): ParsedTxn? {
        val text = raw.replace('\n', ' ').replace(Regex("\\s+"), " ").trim()
        if (text.length < 8 || SKIP.containsMatchIn(text)) return null

        val amounts = AMOUNT.findAll(text).toList()
        if (amounts.isEmpty()) return null
        val balKey = BAL_KEY.find(text)

        val txnAmt = (if (balKey != null) amounts.firstOrNull { it.range.first < balKey.range.first } else amounts.first())
            ?: return null
        val amountPaise = Money.parseToPaise(txnAmt.groupValues[1]) ?: return null
        if (amountPaise <= 0) return null

        val balancePaise = balKey?.let { k ->
            amounts.firstOrNull { it.range.first > k.range.last }?.let { Money.parseToPaise(it.groupValues[1]) }
        }

        val paidYou = PAID_YOU.find(text)
        val d = DEBIT.find(text)?.range?.first
        val c = CREDIT.find(text)?.range?.first
        val isCredit = when {
            paidYou != null -> true
            d == null && c == null -> return null
            d == null -> true
            c == null -> false
            else -> c < d
        }

        val party = if (isCredit) {
            paidYou?.groupValues?.get(1) ?: FROM_PARTY.find(text)?.groupValues?.get(1)
        } else {
            TO_PARTY.find(text)?.groupValues?.get(1)
        }?.trim()?.takeIf { it.isNotEmpty() }

        val ref = REF1.find(text)?.groupValues?.get(1) ?: REF2.find(text)?.groupValues?.get(1)
        val last4 = ACCT.find(text)?.groupValues?.get(1)

        return ParsedTxn(amountPaise, isCredit, last4, party, ref, balancePaise)
    }
}
