package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import com.google.android.material.snackbar.Snackbar
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.snack
import io.reactivex.rxjava3.subjects.PublishSubject
import kotlinx.android.synthetic.main.activity_registration.*
import timber.log.Timber


class RegistrationActivity : AppCompatActivity() {


    private val publishSubject: PublishSubject<MinimalUserInfo> = PublishSubject.create()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)
        supportActionBar?.hide()

        registrationLayout.setOnTouchListener(object : View.OnTouchListener {
            override fun onTouch(v: View?, event: MotionEvent?): Boolean {
                val imm: InputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
                return true
            }
        })

    }

    fun getBackToLoginActivity(view: View) = finish()

    private fun showMessage(msg: String) {
        registrationLayout.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }

    fun registration(view: View) {
        Timber.d("btn clicked")
        println("ok")
        val userName = userNameET.text.toString()
        val userEmail = userEmailET.text.toString()
        val password = passwordET.text.toString()
        val passwordConfirmation = passwordConfirmationET.text.toString()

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


}