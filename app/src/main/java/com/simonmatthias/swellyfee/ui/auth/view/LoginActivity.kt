package com.simonmatthias.swellyfee.ui.auth.view

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.ActivityLoginBinding
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.ui.base.BaseActivity
import com.simonmatthias.swellyfee.ui.main.view.MainActivity
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import org.jetbrains.anko.*
import timber.log.Timber

@AndroidEntryPoint
class LoginActivity : BaseActivity<ActivityLoginBinding>() {

    override fun getViewBinding() = ActivityLoginBinding.inflate(layoutInflater)
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SwellyFee)
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        with(binding){
            btnRegister.setOnClickListener {
                startActivity<RegisterActivity>()
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            }
            btnLogin.setOnClickListener {
                authViewModel.loginEmail(binding.etEmail.text.toString().trim(), binding.etPassword.text.toString())

            }
        }

        setupUnfocusBehavior()

        lifecycleScope.launchWhenStarted {
            authViewModel.authState.collect { event ->
                when (event) {
                    is AuthViewModel.AuthUiState.Loading -> {
                        binding.progressBar.isVisible = true
                        binding.btnLogin.isEnabled = false
                    }
                    is AuthViewModel.AuthUiState.Connected -> {
                        binding.progressBar.isVisible = false
                        toast("Vous êtes connecté, ${event.swellyUser.name}!")
                        startActivity<MainActivity>()
                        finish()
                    }
                    is AuthViewModel.AuthUiState.Error -> {
                        binding.progressBar.isVisible = false
                        binding.loginLayout.snack(event.message)
                        binding.btnLogin.isEnabled = true
                    }
                    is AuthViewModel.AuthUiState.Disconnected -> {
                        binding.progressBar.isVisible = false
                        binding.btnLogin.isEnabled = true
                    }
                }
            }
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupUnfocusBehavior() {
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

