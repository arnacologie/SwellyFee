package com.simonmatthias.swellyfee.ui.auth.adapter

import android.content.Context
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.Filterable
import androidx.annotation.LayoutRes
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import com.simonmatthias.swellyfee.data.repository.PlacesRepository
import com.simonmatthias.swellyfee.data.repository.UserRepository
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthViewModel
import com.simonmatthias.swellyfee.utils.DispatcherProvider
import com.simonmatthias.swellyfee.utils.Resource
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collect
import timber.log.Timber
import javax.inject.Inject

class PlaceAutoSuggestAdapter @Inject constructor(
    context: Context,
    @LayoutRes private val resId: Int,
    private val placesRepository: PlacesRepository,
) : ArrayAdapter<String>(context, resId), Filterable {

    var predictions: MutableList<String> = mutableListOf()


    override fun getCount(): Int {
        return predictions.size
    }

    override fun getItem(position: Int): String? {
        return predictions[position]
    }

    override fun getFilter(): Filter = object : Filter(){
        override fun performFiltering(constraint: CharSequence?): FilterResults {
            val filterResults = FilterResults()
            runBlocking {
                delay(500L)
                when (val result = placesRepository.getPredictions(constraint.toString())) {
                    is Resource.Success -> {
                        predictions =
                            result.data.map { it.getFullText(null).toString() }.toMutableList()
                       filterResults.apply {
                            values = predictions
                            count = predictions.size
                        }
                    }
                    is Resource.Error -> Timber.d("Error")
                }

            }
            return filterResults
        }

        override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
            if(predictions.isNotEmpty()){
                notifyDataSetChanged()
            }else{
                notifyDataSetInvalidated()
            }
        }

    }
}