package com.example.tapam_002.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pengirim(
    @SerialName("id_pengirim")
    val idPengirim: Int = 0,
    
    @SerialName("nama_pengirim")
    val namaPengirim: String = "",
    
    @SerialName("no_telp")
    val noTelp: String = "",
    
    @SerialName("created_at")
    val createdAt: String? = null,
    
    @SerialName("updated_at")
    val updatedAt: String? = null
)
