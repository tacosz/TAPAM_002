package com.example.tapam_002.repositori

import com.example.tapam_002.apiservice.RetrofitClient
import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.Pengiriman
import com.example.tapam_002.modeldata.PengirimanRequest
import com.example.tapam_002.modeldata.SimpleResponse

interface RepositoryPengiriman {
    suspend fun getAllPengiriman(): ApiResponse<List<Pengiriman>>
    suspend fun getPengirimanById(id: Int): ApiResponse<Pengiriman>
    suspend fun createPengiriman(idProduk: Int, idPengirim: Int, jumlahDikirim: Int): ApiResponse<SimpleResponse>
    suspend fun updatePengiriman(id: Int, idProduk: Int, idPengirim: Int, jumlahDikirim: Int): ApiResponse<SimpleResponse>
    suspend fun deletePengiriman(id: Int): ApiResponse<SimpleResponse>
}

class NetworkRepositoryPengiriman : RepositoryPengiriman {
    private val apiService = RetrofitClient.apiService

    override suspend fun getAllPengiriman(): ApiResponse<List<Pengiriman>> {
        return try {
            apiService.getAllPengiriman()
        } catch (e: Exception) {
            ApiResponse(success = false, message = "Error: ${e.message}", data = null)
        }
    }

    override suspend fun getPengirimanById(id: Int): ApiResponse<Pengiriman> {
        return try {
            apiService.getPengirimanById(id)
        } catch (e: Exception) {
            ApiResponse(success = false, message = "Error: ${e.message}", data = null)
        }
    }

    override suspend fun createPengiriman(
        idProduk: Int,
        idPengirim: Int,
        jumlahDikirim: Int
    ): ApiResponse<SimpleResponse> {
        return try {
            val request = PengirimanRequest(idProduk, idPengirim, jumlahDikirim)
            apiService.createPengiriman(request)
        }catch (e: Exception) {
            ApiResponse(success = false, message = "Error: ${e.message}", data = null)
        }
    }

    override suspend fun updatePengiriman(
        id: Int,
        idProduk: Int,
        idPengirim: Int,
        jumlahDikirim: Int
    ): ApiResponse<SimpleResponse> {
        return try {
            val request = PengirimanRequest(idProduk, idPengirim, jumlahDikirim)
            apiService.updatePengiriman(id, request)
        } catch (e: Exception) {
            ApiResponse(success = false, message = "Error: ${e.message}", data = null)
        }
    }

    override suspend fun deletePengiriman(id: Int): ApiResponse<SimpleResponse> {
        return try {
            apiService.deletePengiriman(id)
        } catch (e: Exception) {
            ApiResponse(success = false, message = "Error: ${e.message}", data = null)
        }
    }
}