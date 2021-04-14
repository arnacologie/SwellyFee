package com.simonmatthias.swellyfee.view.activity

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageView
import com.google.android.gms.common.api.Status
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.model.TypeFilter
import com.google.android.libraries.places.widget.AutocompleteSupportFragment
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener
import com.google.android.material.snackbar.Snackbar
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.CityCountry
import com.simonmatthias.swellyfee.data.model.SwellyUser
import com.simonmatthias.swellyfee.databinding.ActivityRegistrationBinding
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.presenter.RegisterPresenter
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.view.RegisterView
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import org.jetbrains.anko.clearTask
import org.jetbrains.anko.intentFor
import org.jetbrains.anko.newTask
import timber.log.Timber
import java.util.*


class RegisterActivity : AppCompatActivity(), RegisterView {

    private lateinit var binding: ActivityRegistrationBinding

    private val publishSubject: PublishSubject<SwellyUser> = PublishSubject.create()

    override fun registerUserIntent(): Observable<SwellyUser> = publishSubject

    lateinit var presenter: RegisterPresenter

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        presenter = RegisterPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
        supportActionBar?.hide()

        var cityCountry: CityCountry? = null;
        binding.registrationLayout.setOnTouchListener { _, _ ->
            if (currentFocus != null) {
                val imm: InputMethodManager =
                    getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
                true
            } else false
        }

        binding.registerBtn.setOnClickListener {
            val userName = binding.userNameET.text.toString().trim()
            val userEmail = binding.userEmailET.text.toString().trim()
            val password = binding.passwordET.text.toString()
            val passwordConfirmation = binding.passwordConfirmationET.text.toString()

            if (userName.isNotBlank()
                && userEmail.isNotBlank()
                && cityCountry != null
                && password.isNotEmpty()
                && password == passwordConfirmation
            ) {
                publishSubject.onNext(
                    SwellyUser(
                        name = userName,
                        location = cityCountry,
                        email = userEmail,
                        password = password
                    )
                )
            } else {
                showMessage("Champ(s) vide(s) ou mots de passe différents")
            }
        }
        binding.goSignInTV.setOnClickListener { finish() }


        val apiKey = "AIzaSyDI58V9aZcE7geW7G3mniEHlXNV82MQpTA"
        Places.initialize(applicationContext, apiKey, Locale.FRENCH)

        val autocompleteFragment =
            supportFragmentManager.findFragmentById(R.id.autocomplete_fragment)
                    as AutocompleteSupportFragment

        autocompleteFragment.apply {
            setTypeFilter(TypeFilter.CITIES)
            setPlaceFields(listOf(Place.Field.ID, Place.Field.NAME, Place.Field.ADDRESS_COMPONENTS))
            setHint("Rechercher votre ville")
            view?.findViewById<EditText>(R.id.places_autocomplete_search_input)?.apply {
                setHintTextColor(resources.getColor(R.color.white))
                setTextColor(resources.getColor(R.color.white))
            }
            view?.findViewById<ImageView>(R.id.places_autocomplete_search_button)
                ?.apply { setColorFilter(resources.getColor(R.color.white)) }
            setOnPlaceSelectedListener(object : PlaceSelectionListener {
                override fun onPlaceSelected(place: Place) {
                    // TODO: Get info about the selected place.
                    val city = place.addressComponents?.asList()?.first()?.name.toString()
                    val country = place.addressComponents?.asList()?.last()?.name.toString()
                    val countryInitials =
                        place.addressComponents?.asList()?.last()?.shortName.toString()
                    cityCountry = CityCountry(city, country, countryInitials)
                    Timber.d("CityCountry $cityCountry")
                }

                override fun onError(status: Status) {
                    Timber.d("An error occurred: $status")
                }
            })
        }

    }

    override fun render(swellyState: SwellyState) {
        when (swellyState) {
            is SwellyState.SwellyUserState -> startActivity(
                intentFor<MainActivity>("userWrapper" to swellyState.swellyUser).newTask().clearTask()
            )
            is SwellyState.ErrorState -> showMessage("L'authentication a échoué.")
        }
    }

    private fun showMessage(msg: String) {
        binding.registrationLayout.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }

}