package com.simonmatthias.swellyfee.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.auth.ktx.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.ktx.toObject
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.*
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable
import timber.log.Timber

interface FirebaseInteractorInterface {
    fun isUserConnected(): Observable<AuthState>
    fun createUser(swellyUser: SwellyUser): Observable<AuthState>
    fun updateProfile(authState: AuthState): Observable<AuthState>
    fun setupNewUser(authState: AuthState): Observable<AuthState>
    fun addDelivery(deliveryAd: DeliveryAd): Observable<SwellyState>
    fun addShipment(shipmentAd: ShipmentAd): Observable<SwellyState>
    //fun getDataListByCity(cityCountry: CityCountry): Observable<SwellyState>
    fun logOut(): Observable<AuthState>
    fun loginUser(minimalUserInfo: MinimalUserInfo): Observable<AuthState>
}

class FirebaseInteractorImpl : FirebaseInteractorInterface {

    private val auth: FirebaseAuth = Firebase.auth
    private val db: FirebaseFirestore = Firebase.firestore

    override fun isUserConnected(): Observable<AuthState> {
        val user = auth.currentUser
        return if (user != null)
            Observable.just(
                AuthState.DataState(
                    swellyUser = SwellyUser(
                        uid = user.uid,
                        name = user.displayName
                    )
                )
            )
        else
            Observable.just(AuthState.ErrorState("Erreur: Utilisateur non connecté"))

    }

    override fun createUser(swellyUser: SwellyUser): Observable<AuthState> {
        return Observable.create<AuthState> { emitter ->
            auth.createUserWithEmailAndPassword(
                swellyUser.email.toString(),
                swellyUser.password.toString()
            )
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Timber.d("createUserWithEmail:success")
                        emitter.onNext(AuthState.DataState(swellyUser.copy(uid = auth.currentUser?.uid)))
                    } else {
                        Timber.d(task.exception, "createUserWithEmail:failure")
                        emitter.onNext(AuthState.ErrorState("Erreur lors de la création du compte"))
                    }
                }
        }
    }

    override fun updateProfile(authState: AuthState): Observable<AuthState> {
        return if (authState is AuthState.DataState) {
            Observable.create<AuthState> { emitter ->
                val profileUpdates = userProfileChangeRequest {
                    displayName = authState.swellyUser.name
                }
                auth.currentUser!!.updateProfile(profileUpdates)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Timber.d("User profile updated.")
                            emitter.onNext(AuthState.DataState(authState.swellyUser.copy(password = null)))
                        } else {
                            emitter.onNext(AuthState.ErrorState("Erreur lors de la création du compte"))
                        }
                    }

            }
        } else Observable.just(authState)
    }

    override fun setupNewUser(authState: AuthState): Observable<AuthState> {
        return if (authState is AuthState.DataState) {
            Observable.create { emitter ->
                db.collection("users").document(authState.swellyUser.uid.toString())
                    .set(authState.swellyUser)
                emitter.onNext(authState)
            }
        } else Observable.just(authState)
    }

    override fun addDelivery(deliveryAd: DeliveryAd): Observable<SwellyState> {
        return Observable.create { emitter ->
            val newDocRef = db.collection("deliveries").document()
            newDocRef.set(
                deliveryAd.copy(
                    id = newDocRef.id,
                    authorId = auth.currentUser?.uid,
                    authorName = auth.currentUser?.displayName
                )
            ).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    emitter.onNext(SwellyState.FinishState)
                } else {
                    emitter.onNext(SwellyState.ErrorState("Erreur addDelivery"))
                }
            }
        }
    }

    override fun addShipment(shipmentAd: ShipmentAd): Observable<SwellyState> {
        return Observable.create { emitter ->
            val newDocRef = db.collection("shipments").document()
            newDocRef.set(
                shipmentAd.copy(
                    id = newDocRef.id,
                    authorId = auth.currentUser?.uid,
                    authorName = auth.currentUser?.displayName
                )
            ).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    emitter.onNext(SwellyState.FinishState)
                } else {
                    emitter.onNext(SwellyState.ErrorState("Erreur addDelivery"))
                }
            }
        }
    }


    override fun logOut(): Observable<AuthState> {
        return Observable.create<AuthState> { emitter ->
            auth.signOut().also {
                emitter.onNext(AuthState.ErrorState("Vous êtes déconnecté!"))
            }
        }
    }

    //TODO change addOnSuccessListener to addCompleteListener
    override fun loginUser(minimalUserInfo: MinimalUserInfo): Observable<AuthState> {
        return Observable.create { emitter ->
            auth.signInWithEmailAndPassword(minimalUserInfo.userEmail, minimalUserInfo.userPassword)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Timber.d("signInWithEmail:success")
                        db.collection("users").document(auth?.currentUser?.uid.toString())
                            .get().addOnSuccessListener { documentSnapshot ->
                                val swellyUser = documentSnapshot.toObject<SwellyUser>()
                                if (swellyUser != null) {
                                    Timber.d("SwellyUser: $swellyUser")
                                    emitter.onNext(AuthState.DataState(swellyUser))
                                } else emitter.onNext(AuthState.ErrorState("Erreur loginUser"))
                            }
                    } else {
                        Timber.d("signInWithEmail:failure")
                        emitter.onNext(AuthState.ErrorState("Erreur loginUser"))
                    }
                }
        }
    }
}

