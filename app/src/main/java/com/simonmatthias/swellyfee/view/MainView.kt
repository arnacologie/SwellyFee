package com.simonmatthias.swellyfee.view

import com.google.firebase.auth.FirebaseUser
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable

interface MainView {
    fun render(userWrapper: FirebaseUserWrapper)
    fun isUserConnectedIntent() : Observable<Unit>
}