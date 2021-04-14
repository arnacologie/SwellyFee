package com.simonmatthias.swellyfee.domain

import com.simonmatthias.swellyfee.data.model.DeliveryAd
import com.simonmatthias.swellyfee.data.model.ShipmentAd
import com.simonmatthias.swellyfee.data.model.SwellyUser

sealed class SwellyState {
    object LoadingState : SwellyState()
    data class DataListState(val deliveries: List<DeliveryAd>, val shipments: List<ShipmentAd>) :
        SwellyState()
    data class SwellyUserState(val swellyUser: SwellyUser) : SwellyState()
    data class ErrorState(val message: String) : SwellyState()
    object FinishState : SwellyState()
}
