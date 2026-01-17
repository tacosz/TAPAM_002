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
import com.example.tapam_002.modeldata.Produk
import com.example.tapam_002.repositori.RepositoryProduk
import kotlinx.coroutines.launch

sealed class ProdukUiState {
    object Loading : ProdukUiState()
    data class Success(val produkList: List<Produk>) : ProdukUiState()
    data class Error(val message: String) : ProdukUiState()
}
class ProdukViewModel(private val repository: RepositoryProduk) : ViewModel() {

    var uiState: ProdukUiState by mutableStateOf(ProdukUiState.Loading)
        private set

    init {
        getAllProduk()
    }

    fun getAllProduk() {
        viewModelScope.launch {
            uiState = ProdukUiState.Loading

            val response = repository.getAllProduk()
            uiState = if (response.success && response.data != null) {
                ProdukUiState.Success(response.data)
            } else {
                ProdukUiState.Error(response.message ?: "Gagal memuat data")
            }
        }
    }

    fun createProduk(nama: String, jumlah: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val response = repository.createProduk(nama, jumlah)
            if (response.success) {
                getAllProduk()
                onSuccess()
            }
        }
    }

    fun updateProduk(id: Int, nama: String, jumlah: Int, onSuccess: () -> Unit, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            val response = repository.updateProduk(id, nama, jumlah)
            if (response.success) {
                getAllProduk()
                onSuccess()
            } else {
                onError(response.message ?: "Gagal update produk")
            }
        }
    }

    fun deleteProduk(id: Int, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            val response = repository.deleteProduk(id)
            if (response.success) {
                getAllProduk()
            } else {
                onError(response.message ?: "Gagal menghapus produk")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as StockNGoApplication)
                ProdukViewModel(app.container.repositoryProduk)
            }
        }
    }
}