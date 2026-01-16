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
import com.example.tapam_002.repositori.RepositoryAuth
import kotlinx.coroutines.launch

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val username: String) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}
class LoginViewModel(private val repository: RepositoryAuth) : ViewModel() {

    var uiState: LoginUiState by mutableStateOf(LoginUiState.Idle)
        private set

    var username by mutableStateOf("")
    var password by mutableStateOf("")

    fun login() {
        viewModelScope.launch {
            uiState = LoginUiState.Loading

            val response = repository.login(username, password)
            uiState = if (response.success && response.data != null) {
                LoginUiState.Success(response.data.username)
            } else {
                LoginUiState.Error(response.message ?: "Login gagal")
            }
        }
    }

    fun resetState() {
        uiState = LoginUiState.Idle
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as StockNGoApplication)
                LoginViewModel(application.container.repositoryAuth)
            }
        }
    }
}