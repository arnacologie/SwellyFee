package com.simonmatthias.swellyfee.ui.auth.view

import android.os.Bundle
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

        binding.createNewAccountTV.setOnClickListener {
            startActivity<RegisterActivity>()
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }





    }

}

