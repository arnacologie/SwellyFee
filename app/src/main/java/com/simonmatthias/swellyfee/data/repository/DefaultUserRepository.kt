package com.simonmatthias.swellyfee.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.auth.User
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.SwellyUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await

interface UserRepository {

    fun createUserDocument(swellyUser: SwellyUser) : Flow<Unit>
}

class DefaultUserRepository : UserRepository {

    private val db: FirebaseFirestore = Firebase.firestore

    override fun createUserDocument(swellyUser: SwellyUser) : Flow<Unit> = flow {
        db.collection("users").document(swellyUser.uid)
            .set(swellyUser).await()
        emit(Unit)
    }

    suspend fun test (swellyUser: SwellyUser) {
        db.collection("users").document(swellyUser.uid)
            .set(swellyUser).await()
    }
}