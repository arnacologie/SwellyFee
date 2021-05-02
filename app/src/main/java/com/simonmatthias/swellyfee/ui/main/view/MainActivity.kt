package com.simonmatthias.swellyfee.ui.main.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.ActivityMainBinding
import com.simonmatthias.swellyfee.ui.auth.view.LoginActivity
import com.simonmatthias.swellyfee.ui.base.BaseActivity
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import org.jetbrains.anko.*


@AndroidEntryPoint
class MainActivity : BaseActivity<ActivityMainBinding>() {

    override fun getViewBinding() = ActivityMainBinding.inflate(layoutInflater)
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_SwellyFee)

        binding.btnLogOut.setOnClickListener {
            authViewModel.logOut()
        }

        lifecycleScope.launchWhenStarted {
            authViewModel.authState.collect { event ->
                when (event) {
                    is AuthViewModel.AuthUiState.Loading -> {
                        binding.progressBar2.isVisible = true
                    }
                    is AuthViewModel.AuthUiState.Connected -> {
                        binding.progressBar2.isVisible = false
                    }
                    else -> {
                        startActivity<LoginActivity>()
                        finish()

                    }
                }
            }
        }
    }


    /*override fun render(swellyState: SwellyState) {
        when (swellyState) {
            is SwellyState.SwellyUserState -> startActivity(
                intentFor<MainActivity>().newTask().clearTask()
            )
            is SwellyState.ErrorState -> startActivity(intentFor<LoginActivity>().newTask().clearTask())
        }
    }*/
}