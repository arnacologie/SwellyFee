package com.simonmatthias.swellyfee.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.model.DeliveryAd
import com.simonmatthias.swellyfee.databinding.LayoutDeliveryAdItemBinding
import org.jetbrains.anko.backgroundResource
import org.jetbrains.anko.imageResource
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class DeliveryAdRecyclerAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items: List<DeliveryAd> = ArrayList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return DeliveryAdViewHolder(
            LayoutDeliveryAdItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when(holder){
            is DeliveryAdViewHolder -> {
                val deliveryAd = items[position]
                holder.bind(deliveryAd)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    fun submitList(deliveryAdList: List<DeliveryAd>){
        items = deliveryAdList
    }

    inner class DeliveryAdViewHolder(private val itemBinding: LayoutDeliveryAdItemBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        private var isFavorite = false;

        fun bind(deliveryAd: DeliveryAd) = with(itemBinding) {

            titleTV.text = deliveryAd.title
            weightTV.text = "${deliveryAd.packageDimens?.weight} kg"
            favoriteImgV.imageResource =
                if (deliveryAd.isFavorite == true) R.drawable.ic_baseline_favorite_48 else R.drawable.ic_baseline_favorite_border_48
            destinationATV.text = "${deliveryAd.destination?.first?.city}\n${deliveryAd.destination?.first?.country}"
            destinationBTV.text = "${deliveryAd.destination?.second?.city}\n${deliveryAd.destination?.second?.country}"

            if(deliveryAd.publishDate != null) {
                publishDateTV.text.let{
                    val pattern = "dd-MM-yyyy"
                    //TODO carefull locale
                    val simpleDateFormat = SimpleDateFormat(pattern, Locale.FRANCE)
                    simpleDateFormat.format(deliveryAd.publishDate)
                }
            }

            totalWeightPriceTV.text = "${String.format("%.2f",deliveryAd.totalWeightPrice)}€"
            deliveryPriceTV.text = "${String.format("%.2f",deliveryAd.deliveryPrice)}€"

            val requestOptions = RequestOptions()
                .placeholder(R.drawable.ic_baseline_image_48)
                .error(R.drawable.ic_baseline_broken_image_48)

            Glide.with(photoImgV.context)
                .applyDefaultRequestOptions(requestOptions)
                .load(deliveryAd.photos?.first())
                .into(photoImgV)


            isFavorite = deliveryAd.isFavorite ?: false
            favoriteImgV.setOnClickListener {
                when(isFavorite) {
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