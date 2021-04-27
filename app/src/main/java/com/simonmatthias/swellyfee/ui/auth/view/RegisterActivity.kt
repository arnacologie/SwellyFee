package com.simonmatthias.swellyfee.ui.auth.view

import android.os.Bundle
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

@AndroidEntryPoint
class RegisterActivity : BaseActivity<ActivityRegisterBinding>() {

    override fun getViewBinding() = ActivityRegisterBinding.inflate(layoutInflater)
    private val authViewModel : AuthViewModel by viewModels()

    @ExperimentalCoroutinesApi
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SwellyFee)
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        binding.goSignInTV.setOnClickListener { finish() }

        var cities : MutableList<String> = mutableListOf("Paris", "Londres")
        val arrayAdapter = PlaceAutoSuggestAdapter(this@RegisterActivity, android.R.layout.simple_list_item_1, cities)
        binding.autoComplete.setAdapter(arrayAdapter)

        lifecycleScope.launchWhenResumed {
            binding.autoComplete.afterTextChangedFlow().debounce(400)
                .collect {
                    authViewModel.getPredictions(it.toString())
                }

        }

        lifecycleScope.launchWhenResumed {
            authViewModel.predictions.collect { event ->
                cities = mutableListOf()
                cities.addAll(event)
                Timber.d("work : $cities")
                val arrayAdapter2 = PlaceAutoSuggestAdapter(this@RegisterActivity, android.R.layout.simple_list_item_1, cities)
                binding.autoComplete.setAdapter(arrayAdapter2)
            }
        }
    }

    override fun finish() {
        super.finish()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}