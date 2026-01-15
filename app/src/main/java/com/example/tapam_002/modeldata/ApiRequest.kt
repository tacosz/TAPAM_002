package com.example.tapam_002.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class LoginRequest(
    @SerialName("username")
    val username: String,
    
    @SerialName("password")
    val password: String
)

@Serializable
data class ProdukRequest(
    @SerialName("nama_produk")
    val namaProduk: String,
    
    @SerialName("jumlah_produk")
    val jumlahProduk: Int
)

@Serializable
data class PengirimRequest(
    @SerialName("nama_pengirim")
    val namaPengirim: String,
    
    @SerialName("no_telp")
    val noTelp: String
)

@Serializable
data class PengirimanRequest(
    @SerialName("id_produk")
    val idProduk: Int,
    
    @SerialName("id_pengirim")
    val idPengirim: Int,
    
    @SerialName("jumlah_dikirim")
    val jumlahDikirim: Int
)

