package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import io.reactivex.rxjava3.core.Observable

interface SearchView {
    fun render(userWrapper: FirebaseUserWrapper)
    fun logOutIntent() : Observable<Unit>
}