package com.simonmatthias.swellyfee.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.auth.ktx.userProfileChangeRequest
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import io.reactivex.rxjava3.core.Observable
import timber.log.Timber

interface FirebaseInteractorInterface {
    fun isUserConnected() : Observable<FirebaseUserWrapper>
    fun createUser(minimalUserInfo: MinimalUserInfo) : Observable<FirebaseUserWrapper>
    fun logOut() : Observable<FirebaseUserWrapper>
    fun loginUser(minimalUserInfo: MinimalUserInfo) : Observable<FirebaseUserWrapper>
}

class FirebaseInteractorImpl : FirebaseInteractorInterface {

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
                        val profileUpdates = userProfileChangeRequest {
                            displayName = minimalUserInfo.userName
                        }
                        auth.currentUser!!.updateProfile(profileUpdates)
                            .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    Timber.d("User profile updated.")
                                    emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                                } else {
                                    emitter.onNext(FirebaseUserWrapper(auth.currentUser))
                                }
                            }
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