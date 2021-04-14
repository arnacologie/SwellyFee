package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.domain.AuthState
import io.reactivex.rxjava3.core.Observable

interface SearchView {
    fun render(authState: AuthState)
    fun logOutIntent() : Observable<Unit>
    fun getDataListByCityIntent() : Observable<CityCountry>
}