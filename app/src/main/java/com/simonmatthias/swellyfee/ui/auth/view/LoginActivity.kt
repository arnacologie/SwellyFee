package com.simonmatthias.swellyfee.ui.auth.view

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.google.android.libraries.places.api.Places
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.model.SwellyUser
import com.simonmatthias.swellyfee.databinding.ActivityLoginBinding
import com.simonmatthias.swellyfee.ui.base.BaseActivity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import org.jetbrains.anko.startActivity
import timber.log.Timber
import kotlin.system.measureTimeMillis

class LoginActivity : BaseActivity<ActivityLoginBinding>() {

    override fun getViewBinding() = ActivityLoginBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SwellyFee)
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        binding.btnRegister.setOnClickListener {
            startActivity<RegisterActivity>()
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }

        setupUnfocusBehavior()

    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupUnfocusBehavior(){
        binding.loginLayout.setOnTouchListener { _, _ ->
            if (currentFocus != null) {
                val imm: InputMethodManager =
                    getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
                true
            } else false
        }
    }

}

