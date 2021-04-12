package com.simonmatthias.swellyfee.view.activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.databinding.ActivityLoginBinding
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.presenter.LoginPresenter
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.view.LoginView
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import org.jetbrains.anko.*
import org.jetbrains.anko.appcompat.v7.toolbar

class LoginActivity : AppCompatActivity(), LoginView {

    private lateinit var binding: ActivityLoginBinding

    private val publishSubject: PublishSubject<MinimalUserInfo> = PublishSubject.create()

    override fun signInIntent(): Observable<MinimalUserInfo> = publishSubject

    lateinit var presenter : LoginPresenter

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()
        presenter = LoginPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
        binding.loginLayout.setOnTouchListener { _, _ ->
            if (currentFocus != null) {
                val imm: InputMethodManager =
                    getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
                true
            } else false
        }
        binding.loginBtn.setOnClickListener {
            val userEmail = binding.emailET.text.toString().trim()
            val password = binding.passwordET.text.toString()
            if (userEmail.isNotBlank()
                && password.isNotEmpty()
            ) {
                publishSubject.onNext(MinimalUserInfo(null, null, userEmail, password))
            } else {
                showMessage("Champ(s) vide(s)")
            }
        }

    }

    fun gotoRegistrationActivity(view: View) = startActivity<RegisterActivity>()

    override fun render(authState: AuthState) {
        when (authState) {
            is AuthState.DataState -> startActivity(
                intentFor<SearchActivity>("userWrapper" to authState.swellyUser).newTask().clearTask()
            )
            is AuthState.ErrorState -> showMessage("Identifiants incorrects")
        }
    }

    private fun showMessage(msg: String) {
        binding.loginLayout.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }

}