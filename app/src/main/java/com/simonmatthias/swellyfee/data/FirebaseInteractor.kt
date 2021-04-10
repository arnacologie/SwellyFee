package com.simonmatthias.swellyfee.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable
import timber.log.Timber

class FirebaseInteractor : Interactor {

    private val auth: FirebaseAuth = Firebase.auth

    override fun isUserConnected(): Observable<FirebaseUserWrapper> =
        Observable.just(FirebaseUserWrapper(auth.currentUser))

    override fun createUser(minimalUserInfo: MinimalUserInfo): Observable<FirebaseUserWrapper> {
        return Observable.create { emitter ->
            auth.createUserWithEmailAndPassword(
                minimalUserInfo.userEmail,
                minimalUserInfo.userPassword
            )
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Timber.d("createUserWithEmail:success")
                        emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                    } else {
                        Timber.d(task.exception, "createUserWithEmail:failure")
                        emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                    }
                }

        }
    }

    override fun logOut(): Observable<FirebaseUserWrapper> {
        return Observable.create<Unit> { emitter ->
            emitter.onNext(auth.signOut())
        }.map<FirebaseUserWrapper> { FirebaseUserWrapper(auth.currentUser) }
    }

    override fun loginUser(minimalUserInfo: MinimalUserInfo): Observable<FirebaseUserWrapper> {
        return Observable.create{emitter ->
            auth.signInWithEmailAndPassword(minimalUserInfo.userEmail, minimalUserInfo.userPassword)
                .addOnCompleteListener{ task ->
                    if (task.isSuccessful) {
                        Timber.d("signInWithEmail:success")
                        emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                    } else {
                        Timber.d("signInWithEmail:failure")
                        emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                    }
                }
        }
    }
}