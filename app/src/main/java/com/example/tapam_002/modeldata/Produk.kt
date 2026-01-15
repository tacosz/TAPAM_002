package com.example.tapam_002.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Produk(
    @SerialName("id_produk")
    val idProduk: Int = 0,
    
    @SerialName("nama_produk")
    val namaProduk: String = "",
    
    @SerialName("jumlah_produk")
    val jumlahProduk: Int = 0,
    
    @SerialName("created_at")
    val createdAt: String? = null,
    
    @SerialName("updated_at")
    val updatedAt: String? = null
)
