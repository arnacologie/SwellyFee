package com.simonmatthias.swellyfee.data

import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable

interface Interactor {
    fun isUserConnected() : Observable<FirebaseUserWrapper>
    fun createUser(userName:String, userPassword:String) : Observable<FirebaseUserWrapper>
    fun loginUser(userName:String, userPassword:String) : Observable<Unit>
}