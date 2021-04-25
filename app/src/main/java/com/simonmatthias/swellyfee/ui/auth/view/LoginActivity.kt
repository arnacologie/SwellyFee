package com.simonmatthias.swellyfee.ui.auth.view

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.ActivityAuthBinding
import com.simonmatthias.swellyfee.databinding.ActivityLoginBinding
import timber.log.Timber

class LoginActivity : AppCompatActivity() {

    private  lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SwellyFee)
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()
    }
}