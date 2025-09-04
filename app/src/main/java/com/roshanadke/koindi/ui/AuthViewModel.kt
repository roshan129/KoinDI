package com.roshanadke.koindi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.roshanadke.koindi.domain.use_cases.GetUserNameUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update

class AuthViewModel(
    private val getUserNameUseCase: GetUserNameUseCase,
    private val getAddressUseCase: GetUserNameUseCase,
) : ViewModel() {


    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    fun getUserName() = getUserNameUseCase()
        .onStart {
            _uiState.update { UiState(isLoading = true) }

        }.onEach { result ->
            _uiState.update { UiState(name = result) }

        }.catch {msg->
            _uiState.update { UiState(error = msg.toString() ?: "Unknown Error") }
        }.launchIn(viewModelScope)

    fun getAddress() = getAddressUseCase()
        .onStart {
            _uiState.update { UiState(isLoading = true) }
        }.onEach { result ->
            _uiState.update { UiState(address = result) }
        }.catch { msg ->
            _uiState.update { UiState(error = msg.toString() ?: "Unknown Error") }
        }.launchIn(viewModelScope)
}

data class UiState(
    val name: String = "",
    val address: String = "",
    val isLoading: Boolean = false,
    val error: String = ""
)