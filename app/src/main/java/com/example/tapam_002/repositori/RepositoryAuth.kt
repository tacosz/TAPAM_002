package com.example.tapam_002.repositori

import com.example.tapam_002.apiservice.RetrofitClient
import com.example.tapam_002.modeldata.ApiResponse
import com.example.tapam_002.modeldata.LoginData
import com.example.tapam_002.modeldata.LoginRequest

interface RepositoryAuth {
    suspend fun login(username: String, password: String):
            ApiResponse<LoginData>
}

class NetworkRepositoryAuth : RepositoryAuth {
    private val apiService = RetrofitClient.apiService

    override suspend fun login(username: String, password: String):
            ApiResponse<LoginData> {
        return try {
            val request = LoginRequest(username, password)
            apiService.login(request)
        } catch (e: Exception) {
            ApiResponse(
                success = false,
                message = "Error: ${e.message}",
                data = null
            )
        }
    }
}
