package com.simonmatthias.swellyfee.data.model

import com.google.firebase.Timestamp
import java.io.Serializable
import java.util.*

data class DeliveryAd(
    val id: String? = null,
    val authorId: String? = null,
    val authorName: String? = null,
    val title: String? = null,
    val description: String? = null,
    val packageDimens: PackageDimens? = null,
    val photos: List<String>? = null,
    val isFavorite: Boolean? = null,
    val favoriteCount: Int? = null,
    val publishDate: Date? = null,
    val deliveryPrice: Double? = null,
    val totalWeightPrice: Double? = null,
    val destination: Pair<CityCountry?, CityCountry?>? = null
) :Serializable
