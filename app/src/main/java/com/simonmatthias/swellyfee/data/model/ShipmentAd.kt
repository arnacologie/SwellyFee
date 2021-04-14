package com.simonmatthias.swellyfee.data.model

import java.util.*

data class ShipmentAd(
    val id: String? = null,
    val authorId: String? = null,
    val authorName: String? = null,
    val description: String? = null,
    val maxWeight: Int? = null,
    val isFavorite: Boolean? = null,
    val favoriteCount: Int? = null,
    val publishDate: Date? = null,
    val flightDate: Date? = null,
    val destination: Pair<CityCountry?, CityCountry?>? = null
)
