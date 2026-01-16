package com.example.tapam_002.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tapam_002.StockNGoApplication
import com.example.tapam_002.modeldata.Pengiriman
import com.example.tapam_002.repositori.RepositoryPengiriman
import kotlinx.coroutines.launch

sealed class PengirimanUiState {
    object Loading : PengirimanUiState()
    data class Success(val pengirimanList: List<Pengiriman>) : PengirimanUiState()
    data class Error(val message: String) : PengirimanUiState()
}

class PengirimanViewModel(private val repository: RepositoryPengiriman) : ViewModel() {
    
    var uiState: PengirimanUiState by mutableStateOf(PengirimanUiState.Loading)
        private set
    
    init {
        getAllPengiriman()
    }
    
    fun getAllPengiriman() {
        viewModelScope.launch {
            uiState = PengirimanUiState.Loading
            
            val response = repository.getAllPengiriman()
            uiState = if (response.success && response.data != null) {
                PengirimanUiState.Success(response.data)
            } else {
                PengirimanUiState.Error(response.message ?: "Gagal memuat data")
            }
        }
    }
    
    fun getPengirimanById(id: Int, onSuccess: (Pengiriman) -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val response = repository.getPengirimanById(id)
            if (response.success && response.data != null) {
                onSuccess(response.data)
            } else {
                onError(response.message ?: "Gagal memuat detail pengiriman")
            }
        }
    }
    
    fun createPengiriman(
        idProduk: Int, 
        idPengirim: Int, 
        jumlahDikirim: Int, 
        onSuccess: () -> Unit,
        onError: (String) -> Unit = {}
    ) {
        viewModelScope.launch {
            val response = repository.createPengiriman(idProduk, idPengirim, jumlahDikirim)
            if (response.success) {
                getAllPengiriman()
                onSuccess()
            } else {
                onError(response.message ?: "Gagal membuat pengiriman")
            }
        }
    }
    
    fun updatePengiriman(
        id: Int,
        idProduk: Int, 
        idPengirim: Int, 
        jumlahDikirim: Int, 
        onSuccess: () -> Unit,
        onError: (String) -> Unit = {}
    ) {
        viewModelScope.launch {
            val response = repository.updatePengiriman(id, idProduk, idPengirim, jumlahDikirim)
            if (response.success) {
                getAllPengiriman()
                onSuccess()
            } else {
                onError(response.message ?: "Gagal update pengiriman")
            }
        }
    }
    
    fun deletePengiriman(id: Int, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            val response = repository.deletePengiriman(id)
            if (response.success) {
                getAllPengiriman()
            } else {
                onError(response.message ?: "Gagal menghapus pengiriman")
            }
        }
    }
    
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as StockNGoApplication)
                PengirimanViewModel(app.container.repositoryPengiriman)
            }
        }
    }
}
