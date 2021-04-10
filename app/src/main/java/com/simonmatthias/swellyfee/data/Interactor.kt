package com.simonmatthias.swellyfee.data

import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable

interface Interactor {
    fun isUserConnected() : Observable<FirebaseUserWrapper>
    fun createUser(minimalUserInfo: MinimalUserInfo) : Observable<FirebaseUserWrapper>
    fun logOut() : Observable<FirebaseUserWrapper>
    fun loginUser(minimalUserInfo: MinimalUserInfo) : Observable<FirebaseUserWrapper>
}