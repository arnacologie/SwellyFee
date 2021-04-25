package com.simonmatthias.swellyfee.ui.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simonmatthias.swellyfee.data.model.SwellyUser
import com.simonmatthias.swellyfee.data.repository.AuthRepository
import com.simonmatthias.swellyfee.utils.DispatcherProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val dispatchers: DispatcherProvider
): ViewModel() {

    private val _authState = MutableStateFlow<AuthUiState>(AuthUiState.Disconnected)
    val authState: StateFlow<AuthUiState> = _authState

    init {
        viewModelScope.launch(dispatchers.io) {
            _authState.value = AuthUiState.Loading
            val swellyUser = authRepository.getCurrentUser()
            if(swellyUser!=null){
                _authState.value = AuthUiState.Connected(swellyUser)
            } else {
                _authState.value = AuthUiState.Disconnected
            }
        }
    }

    fun loginEmail(userEmail:String, userPassword:String){
        viewModelScope.launch(dispatchers.io) {
            _authState.value = AuthUiState.Loading
            authRepository.loginUserEmail(userEmail, userPassword)
                .collect { swellyUser ->
                    if(swellyUser!=null){
                        _authState.value = AuthUiState.Connected(swellyUser)
                    }else{
                        _authState.value = AuthUiState.Error("Identifiants incorrects")
                    }
                }
        }
    }

}

sealed class AuthUiState {
    object Disconnected : AuthUiState()
    object Loading : AuthUiState()
    data class Connected(val swellyUser: SwellyUser) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}