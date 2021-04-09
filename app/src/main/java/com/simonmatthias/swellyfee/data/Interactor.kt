package com.simonmatthias.swellyfee.data

import io.reactivex.rxjava3.core.Observable

interface Interactor {
    fun checkUserConnection() : Observable<Boolean>
    fun createUser(userName:String, userPassword:String) : Observable<Unit>
    fun loginUser(userName:String, userPassword:String) : Observable<Unit>
}