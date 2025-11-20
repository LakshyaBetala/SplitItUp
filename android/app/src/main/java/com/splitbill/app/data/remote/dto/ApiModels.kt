package com.splitbill.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AuthRequest(
    val email: String? = null,
    val phone: String? = null,
    val name: String? = null
)

data class UserResponse(
    val id: String,
    val email: String?,
    val phone: String?,
    val name: String?,
    @SerializedName("created_at") val createdAt: String
)

data class ReceiptUploadResponse(
    @SerializedName("receipt_id") val receiptId: String,
    @SerializedName("total_amount") val totalAmount: Double,
    val items: List<ReceiptItemDto>,
    @SerializedName("merchant_name") val merchantName: String?,
    val date: String?
)

data class ReceiptItemDto(
    val name: String,
    val price: Double,
    val quantity: Int = 1
)

data class SplitCreateRequest(
    @SerializedName("receipt_id") val receiptId: String? = null,
    @SerializedName("total_amount") val totalAmount: Double,
    val participants: List<String>,
    @SerializedName("split_type") val splitType: String,
    @SerializedName("custom_amounts") val customAmounts: Map<String, Double>? = null,
    val items: List<ReceiptItemDto>? = null
)

data class SplitResponse(
    @SerializedName("split_id") val splitId: String,
    @SerializedName("total_amount") val totalAmount: Double,
    @SerializedName("per_person_amount") val perPersonAmount: Map<String, Double>,
    @SerializedName("upi_deeplink") val upiDeeplink: String,
    @SerializedName("upi_message") val upiMessage: String,
    @SerializedName("created_at") val createdAt: String
)

data class GroupCreateRequest(
    val name: String,
    val description: String? = null,
    val members: List<String>
)

data class GroupResponse(
    @SerializedName("group_id") val groupId: String,
    val name: String,
    val description: String?,
    val members: List<String>,
    @SerializedName("created_at") val createdAt: String
)

data class GroupJoinResponse(
    val message: String,
    @SerializedName("group_id") val groupId: String
)

data class HistoryResponse(
    val expenses: List<ExpenseDto>,
    @SerializedName("total_count") val totalCount: Int
)

data class ExpenseDto(
    val id: String,
    @SerializedName("user_id") val userId: String,
    @SerializedName("group_id") val groupId: String?,
    @SerializedName("total_amount") val totalAmount: Double,
    val participants: List<String>,
    @SerializedName("split_type") val splitType: String,
    @SerializedName("per_person_amount") val perPersonAmount: Map<String, Double>,
    @SerializedName("created_at") val createdAt: String
)


