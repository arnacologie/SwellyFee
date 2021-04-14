package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable

interface LoginView {
    fun render(swellyState: SwellyState)
    fun signInIntent() : Observable<MinimalUserInfo>
}