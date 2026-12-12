package com.jarvis.assistant.finance.data

import com.jarvis.assistant.finance.domain.Categorizer
import com.jarvis.assistant.finance.domain.ParsedTxn
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Saara paisa-hisaab yahin se. Mutex isliye ki SMS aur UPI notification
 * ek saath aayein to double entry na ho.
 */
class FinanceRepository(private val dao: FinanceDao) {
    private val mutex = Mutex()

    data class IngestResult(
        val duplicate: Boolean,
        val txn: TxnEntity?,
        val account: AccountEntity?,
        val isNewParty: Boolean
    )

    suspend fun ingest(p: ParsedTxn, source: String, ts: Long): IngestResult = mutex.withLock {
        var acct: AccountEntity? = null
        val last4 = p.last4
        if (last4 != null) {
            acct = dao.accountByLast4(last4) ?: dao.accountByLast4Suffix(last4)
            if (acct == null) {
                val bal = p.balancePaise
                val id = dao.insertAccount(
                    AccountEntity(
                        name = "A/c XX$last4",
                        last4 = last4,
                        balancePaise = bal ?: 0L,
                        balanceKnown = bal != null,
                        balanceSource = if (bal != null) "SMS" else "UNSET",
                        lastUpdated = ts
                    )
                )
                acct = dao.accountById(id)
            }
        }

        // Bank ne jo "Avl Bal" bheja wahi sachchai hai: absolute sync.
        val statedBal = p.balancePaise
        if (acct != null && statedBal != null) {
            acct = acct.copy(balancePaise = statedBal, balanceKnown = true, balanceSource = "SMS", lastUpdated = ts)
            dao.updateAccount(acct)
        }

        val ref = p.refNo
        val dupRef = ref != null && dao.countByRef(ref) > 0
        val dupWindow = dao.countOtherSourceInWindow(p.amountPaise, p.isCredit, ts - WINDOW_MS, ts + WINDOW_MS, source) > 0
        if (dupRef || dupWindow) return@withLock IngestResult(true, null, acct, false)

        val party = p.counterparty
        val newParty = party != null && dao.countByCounterparty(party) == 0
        val txn = TxnEntity(
            accountId = acct?.id,
            amountPaise = p.amountPaise,
            isCredit = p.isCredit,
            counterparty = party,
            refNo = ref,
            category = Categorizer.categorize(party, p.isCredit),
            timestamp = ts,
            source = source
        )
        val id = dao.insertTxn(txn)

        // Message mein balance nahi tha to credit/debit se khud adjust (sirf jab starting balance pata ho).
        if (acct != null && statedBal == null && acct.balanceKnown) {
            val delta = if (p.isCredit) p.amountPaise else -p.amountPaise
            acct = acct.copy(balancePaise = acct.balancePaise + delta, balanceSource = "AUTO", lastUpdated = ts)
            dao.updateAccount(acct)
        }
        IngestResult(false, txn.copy(id = id), acct, newParty)
    }

    suspend fun addManual(
        accountId: Long?, amountPaise: Long, isCredit: Boolean, note: String, party: String?, ts: Long
    ) = mutex.withLock {
        dao.insertTxn(
            TxnEntity(
                accountId = accountId, amountPaise = amountPaise, isCredit = isCredit,
                counterparty = party, refNo = null,
                category = Categorizer.categorize(party ?: note, isCredit),
                timestamp = ts, source = "MANUAL", note = note
            )
        )
        val a = accountId?.let { dao.accountById(it) }
        if (a != null && a.balanceKnown) {
            val delta = if (isCredit) amountPaise else -amountPaise
            dao.updateAccount(a.copy(balancePaise = a.balancePaise + delta, balanceSource = "AUTO", lastUpdated = ts))
        }
    }

    suspend fun createAccount(name: String, last4: String?, openingPaise: Long) = mutex.withLock {
        dao.insertAccount(
            AccountEntity(
                name = name, last4 = last4?.takeIf { it.isNotBlank() }, balancePaise = openingPaise,
                balanceKnown = true, balanceSource = "MANUAL"
            )
        )
    }

    suspend fun setBalance(accountId: Long, paise: Long) = mutex.withLock {
        val a = dao.accountById(accountId) ?: return@withLock
        dao.updateAccount(
            a.copy(balancePaise = paise, balanceKnown = true, balanceSource = "MANUAL", lastUpdated = System.currentTimeMillis())
        )
    }

    companion object { const val WINDOW_MS = 3 * 60 * 1000L }
}
