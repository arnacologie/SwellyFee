package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.data.model.SwellyUser
import com.simonmatthias.swellyfee.domain.AuthState
import io.reactivex.rxjava3.core.Observable

interface RegisterView {
    fun render(authState: AuthState)
    fun registerUserIntent() : Observable<SwellyUser>
}