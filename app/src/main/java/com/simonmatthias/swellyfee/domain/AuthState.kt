package com.simonmatthias.swellyfee.domain

import com.simonmatthias.swellyfee.data.model.SwellyUser

sealed class AuthState{
    data class DataState(val swellyUser: SwellyUser) : AuthState()
    data class ErrorState(val message: String) : AuthState()
}
