package com.simonmatthias.swellyfee.ui.auth.view

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.inputmethod.InputMethodManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.lifecycleScope
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.afterTextChangedFlow
import com.simonmatthias.swellyfee.data.repository.ImageStorageRepository
import com.simonmatthias.swellyfee.databinding.ActivityRegisterBinding
import com.simonmatthias.swellyfee.ui.auth.adapter.PlaceAutoSuggestAdapter
import com.simonmatthias.swellyfee.ui.base.BaseActivity
import com.simonmatthias.swellyfee.ui.main.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import org.jetbrains.anko.startActivityForResult
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class RegisterActivity : BaseActivity<ActivityRegisterBinding>() {

    @Inject
    lateinit var placeAutoSuggestAdapter: PlaceAutoSuggestAdapter
    @Inject
    lateinit var imageStorageRepository: ImageStorageRepository
    private val authViewModel: AuthViewModel by viewModels()
    private val profilePic = MutableStateFlow<Uri?>(null)
    private val username = MutableStateFlow("")
    private val email = MutableStateFlow("")
    private val password = MutableStateFlow("")
    private var curFile: Uri? = null

    override fun getViewBinding() = ActivityRegisterBinding.inflate(layoutInflater)

    private var resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let {
                curFile = it
                binding.imageButton.setImageURI(it)
                profilePic.value = it
                Timber.d("Thread = ${Thread.currentThread().name}")
                //GlobalScope.launch(Dispatchers.IO) {
                //imageStorageRepository.uploadImageToStorage("userProfilePic1.jpeg", curFile)
                //}
            }
        }
    }

    @FlowPreview
    @ExperimentalCoroutinesApi
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SwellyFee)
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        with(binding) {

            loginBtn.setOnClickListener { finish() }
            autoComplete.setAdapter(placeAutoSuggestAdapter)
            imageButton.setOnClickListener {
                Intent(Intent.ACTION_GET_CONTENT).also {
                    it.type = "image/*"
                    resultLauncher.launch(it)
                }
            }
            etUsername.doOnTextChanged{ text, _, _, _ ->
                username.value = text.toString()
            }
            etEmail.doOnTextChanged{ text, _, _, _ ->
                email.value = text.toString()
            }
            etPassword.doOnTextChanged{ text, _, _, _ ->
                password.value = text.toString()
            }
        }

        lifecycleScope.launchWhenResumed {
            binding.autoComplete.afterTextChangedFlow().debounce(500)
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
    private fun setupUnfocusBehavior() {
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