package com.example.tapam_002.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tapam_002.apiservice.RetrofitClient
import com.example.tapam_002.modeldata.DashboardData
import kotlinx.coroutines.launch

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val data: DashboardData) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}
class HomeViewModel : ViewModel() {

    var uiState: HomeUiState by mutableStateOf(HomeUiState.Loading)
        private set

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            uiState = HomeUiState.Loading

            try {
                val response = RetrofitClient.apiService.getDashboard()
                uiState = if (response.success && response.data != null) {
                    HomeUiState.Success(response.data)
                } else {
                    HomeUiState.Error(response.message ?: "Gagal memuat dashboard")
                }
            } catch (e: Exception) {
                uiState = HomeUiState.Error("Error: ${e.message}")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                HomeViewModel()
            }
        }
    }
}