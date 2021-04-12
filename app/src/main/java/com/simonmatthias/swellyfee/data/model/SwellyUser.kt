package com.simonmatthias.swellyfee.data.model

import android.os.Parcelable
import java.io.Serializable
import java.time.LocalDateTime
import java.util.*

data class SwellyUser(
    val uid: String? = null,
    val name: String? = null,
    val email: String? = null,
    val password: String? = null,
    val photoUrl: String? = null,
    val location: CityCountry? = null,
    val registrationDate: Date? = null,
    val rating: Double? = null,
    val comments: List<Comment>? = null
) : Serializable
