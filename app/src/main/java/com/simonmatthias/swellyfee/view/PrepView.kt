package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable

interface PrepView {
    fun render(swellyState: SwellyState)
    fun isUserConnectedIntent() : Observable<Unit>
}