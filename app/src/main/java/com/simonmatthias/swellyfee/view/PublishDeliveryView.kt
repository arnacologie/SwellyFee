package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.DeliveryAd
import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable

interface PublishDeliveryView {
    fun render(swellyState: SwellyState)
    fun addDeliveryIntent() : Observable<DeliveryAd>
}