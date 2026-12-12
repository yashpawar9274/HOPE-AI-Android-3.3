package com.jarvis.assistant.finance.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [AccountEntity::class, TxnEntity::class, PayeeEntity::class, PaymentLogEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FinanceDb : RoomDatabase() {
    abstract fun dao(): FinanceDao

    companion object {
        @Volatile private var instance: FinanceDb? = null
        fun get(ctx: Context): FinanceDb = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(ctx.applicationContext, FinanceDb::class.java, "hope_finance.db")
                .build().also { instance = it }
        }
    }
}
