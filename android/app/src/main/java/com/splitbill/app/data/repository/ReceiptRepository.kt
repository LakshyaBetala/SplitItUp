package com.splitbill.app.data.repository

import com.splitbill.app.data.local.dao.ReceiptDao
import com.splitbill.app.data.local.entities.ReceiptEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReceiptRepository @Inject constructor(
    private val receiptDao: ReceiptDao
) {
    fun observeReceipts(userId: String): Flow<List<ReceiptEntity>> =
        receiptDao.getReceiptsByUser(userId)

    suspend fun getReceiptById(id: String): ReceiptEntity? =
        receiptDao.getReceiptById(id)

    suspend fun saveReceipt(receipt: ReceiptEntity) {
        receiptDao.insertReceipt(receipt)
    }

    suspend fun deleteReceipt(receipt: ReceiptEntity) {
        receiptDao.deleteReceipt(receipt)
    }
}

