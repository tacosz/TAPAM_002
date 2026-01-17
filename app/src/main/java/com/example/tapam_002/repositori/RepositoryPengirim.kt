package com.example.tapam_002.repositori

import com.example.tapam_002.apiservice.RetrofitClient
import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.Pengirim
import com.example.tapam_002.modeldata.PengirimRequest
import com.example.tapam_002.modeldata.SimpleResponse

interface RepositoryPengirim{
    suspend fun getAllPengirim(): ApiResponse<List<Pengirim>>
    suspend fun getPengirimById(id: Int): ApiResponse<Pengirim>
    suspend fun createPengirim(namaPengirim: String, noTelp: String): ApiResponse<Pengirim>
    suspend fun updatePengirim(id: Int, namaPengirim: String, noTelp: String): ApiResponse<SimpleResponse>
    suspend fun deletePengirim(id: Int): ApiResponse<SimpleResponse>
}

class NetworkRepositoryPengirim : RepositoryPengirim {
    private val apiService = RetrofitClient.apiService

    override suspend fun getAllPengirim(): ApiResponse<List<Pengirim>> {
        return try {
            apiService.getAllPengirim()
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun getPengirimById(id: Int): ApiResponse<Pengirim> {
        return try {
            apiService.getPengirimById(id)
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun createPengirim(namaPengirim: String, noTelp: String): ApiResponse<Pengirim> {
        return try {
            val request = PengirimRequest(namaPengirim, noTelp)
            apiService.createPengirim(request)
        }catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun updatePengirim(id: Int, namaPengirim: String, noTelp: String): ApiResponse<SimpleResponse> {
        return try {
            val request = PengirimRequest(namaPengirim, noTelp)
            apiService.updatePengirim(id, request)
        }catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }

    override suspend fun deletePengirim(id: Int): ApiResponse<SimpleResponse> {
        return try {
            apiService.deletePengirim(id)
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }
}