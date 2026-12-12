package com.jarvis.assistant.finance.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jarvis.assistant.finance.domain.Txn

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val last4: String?,
    val balancePaise: Long = 0,
    /** false = balance abhi set nahi hua, auto credit/debit se badlega nahi */
    val balanceKnown: Boolean = false,
    /** MANUAL | SMS | AUTO | UNSET */
    val balanceSource: String = "UNSET",
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "transactions", indices = [Index("refNo"), Index("timestamp")])
data class TxnEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val accountId: Long?,
    val amountPaise: Long,
    val isCredit: Boolean,
    val counterparty: String?,
    val refNo: String?,
    val category: String,
    val timestamp: Long,
    /** SMS | NOTIF | MANUAL */
    val source: String,
    val note: String? = null
) {
    fun toDomain() = Txn(id, amountPaise, isCredit, counterparty, category, timestamp, accountId)
}

/** Whitelisted payee: sirf inhi ko payment draft ban sakta hai. */
@Entity(tableName = "payees", indices = [Index(value = ["upiId"], unique = true)])
data class PayeeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val upiId: String
)

@Entity(tableName = "payment_log")
data class PaymentLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val payeeId: Long,
    val amountPaise: Long,
    val note: String,
    val createdAt: Long,
    /** INITIATED = user ne Confirm dabaya aur UPI app khuli. Asli success bank SMS se pata chalta hai. */
    val status: String = "INITIATED"
)
