package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable

interface SearchView {
    fun render(swellyState: SwellyState)
    fun logOutIntent() : Observable<Unit>
    fun getDataListByCityIntent() : Observable<CityCountry>
}