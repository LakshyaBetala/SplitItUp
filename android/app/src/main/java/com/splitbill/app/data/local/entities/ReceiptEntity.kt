package com.splitbill.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "receipts")
data class ReceiptEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val totalAmount: Double,
    val items: List<ReceiptItem>,
    val merchantName: String?,
    val imagePath: String?,
    val createdAt: Date
)

data class ReceiptItem(
    val name: String,
    val price: Double,
    val quantity: Int = 1
)


