package com.example.tapam_002.repositori

import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.Pengiriman

interface RepositoryPengiriman {
    suspend fun getAllPengiriman(): ApiResponse<List<Pengiriman>>
    suspend fun getPengirimanById(id: Int): ApiResponse<Pengiriman>
    suspend fun createPengiriman(idProduk: Int, idPengirim: Int, jumlahDikirim: Int): ApiResponse<Pengiriman>
    suspend fun updatePengiriman(id: Int, idProduk: Int, idPengirim: Int, jumlahDikirim: Int): ApiResponse<Any>
    suspend fun deletePengiriman(id: Int): ApiResponse<Any>
}

