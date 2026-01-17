package com.example.tapam_002.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    @SerialName("success")
    val success: Boolean,
    
    @SerialName("message")
    val message: String? = null,
    
    @SerialName("data")
    val data: T? = null
)

@Serializable
data class LoginData(
    @SerialName("username")
    val username: String,
    
    @SerialName("role")
    val role: String
)

@Serializable
data class DashboardData(
    @SerialName("total_produk")
    val totalProduk: Int,
    
    @SerialName("total_pengirim")
    val totalPengirim: Int,
    
    @SerialName("total_pengiriman")
    val totalPengiriman: Int
)

@Serializable
data class SimpleResponse(
    @SerialName("message")
    val message: String = ""
)
