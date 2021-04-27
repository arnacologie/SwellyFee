package com.simonmatthias.swellyfee.ui.auth.view

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.BaseAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import com.google.android.libraries.places.api.model.AutocompletePrediction
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.afterTextChangedFlow
import com.simonmatthias.swellyfee.databinding.ActivityRegisterBinding
import com.simonmatthias.swellyfee.ui.auth.adapter.PlaceAutoSuggestAdapter
import com.simonmatthias.swellyfee.ui.base.BaseActivity
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class RegisterActivity : BaseActivity<ActivityRegisterBinding>() {

    override fun getViewBinding() = ActivityRegisterBinding.inflate(layoutInflater)
    private val authViewModel : AuthViewModel by viewModels()
    @Inject lateinit var placeAutoSuggestAdapter: PlaceAutoSuggestAdapter

    @ExperimentalCoroutinesApi
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SwellyFee)
        super.onCreate(savedInstanceState)+
        binding.loginBtn.setOnClickListener { finish() }
        binding.autoComplete.setAdapter(placeAutoSuggestAdapter)

        lifecycleScope.launchWhenResumed {
            binding.autoComplete.afterTextChangedFlow().debounce(400)
                .collect {
                    authViewModel.getPredictions(it.toString())
                }

        }
        setupUnfocusBehavior()
    }

    override fun finish() {
        super.finish()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupUnfocusBehavior(){
        binding.registerLayout.setOnTouchListener { _, _ ->
            if (currentFocus != null) {
                val imm: InputMethodManager =
                    getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
                true
            } else false
        }
    }
}