package com.simonmatthias.swellyfee.ui.auth.view

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.ActivityAuthBinding
import timber.log.Timber

class AuthActivity : AppCompatActivity() {

    private  lateinit var binding: ActivityAuthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Timber.d("Test")
    }
}