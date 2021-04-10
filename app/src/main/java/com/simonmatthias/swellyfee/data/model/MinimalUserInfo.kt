package com.simonmatthias.swellyfee.data.model

import android.os.Parcel
import android.os.Parcelable

data class MinimalUserInfo(
    val userName: String?,
    val cityCountry: CityCountry?,
    val userEmail: String,
    val userPassword: String

){
    fun isNull() = userName == null && cityCountry == null && userEmail == "null" && userPassword == "null"
}
