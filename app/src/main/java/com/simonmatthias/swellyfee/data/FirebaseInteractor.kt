package com.simonmatthias.swellyfee.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import io.reactivex.rxjava3.core.Observable
import timber.log.Timber

class FirebaseInteractor : Interactor {

    private val auth: FirebaseAuth = Firebase.auth

    override fun isUserConnected(): Observable<FirebaseUserWrapper> =
        Observable.just(FirebaseUserWrapper(auth.currentUser))

    override fun createUser(userName: String, userPassword: String): Observable<FirebaseUserWrapper> {
        return Observable.create { emitter ->
            auth.createUserWithEmailAndPassword(userName,userPassword)
                .addOnCompleteListener{ task ->
                if (task.isSuccessful) {
                    Timber.d("createUserWithEmail:success")
                    emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                } else {

                    // If sign in fails, display a message to the user.
                    Timber.d(task.exception, "createUserWithEmail:failure")
                    emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                   /* Toast.makeText(
                        baseContext, "Authentication failed.",
                        Toast.LENGTH_SHORT
                    ).show()*/
                }
            }

        }
    }

    override fun loginUser(userName: String, userPassword: String): Observable<Unit> {
        TODO("Not yet implemented")
    }
}