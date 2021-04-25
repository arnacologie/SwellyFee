package com.simonmatthias.swellyfee.ui.main.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.ActivityMainBinding
import com.simonmatthias.swellyfee.ui.auth.view.AuthActivity
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthUiState
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import org.jetbrains.anko.clearTask
import org.jetbrains.anko.clearTop
import org.jetbrains.anko.intentFor
import org.jetbrains.anko.newTask


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val authViewModel : AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setTheme(R.style.Theme_SwellyFee)
        setContentView(binding.root)

        binding.btnAuth.setOnClickListener {
            startActivity(intentFor<AuthActivity>().newTask().clearTask().clearTop())
        }

        lifecycleScope.launchWhenStarted {
            authViewModel.authState.collect{ event ->
                when(event){
                    is AuthUiState.Connected -> Unit
                    else -> {
                        startActivity(intentFor<AuthActivity>().newTask().clearTask())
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