package com.splitbill.app.data.remote.api

import com.splitbill.app.data.remote.dto.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface SplitBillApi {
    @POST("/auth")
    suspend fun authenticate(@Body request: AuthRequest): Response<UserResponse>

    @GET("/auth/me")
    suspend fun getCurrentUser(@Header("Authorization") token: String): Response<UserResponse>

    @Multipart
    @POST("/upload-receipt")
    suspend fun uploadReceipt(
        @Header("Authorization") token: String,
        @Part file: MultipartBody.Part
    ): Response<ReceiptUploadResponse>

    @POST("/create-split")
    suspend fun createSplit(
        @Header("Authorization") token: String,
        @Body request: SplitCreateRequest
    ): Response<SplitResponse>

    @POST("/group")
    suspend fun createGroup(
        @Header("Authorization") token: String,
        @Body request: GroupCreateRequest
    ): Response<GroupResponse>

    @GET("/group")
    suspend fun getGroups(@Header("Authorization") token: String): Response<List<GroupResponse>>

    @GET("/group/{group_id}")
    suspend fun getGroup(
        @Header("Authorization") token: String,
        @Path("group_id") groupId: String
    ): Response<GroupResponse>

    @POST("/group/{group_id}/join")
    suspend fun joinGroup(
        @Header("Authorization") token: String,
        @Path("group_id") groupId: String
    ): Response<GroupJoinResponse>

    @GET("/history")
    suspend fun getHistory(
        @Header("Authorization") token: String,
        @Query("group_id") groupId: String? = null,
        @Query("limit") limit: Int = 50,
        @Query("offset") offset: Int = 0
    ): Response<HistoryResponse>
}


