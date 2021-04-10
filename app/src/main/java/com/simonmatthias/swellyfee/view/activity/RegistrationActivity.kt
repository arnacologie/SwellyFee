package com.simonmatthias.swellyfee.view.activity

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import com.google.android.material.snackbar.Snackbar
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.databinding.ActivityRegistrationBinding
import com.simonmatthias.swellyfee.snack
import io.reactivex.rxjava3.subjects.PublishSubject
import timber.log.Timber


class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding

    private val publishSubject: PublishSubject<MinimalUserInfo> = PublishSubject.create()

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()

        binding.registrationLayout.setOnTouchListener { _, _ ->
            val imm: InputMethodManager =
                getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
            true
        }

        binding.registerBtn.setOnClickListener ( object : View.OnClickListener{
            override fun onClick(v: View?) {
                Timber.d("btn clicked")
                println("ok")
                val userName = binding.userNameET.text.toString()
                val userEmail = binding.userEmailET.text.toString()
                val password = binding.passwordET.text.toString()
                val passwordConfirmation = binding.passwordConfirmationET.text.toString()

                if (userName.isNotBlank()
                    && userEmail.isNotBlank()
                    && password.isNotBlank()
                    && password == passwordConfirmation
                ) {
                    publishSubject.onNext(MinimalUserInfo(userName, userEmail, password))
                }else {
                    showMessage("Champ(s) vide(s) ou mots de passe différents")
                }
            }
        })

    }

    fun getBackToLoginActivity(view: View) = finish()

    private fun showMessage(msg: String) {
        binding.registrationLayout.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }


}