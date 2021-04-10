package com.simonmatthias.swellyfee.data.model

import android.os.Parcel
import android.os.Parcelable

data class MinimalUserInfo(
    val userName: String?,
    val userEmail: String,
    val userPassword: String
)
