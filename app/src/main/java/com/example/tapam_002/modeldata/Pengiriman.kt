package com.example.tapam_002.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pengiriman(
    @SerialName("id_pengiriman")
    val idPengiriman: Int = 0,
    
    @SerialName("id_produk")
    val idProduk: Int = 0,
    
    @SerialName("nama_produk")
    val namaProduk: String = "",
    
    @SerialName("id_pengirim")
    val idPengirim: Int = 0,
    
    @SerialName("nama_pengirim")
    val namaPengirim: String = "",
    
    @SerialName("jumlah_dikirim")
    val jumlahDikirim: Int = 0,
    
    @SerialName("tanggal_pengiriman")
    val tanggalPengiriman: String = ""
)
