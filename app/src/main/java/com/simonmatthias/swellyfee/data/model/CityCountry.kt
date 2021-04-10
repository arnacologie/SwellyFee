package com.simonmatthias.swellyfee.data.model

data class CityCountry(val city: String, val country: String, val countryInitials: String){
    fun isNull() = city == "null" && country == "null" && countryInitials == "null"
}