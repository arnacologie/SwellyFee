package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.domain.AuthState
import io.reactivex.rxjava3.core.Observable

interface LoginView {
    fun render(authState: AuthState)
    fun signInIntent() : Observable<MinimalUserInfo>
}