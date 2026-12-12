package com.jarvis.assistant.finance.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FinanceDao {
    // accounts
    @Insert suspend fun insertAccount(a: AccountEntity): Long
    @Update suspend fun updateAccount(a: AccountEntity)
    @Query("SELECT * FROM accounts ORDER BY id") fun accounts(): Flow<List<AccountEntity>>
    @Query("SELECT * FROM accounts ORDER BY id") suspend fun accountsNow(): List<AccountEntity>
    @Query("SELECT * FROM accounts WHERE id = :id") suspend fun accountById(id: Long): AccountEntity?
    @Query("SELECT * FROM accounts WHERE last4 = :l LIMIT 1") suspend fun accountByLast4(l: String): AccountEntity?
    /** Kuch banks 3 digit bhejte hain (XX123) jabki account 4 digit (1234) hota hai. */
    @Query("SELECT * FROM accounts WHERE last4 LIKE '%' || :suffix LIMIT 1")
    suspend fun accountByLast4Suffix(suffix: String): AccountEntity?

    // transactions
    @Insert suspend fun insertTxn(t: TxnEntity): Long
    @Query("SELECT COUNT(*) FROM transactions WHERE refNo = :ref") suspend fun countByRef(ref: String): Int
    @Query(
        "SELECT COUNT(*) FROM transactions WHERE amountPaise = :amt AND isCredit = :credit " +
            "AND timestamp BETWEEN :from AND :to AND source != :source"
    )
    suspend fun countOtherSourceInWindow(amt: Long, credit: Boolean, from: Long, to: Long, source: String): Int
    @Query("SELECT COUNT(*) FROM transactions WHERE counterparty = :party COLLATE NOCASE")
    suspend fun countByCounterparty(party: String): Int
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC LIMIT :n") fun recent(n: Int): Flow<List<TxnEntity>>
    @Query("SELECT * FROM transactions WHERE timestamp >= :from ORDER BY timestamp DESC")
    suspend fun since(from: Long): List<TxnEntity>

    // payees
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertPayee(p: PayeeEntity): Long
    @Delete suspend fun deletePayee(p: PayeeEntity)
    @Query("SELECT * FROM payees ORDER BY name") fun payees(): Flow<List<PayeeEntity>>
    @Query("SELECT * FROM payees WHERE id = :id") suspend fun payeeById(id: Long): PayeeEntity?

    // payment log
    @Insert suspend fun insertPaymentLog(l: PaymentLogEntity): Long
    @Query("SELECT COALESCE(SUM(amountPaise), 0) FROM payment_log WHERE createdAt >= :from AND status = 'INITIATED'")
    suspend fun initiatedSince(from: Long): Long
}
