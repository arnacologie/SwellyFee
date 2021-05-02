package com.simonmatthias.swellyfee.ui.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simonmatthias.swellyfee.data.model.SwellyUser
import com.simonmatthias.swellyfee.data.repository.AuthRepository
import com.simonmatthias.swellyfee.data.repository.PlacesRepository
import com.simonmatthias.swellyfee.utils.DispatcherProvider
import com.simonmatthias.swellyfee.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val placesRepository: PlacesRepository,
    private val dispatchers: DispatcherProvider,
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthUiState>(AuthUiState.Disconnected)
    val authState: StateFlow<AuthUiState> = _authState

    private val _predictions = MutableStateFlow<List<String>>(listOf())
    val predictions: StateFlow<List<String>> = _predictions

    init {
        viewModelScope.launch {
            _authState.value = AuthUiState.Loading
            val swellyUser = authRepository.getCurrentUser()
            if (swellyUser != null) {
                _authState.value = AuthUiState.Connected(swellyUser)
            } else {
                _authState.value = AuthUiState.Disconnected
            }
        }
    }

    fun getPredictions(query: String) = viewModelScope.launch(dispatchers.io) {
        when (val result = placesRepository.getPredictions(query)) {
            is Resource.Success -> {
                _predictions.value =
                    result.data.map { it.getFullText(null).toString() }.toMutableList()
            }
            is Resource.Error -> Timber.d("Error")
        }

    }

    fun loginEmail(userEmail: String, userPassword: String) {
        viewModelScope.launch(dispatchers.io) {
            _authState.value = AuthUiState.Loading
            val swellyUser = authRepository.loginUserEmail(userEmail, userPassword)
            if (swellyUser != null) {
                _authState.value = AuthUiState.Connected(swellyUser)
            } else {
                _authState.value = AuthUiState.Error("Identifiants incorrects")
            }
        }
    }

    fun logOut() =
        viewModelScope.launch {
            authRepository.logOut()
            _authState.value = AuthUiState.Disconnected
        }


    sealed class AuthUiState {
        object Disconnected : AuthUiState()
        object Loading : AuthUiState()
        data class Connected(val swellyUser: SwellyUser) : AuthUiState()
        data class Error(val message: String) : AuthUiState()
    }

}

