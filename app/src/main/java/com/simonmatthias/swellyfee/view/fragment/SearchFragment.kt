package com.simonmatthias.swellyfee.view.fragment

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.TableLayout
import androidx.fragment.app.Fragment
import com.google.android.gms.common.api.Status
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.model.TypeFilter
import com.google.android.libraries.places.widget.AutocompleteSupportFragment
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayoutMediator
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.databinding.FragmentSearchBinding
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.presenter.SearchPresenter
import com.simonmatthias.swellyfee.view.activity.LoginActivity
import com.simonmatthias.swellyfee.view.adapter.SearchPageAdapter
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import org.jetbrains.anko.*
import org.jetbrains.anko.support.v4.intentFor
import timber.log.Timber
import java.util.*


class SearchFragment : Fragment(), com.simonmatthias.swellyfee.view.SearchView {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    lateinit var presenter: SearchPresenter
    private val publishSubjectLogOut: PublishSubject<Unit> = PublishSubject.create()
    private val publishSubjectSearch: PublishSubject<CityCountry> = PublishSubject.create()

    //TODO use RX binding for button
    override fun logOutIntent(): Observable<Unit> = publishSubjectLogOut
    override fun getDataListByCityIntent(): Observable<CityCountry> = publishSubjectSearch

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter = SearchPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
        binding.logOutBtn.setOnClickListener {
            publishSubjectLogOut.onNext(Unit)
        }

        childFragmentManager.beginTransaction()
            .replace(
                R.id.search_place_autocomplete_fragment_container,
                AutocompleteSupportFragment()
            )
            .addToBackStack(AutocompleteSupportFragment::class.java.name)
            .commit()
        binding.tabLayout.isInlineLabel = true
        binding.viewPager2.isUserInputEnabled = false
        binding.viewPager2.adapter = SearchPageAdapter(this)
        TabLayoutMediator(binding.tabLayout, binding.viewPager2) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Demandes"
                    tab.setIcon(R.drawable.package_variant_closed)
                }
                1 -> {
                    tab.text = "Offres"
                    tab.setIcon(R.drawable.airplane)
                }
            }
        }.attach()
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
                setHint("Rechercher une ville")
                setOnPlaceSelectedListener(object : PlaceSelectionListener {
                    override fun onPlaceSelected(place: Place) {
                        // TODO: Get info about the selected place.
                        val city = place.addressComponents?.asList()?.first()?.name.toString()
                        val country = place.addressComponents?.asList()?.get(3)?.name.toString()
                        val countryInitials =
                            place.addressComponents?.asList()?.get(3)?.shortName.toString()
                        Timber.d("CityCountry ${CityCountry(city, country, countryInitials)}")
                        publishSubjectSearch.onNext(CityCountry(city, country, countryInitials))
                    }
                    override fun onError(status: Status) {
                        Timber.d("An error occurred: $status")
                    }
                })
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(): SearchFragment = SearchFragment()
    }

    override fun render(authState: AuthState) {
        when (authState) {
            is AuthState.ErrorState -> startActivity(
                intentFor<LoginActivity>("userWrapper" to authState.message).newTask().clearTask()
            )
        }
    }

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }
}