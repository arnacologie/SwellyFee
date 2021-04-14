package com.simonmatthias.swellyfee.view.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.gms.common.api.Status
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.model.TypeFilter
import com.google.android.libraries.places.widget.AutocompleteSupportFragment
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.Timestamp
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.data.model.DeliveryAd
import com.simonmatthias.swellyfee.data.model.PackageDimens
import com.simonmatthias.swellyfee.databinding.FragmentPublishDeliveryTabBinding
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.presenter.PublishDeliveryPresenter
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.view.PublishDeliveryView
import com.simonmatthias.swellyfee.view.activity.MainActivity
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import timber.log.Timber

class PublishDeliveryTabFragment : Fragment(), PublishDeliveryView {

    private var _binding: FragmentPublishDeliveryTabBinding? = null
    private val binding get() = _binding!!
    private val publishSubject: PublishSubject<DeliveryAd> = PublishSubject.create()
    lateinit var presenter: PublishDeliveryPresenter
    private var cityCountryA: CityCountry? = null
    private var cityCountryB: CityCountry? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPublishDeliveryTabBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter = PublishDeliveryPresenter(FirebaseInteractorImpl())
        presenter.bind(this)

        childFragmentManager.beginTransaction()
            .replace(
                R.id.countryA,
                AutocompleteSupportFragment(), "countryA"
            )
            .addToBackStack(AutocompleteSupportFragment::class.java.name)
            .replace(
                R.id.countryB,
                AutocompleteSupportFragment(), "countryB"
            )
            .addToBackStack(AutocompleteSupportFragment::class.java.name)
            .commit()

        binding.apply {
            floatingActionButton.setOnClickListener {
                if (titleET.text.isNotBlank() && cityCountryA != null && cityCountryB != null
                    && weightET.text.isNotBlank() && deliveryPrice.text.isNotBlank() &&
                    lengthET.text.isNotBlank() && widthET.text.isNotBlank() && heightET.text.isNotBlank()
                ) {
                    publishSubject.onNext(
                        DeliveryAd(
                            title = titleET.text.toString(),
                            totalWeightPrice = weightET.text.toString().toDouble() / 5 * 10,
                            destination = cityCountryA to cityCountryB,
                            deliveryPrice = deliveryPrice.text.toString().toDouble(),
                            packageDimens = PackageDimens(
                                weightET.text.toString().toInt(),
                                heightET.text.toString().toDouble(),
                                lengthET.text.toString().toDouble(),
                                widthET.text.toString().toDouble()
                            ),
                            photos = listOf("https://firebasestorage.googleapis.com/v0/b/swellyfee.appspot.com/o/colis3.png?alt=media&token=67a3a7ae-244a-4ac8-9e64-57b6be05de47"),
                            publishDate = Timestamp.now().toDate(),
                            favoriteCount = 0
                        )
                    )
                }
            }
        }
    }

    override fun addDeliveryIntent(): Observable<DeliveryAd> = publishSubject

    override fun render(swellyState: SwellyState) {
        when (swellyState) {
            is SwellyState.FinishState -> {
                (requireActivity() as MainActivity).findViewById<BottomNavigationView>(
                    R.id.bottomNavigation
                ).selectedItemId = R.id.search;
            }
            is SwellyState.ErrorState -> showMessage(swellyState.message)
        }

    }

    private fun showMessage(msg: String) {
        binding.scrollView.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }
    companion object {
        fun newInstance(): PublishDeliveryTabFragment = PublishDeliveryTabFragment()
    }

    override fun onAttachFragment(childFragment: Fragment) {
        super.onAttachFragment(childFragment)
        if (childFragment is AutocompleteSupportFragment) {
            childFragment.apply {
                setTypeFilter(TypeFilter.CITIES)
                setPlaceFields(
                    listOf(
                        Place.Field.ID,
                        Place.Field.NAME,
                        Place.Field.ADDRESS_COMPONENTS
                    )
                )

                when (childFragment.tag) {
                    "countryA" -> {
                        setHint("Ville de provenance")
                        setOnPlaceSelectedListener(object : PlaceSelectionListener {
                            override fun onPlaceSelected(place: Place) {
                                // TODO: Get info about the selected place.
                                val city =
                                    place.addressComponents?.asList()?.first()?.name.toString()
                                val country =
                                    place.addressComponents?.asList()?.get(3)?.name.toString()
                                val countryInitials =
                                    place.addressComponents?.asList()?.get(3)?.shortName.toString()
                                cityCountryA = CityCountry(
                                    city,
                                    country,
                                    countryInitials
                                )
                            }

                            override fun onError(status: Status) {
                                Timber.d("An error occurred: $status")
                            }
                        })
                    }
                    "countryB" -> {
                        setHint("Ville de destination")
                        setOnPlaceSelectedListener(object : PlaceSelectionListener {
                            override fun onPlaceSelected(place: Place) {
                                // TODO: Get info about the selected place.
                                val city =
                                    place.addressComponents?.asList()?.first()?.name.toString()
                                val country =
                                    place.addressComponents?.asList()?.get(3)?.name.toString()
                                val countryInitials =
                                    place.addressComponents?.asList()?.get(3)?.shortName.toString()
                                cityCountryB = CityCountry(
                                    city,
                                    country,
                                    countryInitials
                                )
                            }

                            override fun onError(status: Status) {
                                Timber.d("An error occurred: $status")
                            }
                        })
                    }
                }

            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}