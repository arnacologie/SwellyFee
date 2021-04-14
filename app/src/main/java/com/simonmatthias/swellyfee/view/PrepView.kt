package com.simonmatthias.swellyfee.view

import com.google.firebase.auth.FirebaseUser
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.domain.AuthState
import io.reactivex.rxjava3.core.Observable

interface PrepView {
    fun render(authState: AuthState)
    fun isUserConnectedIntent() : Observable<Unit>
}