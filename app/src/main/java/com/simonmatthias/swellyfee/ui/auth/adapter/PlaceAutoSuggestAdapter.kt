package com.simonmatthias.swellyfee.ui.auth.adapter

import android.content.Context
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.Filterable
import androidx.annotation.LayoutRes

class PlaceAutoSuggestAdapter(
    context: Context,
    @LayoutRes private val resId: Int,
    private val predictions: List<String>,
) : ArrayAdapter<String>(context, resId, predictions), Filterable {


    override fun getCount(): Int {
        return predictions.size
    }

    override fun getItem(position: Int): String? {
        return predictions[position]
    }

    override fun getFilter(): Filter = object : Filter(){
        override fun performFiltering(constraint: CharSequence?): FilterResults {
            return FilterResults().apply {
                values=predictions
                count=predictions.size
            }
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