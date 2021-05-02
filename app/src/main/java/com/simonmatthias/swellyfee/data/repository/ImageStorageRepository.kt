package com.simonmatthias.swellyfee.data.repository

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import kotlinx.coroutines.tasks.await
import timber.log.Timber


interface ImageStorageRepository {

    suspend fun uploadImageToStorage(filename: String, imageUri: Uri?)

}

class DefaultImageStorageRepository : ImageStorageRepository {

    private val storageRef: StorageReference = FirebaseStorage.getInstance().reference

    override suspend fun uploadImageToStorage(filename: String, imageUri: Uri?) {
        try {
            imageUri?.let {
                val ref = storageRef.child("profile/$filename")
                ref.putFile(imageUri).await()
                Timber.d("Uri = ${ref.downloadUrl.await()}")

            }
        } catch (e: Exception) {
            Timber.e(e)
        }
    }

}

