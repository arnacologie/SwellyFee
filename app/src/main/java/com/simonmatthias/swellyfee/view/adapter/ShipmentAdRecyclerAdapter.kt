package com.simonmatthias.swellyfee.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.model.ShipmentAd
import com.simonmatthias.swellyfee.databinding.LayoutShipmentAdItemBinding
import org.jetbrains.anko.imageResource
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class ShipmentAdRecyclerAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items: List<ShipmentAd> = ArrayList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return ShipmentAdViewHolder(
            LayoutShipmentAdItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is ShipmentAdViewHolder -> {
                val shipmentAd = items[position]
                holder.bind(shipmentAd)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    fun submitList(shipmentAdList: List<ShipmentAd>) {
        items = shipmentAdList
    }

    inner class ShipmentAdViewHolder(private val itemBinding: LayoutShipmentAdItemBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        //TODO change that later
        private var isFavorite = false;

        fun bind(shipmentAd: ShipmentAd) = with(itemBinding) {

            if(shipmentAd.flightDate!=null) {
                flightDateTV.text = shipmentAd.flightDate.let {
                    val pattern = "dd MMMM yyyy"
                    //TODO carefull locale
                    val simpleDateFormat = SimpleDateFormat(pattern, Locale.FRANCE)
                    "Le " + simpleDateFormat.format(it)
                }
            }

            countryATV.text = shipmentAd.destination?.first?.country
            countryBTV.text = shipmentAd.destination?.second?.country

            maxWeightTV.text = "${shipmentAd.maxWeight} kg max."
            favoriteImgV.imageResource =
                if (shipmentAd.isFavorite == true) R.drawable.ic_baseline_favorite_48 else R.drawable.ic_baseline_favorite_border_48
            destinationATV.text =
                "${shipmentAd.destination?.first?.city}\n${shipmentAd.destination?.first?.country}"
            destinationBTV.text =
                "${shipmentAd.destination?.second?.city}\n${shipmentAd.destination?.second?.country}"
            //TODO fetch actual number of comments
            commentCountTV.text = "(${(5..50).random().toString()})"
            authorNameTV.text = shipmentAd.authorName

            isFavorite = shipmentAd.isFavorite ?: false
            favoriteImgV.setOnClickListener {
                when (isFavorite) {
                    true -> {
                        favoriteImgV.imageResource = R.drawable.ic_baseline_favorite_border_48
                        isFavorite = false
                    }
                    false -> {
                        favoriteImgV.imageResource = R.drawable.ic_baseline_favorite_48
                        isFavorite = true
                    }
                }
            }

        }
    }

}