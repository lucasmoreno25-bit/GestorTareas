package com.example.gestortareas.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestortareas.network.RetrofitClient
import com.example.gestortareas.network.TodoDto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface ApiUiState {
    data object Idle : ApiUiState
    data object Loading : ApiUiState
    data class Success(val todos: List<TodoDto>) : ApiUiState
    data class Error(val message: String) : ApiUiState
}

class ApiViewModel : ViewModel() {

    private val _state = MutableStateFlow<ApiUiState>(ApiUiState.Idle)
    val state: StateFlow<ApiUiState> = _state.asStateFlow()

    fun loadTodos() {
        if (_state.value is ApiUiState.Loading) return   // evita peticiones simultáneas
        _state.value = ApiUiState.Loading
        viewModelScope.launch {
            _state.value = try {
                ApiUiState.Success(RetrofitClient.api.getTodos(userId = 1))
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                ApiUiState.Error("No se pudo conectar con el servidor. Comprueba tu conexión a Internet.")
            } catch (e: HttpException) {
                ApiUiState.Error("El servidor respondió con un error (código ${e.code()}).")
            } catch (e: Exception) {
                ApiUiState.Error("Ocurrió un error inesperado al leer los datos.")
            }
        }
    }
}
