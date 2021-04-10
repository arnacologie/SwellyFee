package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable

interface RegisterView {
    fun render(userWrapper: FirebaseUserWrapper)
    fun registerUserIntent() : Observable<MinimalUserInfo>
}