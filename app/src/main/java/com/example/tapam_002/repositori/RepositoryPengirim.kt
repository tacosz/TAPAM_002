package com.example.tapam_002.repositori

import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.Pengirim

interface RepositoryPengirim{
    suspend fun getAllPengirim(): ApiResponse<List<Pengirim>>
    suspend fun getPengirimById(id: Int): ApiResponse<Pengirim>
    suspend fun createPengirim(namaPengirim: String, noTelp: String): ApiResponse<Pengirim>
    suspend fun updatePengirim(id: Int, namaPengirim: String, noTelp: String): ApiResponse<Any>
    suspend fun deletePengirim(id: Int): ApiResponse<Any>
}

