package com.splitbill.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.splitbill.app.data.local.converters.Converters
import com.splitbill.app.data.local.dao.ExpenseDao
import com.splitbill.app.data.local.dao.GroupDao
import com.splitbill.app.data.local.dao.ReceiptDao
import com.splitbill.app.data.local.entities.ExpenseEntity
import com.splitbill.app.data.local.entities.GroupEntity
import com.splitbill.app.data.local.entities.ReceiptEntity

@Database(
    entities = [ExpenseEntity::class, GroupEntity::class, ReceiptEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun groupDao(): GroupDao
    abstract fun receiptDao(): ReceiptDao
}

