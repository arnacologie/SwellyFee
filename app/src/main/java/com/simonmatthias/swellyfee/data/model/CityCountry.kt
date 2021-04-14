package com.simonmatthias.swellyfee.data.model

import java.io.Serializable

data class CityCountry(
    val city: String? = null,
    val country: String? = null,
    val countryInitials: String? = null
) : Serializable