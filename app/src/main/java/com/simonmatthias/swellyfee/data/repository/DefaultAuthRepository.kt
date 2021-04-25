package com.simonmatthias.swellyfee.data.repository

import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.simonmatthias.swellyfee.data.model.SwellyUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject


interface AuthRepository {
    fun getCurrentUser(): SwellyUser?
    fun createUser(userEmail: String, userPassword: String): Flow<AuthResult?>
    fun loginUserEmail(userEmail: String, userPassword: String): Flow<SwellyUser?>
    fun logOut(): Flow<Unit>
}

class DefaultAuthRepository @Inject constructor(
    private val userRepository: UserRepository,
) : AuthRepository {

    private val firebaseAuth: FirebaseAuth = Firebase.auth

    override fun getCurrentUser(): SwellyUser? {
        val user = firebaseAuth.currentUser
        if (user != null) {
            return SwellyUser(user.uid, user.displayName, user.photoUrl)
        }
        return null
    }

    override fun createUser(userEmail: String, userPassword: String): Flow<AuthResult?> = flow {
        try {
            val authResult = firebaseAuth.createUserWithEmailAndPassword(
                userEmail,
                userPassword
            ).await()
            val firebaseUser = getCurrentUser()
            if (firebaseUser != null) {
                val swellyUser =
                    SwellyUser(firebaseUser.uid, firebaseUser.name, firebaseUser.photoUrl)
                userRepository.createUserDocument(swellyUser).collect()
            }
            emit(authResult)
        } catch (e: Exception) {
            emit(null)
        }
    }

    override fun loginUserEmail(userEmail: String, userPassword: String): Flow<SwellyUser?> = flow {
        try {
            firebaseAuth.signInWithEmailAndPassword(
                userEmail,
                userPassword
            ).await()
            val firebaseUser = getCurrentUser()!!
            val swellyUser =
                SwellyUser(firebaseUser.uid, firebaseUser.name, firebaseUser.photoUrl)
            emit(swellyUser)
        } catch (e: Exception) {
            emit(null)
        }
    }

    override fun logOut(): Flow<Unit> = flow {
        emit(firebaseAuth.signOut())
    }


}