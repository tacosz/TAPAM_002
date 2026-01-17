package com.example.tapam_002.repositori

import com.example.tapam_002.apiservice.RetrofitClient
import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.Produk
import com.example.tapam_002.modeldata.ProdukRequest
import com.example.tapam_002.modeldata.SimpleResponse

interface RepositoryProduk {
    suspend fun getAllProduk(): ApiResponse<List<Produk>>
    suspend fun getProdukById(id: Int): ApiResponse<Produk>
    suspend fun createProduk(namaProduk: String, jumlahProduk: Int): ApiResponse<Produk>
    suspend fun updateProduk(id: Int, namaProduk: String, jumlahProduk: Int): ApiResponse<SimpleResponse>
    suspend fun deleteProduk(id: Int): ApiResponse<SimpleResponse>
}

class NetworkRepositoryProduk : RepositoryProduk {
    private val apiService = RetrofitClient.apiService

    override suspend fun getAllProduk(): ApiResponse<List<Produk>> {
        return try {
            apiService.getAllProduk()
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun getProdukById(id: Int): ApiResponse<Produk> {
        return try {
            apiService.getProdukById(id)
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun createProduk(namaProduk: String, jumlahProduk: Int): ApiResponse<Produk> {
        return try {
            val request = ProdukRequest(namaProduk, jumlahProduk)
            apiService.createProduk(request)
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun updateProduk(id: Int, namaProduk: String, jumlahProduk: Int): ApiResponse<SimpleResponse> {
        return try {
            val request = ProdukRequest(namaProduk, jumlahProduk)
            apiService.updateProduk(id, request)
        }catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun deleteProduk(id: Int): ApiResponse<SimpleResponse> {
        return try {
            apiService.deleteProduk(id)
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }
}


