package com.simonmatthias.swellyfee.data

import com.google.android.gms.tasks.Task
import com.google.android.gms.tasks.Tasks
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.auth.ktx.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.ktx.toObject
import com.google.firebase.firestore.ktx.toObjects
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.*
import com.simonmatthias.swellyfee.domain.SwellyState
import io.reactivex.rxjava3.core.Observable
import timber.log.Timber

interface FirebaseInteractorInterface {
    fun isUserConnected(): Observable<SwellyState>
    fun createUser(swellyUser: SwellyUser): Observable<SwellyState>
    fun updateProfile(swellyUser: SwellyState): Observable<SwellyState>
    fun setupNewUser(swellyUser: SwellyState): Observable<SwellyState>
    fun addDelivery(deliveryAd: DeliveryAd): Observable<SwellyState>
    fun addShipment(shipmentAd: ShipmentAd): Observable<SwellyState>
    fun getDataListByCity(cityCountry: CityCountry): Observable<SwellyState>
    fun logOut(): Observable<SwellyState>
    fun loginUser(minimalUserInfo: MinimalUserInfo): Observable<SwellyState>
}

class FirebaseInteractorImpl : FirebaseInteractorInterface {

    private val auth: FirebaseAuth = Firebase.auth
    private val db: FirebaseFirestore = Firebase.firestore

    override fun isUserConnected(): Observable<SwellyState> {
        val user = auth.currentUser
        return if (user != null)
            Observable.just(
                SwellyState.SwellyUserState(
                    swellyUser = SwellyUser(
                        uid = user.uid,
                        name = user.displayName
                    )
                )
            )
        else
            Observable.just(SwellyState.ErrorState("Erreur: Utilisateur non connecté"))

    }

    override fun createUser(swellyUser: SwellyUser): Observable<SwellyState> {
        return Observable.create<SwellyState> { emitter ->
            auth.createUserWithEmailAndPassword(
                swellyUser.email.toString(),
                swellyUser.password.toString()
            )
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Timber.d("createUserWithEmail:success")
                        emitter.onNext(SwellyState.SwellyUserState(swellyUser.copy(uid = auth.currentUser?.uid)))
                    } else {
                        Timber.d(task.exception, "createUserWithEmail:failure")
                        emitter.onNext(SwellyState.ErrorState("Erreur lors de la création du compte"))
                    }
                }
        }
    }

    override fun updateProfile(swellyState: SwellyState): Observable<SwellyState> {
        return if (swellyState is SwellyState.SwellyUserState) {
            Observable.create<SwellyState> { emitter ->
                val profileUpdates = userProfileChangeRequest {
                    displayName = swellyState.swellyUser.name
                }
                auth.currentUser!!.updateProfile(profileUpdates)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Timber.d("User profile updated.")
                            emitter.onNext(
                                SwellyState.SwellyUserState(
                                    swellyState.swellyUser.copy(
                                        password = null
                                    )
                                )
                            )
                        } else {
                            emitter.onNext(SwellyState.ErrorState("Erreur lors de la création du compte"))
                        }
                    }

            }
        } else Observable.just(swellyState)
    }

    override fun setupNewUser(swellyState: SwellyState): Observable<SwellyState> {
        return if (swellyState is SwellyState.SwellyUserState) {
            Observable.create { emitter ->
                db.collection("users").document(swellyState.swellyUser.uid.toString())
                    .set(swellyState.swellyUser)
                emitter.onNext(swellyState)
            }
        } else Observable.just(swellyState)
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

    override fun getDataListByCity(cityCountry: CityCountry): Observable<SwellyState> {
        val deliveriesTask = db.collection("deliveries")
            .whereArrayContains("destination", cityCountry).get()
        val shipmentsTask = db.collection("shipments")
            .whereArrayContains("destination", cityCountry).get()

        return Observable.create { emitter ->
            Tasks.whenAllSuccess<Task<QuerySnapshot>>(deliveriesTask, shipmentsTask).addOnCompleteListener { tasks ->
                if (tasks.isSuccessful) {
                    emitter.onNext(
                        SwellyState.DataListState(
                            deliveriesTask.result.toObjects<DeliveryAd>(),
                            shipmentsTask.result.toObjects<ShipmentAd>()
                        )
                    )
                    Timber.d("OK ${SwellyState.DataListState(
                        deliveriesTask.result.toObjects<DeliveryAd>(),
                        shipmentsTask.result.toObjects<ShipmentAd>()
                    )}" )
                } else {
                    emitter.onNext(
                        SwellyState.ErrorState(
                            "Erreur getDataListByCity"
                        )
                    )
                }

            }
        }
    }


    override fun logOut(): Observable<SwellyState> {
        return Observable.create<SwellyState> { emitter ->
            auth.signOut().also {
                emitter.onNext(SwellyState.FinishState)
            }
        }
    }

    //TODO change addOnSuccessListener to addCompleteListener
    override fun loginUser(minimalUserInfo: MinimalUserInfo): Observable<SwellyState> {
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
                                    emitter.onNext(SwellyState.SwellyUserState(swellyUser))
                                } else emitter.onNext(SwellyState.ErrorState("Erreur loginUser"))
                            }
                    } else {
                        Timber.d("signInWithEmail:failure")
                        emitter.onNext(SwellyState.ErrorState("Erreur loginUser"))
                    }
                }
        }
    }
}

