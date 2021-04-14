package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.SwellyUser
import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable

interface RegisterView {
    fun render(swellyState: SwellyState)
    fun registerUserIntent() : Observable<SwellyUser>
}