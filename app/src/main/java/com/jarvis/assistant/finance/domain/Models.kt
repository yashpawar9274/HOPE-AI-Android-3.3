package com.jarvis.assistant.finance.domain

data class ParsedTxn(
    val amountPaise: Long,
    val isCredit: Boolean,
    val last4: String?,
    val counterparty: String?,
    val refNo: String?,
    val balancePaise: Long?
)

/** Pure (Android-free) transaction, report aur assistant isi pe chalte hain. */
data class Txn(
    val id: Long,
    val amountPaise: Long,
    val isCredit: Boolean,
    val counterparty: String?,
    val category: String,
    val timestamp: Long,
    val accountId: Long?
)

data class AccBal(
    val name: String,
    val last4: String?,
    val balancePaise: Long,
    val known: Boolean
)
