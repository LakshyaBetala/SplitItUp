package com.splitbill.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val groupId: String?,
    val receiptId: String?,
    val totalAmount: Double,
    val participants: List<String>,
    val splitType: String, // "equal", "custom", "item-wise"
    val perPersonAmount: Map<String, Double>,
    val createdAt: Date
)


