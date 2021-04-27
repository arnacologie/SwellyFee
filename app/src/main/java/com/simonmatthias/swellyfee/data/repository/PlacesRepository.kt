package com.simonmatthias.swellyfee.data.repository

import android.content.Context
import android.graphics.Typeface
import android.text.style.CharacterStyle
import android.text.style.StyleSpan
import com.google.android.gms.common.api.ApiException
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.AutocompletePrediction
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.model.TypeFilter
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
import com.google.android.libraries.places.api.net.PlacesClient
import com.simonmatthias.swellyfee.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import javax.inject.Inject


interface PlacesRepository {
    suspend fun getPredictions(
        query: String,
    ): Resource<List<AutocompletePrediction>>
}

class DefaultPlacesRepository @Inject constructor(
    applicationContext: Context,
): PlacesRepository {
    private var placesClient : PlacesClient
    private val STYLE_BOLD = StyleSpan(Typeface.BOLD)

    init {
        val apiKey = "AIzaSyDI58V9aZcE7geW7G3mniEHlXNV82MQpTA"
        Places.initialize(applicationContext, apiKey)
        placesClient = Places.createClient(applicationContext)
    }

    override suspend fun getPredictions(
        query: String,
    ): Resource<List<AutocompletePrediction>> {
        return try {
            val token = AutocompleteSessionToken.newInstance()
            val request =
                FindAutocompletePredictionsRequest.builder()
                    .setTypeFilter(TypeFilter.CITIES)
                    .setSessionToken(token)
                    .setQuery(query)
                    .build()
            val response = placesClient.findAutocompletePredictions(request).await()
            for (prediction in response.autocompletePredictions) {
                Timber.d(prediction.getFullText(null).toString())
            }
            Resource.Success(response.autocompletePredictions)
        } catch (e: ApiException) {
            Timber.e("Place not found: %s", e.statusCode)
            Resource.Error("Place not found: ${e.statusCode}")
        }
    }

}

