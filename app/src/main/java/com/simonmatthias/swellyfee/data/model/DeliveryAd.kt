package com.simonmatthias.swellyfee.data.model

import java.util.*

data class DeliveryAd(
    val id: String? = null,
    val authorId: String? = null,
    val title: String? = null,
    val description: String? = null,
    val weight: Int? = null,
    val photos: List<ByteArray>? = null,
    val isFavorite: Boolean? = null,
    val favoriteCount: Int? = null,
    val publishDate: Date? = null,
    val deliveryPrice: Double? = null,
    val destination: Pair<CityCountry, CityCountry>? = null
)
