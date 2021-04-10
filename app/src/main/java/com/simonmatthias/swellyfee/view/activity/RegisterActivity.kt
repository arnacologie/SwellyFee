package com.simonmatthias.swellyfee.view.activity

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import com.google.android.material.snackbar.Snackbar
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.FirebaseInteractor
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.databinding.ActivityRegistrationBinding
import com.simonmatthias.swellyfee.presenter.MainPresenter
import com.simonmatthias.swellyfee.presenter.RegisterPresenter
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.view.RegisterView
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import org.jetbrains.anko.intentFor
import org.jetbrains.anko.startActivity
import org.jetbrains.anko.toast
import timber.log.Timber


class RegisterActivity : AppCompatActivity(), RegisterView {

    private lateinit var binding: ActivityRegistrationBinding

    private val publishSubject: PublishSubject<MinimalUserInfo> = PublishSubject.create()


    override fun registerUser(): Observable<MinimalUserInfo> = publishSubject

    lateinit var presenter : RegisterPresenter

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        presenter = RegisterPresenter(FirebaseInteractor())
        presenter.bind(this)
        supportActionBar?.hide()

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
            Timber.d(userEmail)
            if (userName.isNotBlank()
                && userEmail.isNotBlank()
                && password.isNotBlank()
                && password == passwordConfirmation
            ) {
                publishSubject.onNext(MinimalUserInfo(userName, userEmail, password))
            } else {
                showMessage("Champ(s) vide(s) ou mots de passe différents")
            }
        }

    }

    fun getBackToLoginActivity(view: View) = finish()

    override fun render(userWrapper: FirebaseUserWrapper) {
        if (!userWrapper.isNull()) startActivity(intentFor<SearchActivity>("userWrapper" to userWrapper))
        else toast("L'authentication a échoué.")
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