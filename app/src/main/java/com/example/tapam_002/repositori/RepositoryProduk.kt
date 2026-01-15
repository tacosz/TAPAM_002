package com.example.tapam_002.repositori

import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.Produk

interface RepositoryProduk {
    suspend fun getAllProduk(): ApiResponse<List<Produk>>
    suspend fun getProdukById(id: Int): ApiResponse<Produk>
    suspend fun createProduk(namaProduk: String, jumlahProduk: Int): ApiResponse<Produk>
    suspend fun updateProduk(id: Int, namaProduk: String, jumlahProduk: Int): ApiResponse<Any>
    suspend fun deleteProduk(id: Int): ApiResponse<Any>
}

class NetworkRepositoryProduk : RepositoryProduk {

}