package com.simonmatthias.swellyfee.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import io.reactivex.rxjava3.core.Observable

class FirebaseInteractor : Interactor {

    private val auth: FirebaseAuth = Firebase.auth

    override fun checkUserConnection(): Observable<Boolean> {
        val currentUser = auth.currentUser
        return Observable.just(currentUser!=null)
    }

    override fun createUser(userName: String, userPassword: String): Observable<Unit> {
        TODO("Not yet implemented")
    }

    override fun loginUser(userName: String, userPassword: String): Observable<Unit> {
        TODO("Not yet implemented")
    }
}