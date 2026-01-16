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
import com.example.tapam_002.modeldata.Pengirim
import com.example.tapam_002.repositori.RepositoryPengirim
import kotlinx.coroutines.launch

sealed class PengirimUiState {
    object Loading : PengirimUiState()
    data class Success(val pengirimList: List<Pengirim>) : PengirimUiState()
    data class Error(val message: String) : PengirimUiState()
}
class PengirimViewModel(private val repository: RepositoryPengirim) : ViewModel() {

    var uiState: PengirimUiState by mutableStateOf(PengirimUiState.Loading)
        private set

    init {
        getAllPengirim()
    }

    fun getAllPengirim() {
        viewModelScope.launch {
            uiState = PengirimUiState.Loading

            val response = repository.getAllPengirim()
            uiState = if (response.success && response.data != null) {
                PengirimUiState.Success(response.data)
            } else {
                PengirimUiState.Error(response.message ?: "Gagal memuat data")
            }
        }
    }

    fun createPengirim(nama: String, noTelp: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val response = repository.createPengirim(nama, noTelp)
            if (response.success) {
                getAllPengirim()
                onSuccess()
            }
        }
    }

    fun updatePengirim(id: Int, nama: String, noTelp: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val response = repository.updatePengirim(id, nama, noTelp)
            if (response.success) {
                getAllPengirim()
                onSuccess()
            }
        }
    }

    fun deletePengirim(id: Int) {
        viewModelScope.launch {
            repository.deletePengirim(id)
            getAllPengirim()
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as StockNGoApplication)
                PengirimViewModel(app.container.repositoryPengirim)
            }
        }
    }
}