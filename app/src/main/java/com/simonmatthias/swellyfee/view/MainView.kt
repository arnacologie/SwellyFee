package com.simonmatthias.swellyfee.view

import io.reactivex.rxjava3.core.Observable

interface MainView {
    fun checkUserConnectionIntent() : Observable<Unit>
}