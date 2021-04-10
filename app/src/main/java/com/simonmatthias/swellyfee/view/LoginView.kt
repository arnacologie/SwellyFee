package com.simonmatthias.swellyfee.view

import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable

interface LoginView {
    fun render(userWrapper: FirebaseUserWrapper)
    fun signInIntent() : Observable<MinimalUserInfo>
}