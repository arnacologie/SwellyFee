
import android.app.DatePickerDialog
import android.app.DatePickerDialog.OnDateSetListener
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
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
import com.simonmatthias.swellyfee.data.model.ShipmentAd
import com.simonmatthias.swellyfee.databinding.FragmentPublishShipmentTabBinding
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.presenter.PublishShipmentPresenter
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.view.PublishShipmentView
import com.simonmatthias.swellyfee.view.activity.MainActivity
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.*


class PublishShipmentTabFragment : Fragment(), PublishShipmentView{

    private var _binding: FragmentPublishShipmentTabBinding? = null
    private val binding get() = _binding!!
    private val publishSubject: PublishSubject<ShipmentAd> = PublishSubject.create()
    lateinit var presenter: PublishShipmentPresenter
    private var cityCountryA: CityCountry? = null
    private var cityCountryB: CityCountry? = null
    private var date: Date? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPublishShipmentTabBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter = PublishShipmentPresenter(FirebaseInteractorImpl())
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
            val cal = Calendar.getInstance(TimeZone.getDefault())
            pickDateBtn.setOnClickListener {
                val datePicker = activity?.let {
                    DatePickerDialog(
                        it,
                        R.style.ThemeOverlay_AppCompat, datePickerListener,
                        cal[Calendar.YEAR],
                        cal[Calendar.MONTH],
                        cal[Calendar.DAY_OF_MONTH]
                    )
                }
                datePicker?.setTitle("Veuillez choisir une date")
                datePicker?.setCancelable(false)
                datePicker?.show()
                }
            floatingActionButton.setOnClickListener {
                if (cityCountryA != null && cityCountryB != null && date!=null && maxWeightET.text.isNotBlank() && dateTV.text.isNotBlank()
                ) {
                    publishSubject.onNext(
                        ShipmentAd(
                            destination = cityCountryA to cityCountryB,
                            flightDate = date,
                            publishDate = Timestamp.now().toDate(),
                            maxWeight = maxWeightET.text.toString().toInt(),
                            favoriteCount = 0
                        )
                    )
                }
            }
        }
    }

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

    override fun addShipmentIntent(): Observable<ShipmentAd> = publishSubject

    private fun showMessage(msg: String) {
        binding.scrollView.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }

    companion object {
        fun newInstance() : PublishShipmentTabFragment = PublishShipmentTabFragment()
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

    private val datePickerListener =
        OnDateSetListener { view, year, month, dayOfMonth ->
            val c: Calendar = Calendar.getInstance()
            c.set(Calendar.YEAR, year)
            c.set(Calendar.MONTH, month)
            c.set(Calendar.DAY_OF_MONTH, dayOfMonth)
            //TODO change that
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
            val dateString: String = sdf.format(c.time)
            binding.dateTV.text = dateString
            date = c.time
            Timber.d(date.toString())
        }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}