package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.action
import com.simonmatthias.swellyfee.data.FirebaseInteractor
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.databinding.ActivitySearchBinding
import com.simonmatthias.swellyfee.presenter.RegisterPresenter
import com.simonmatthias.swellyfee.presenter.SearchPresenter
import com.simonmatthias.swellyfee.snack
import com.simonmatthias.swellyfee.view.SearchView
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.subjects.PublishSubject
import org.jetbrains.anko.*

class SearchActivity : AppCompatActivity(), SearchView {

    private lateinit var binding: ActivitySearchBinding
    lateinit var presenter: SearchPresenter
    private val publishSubject: PublishSubject<Unit> = PublishSubject.create()
    override fun logOutIntent(): Observable<Unit> = publishSubject

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)
        presenter = SearchPresenter(FirebaseInteractor())
        presenter.bind(this)
        if (intent.extras != null) {
            val userWrapper = intent.extras!!.getParcelable<FirebaseUserWrapper>("userWrapper")
            "${userWrapper?.user?.uid}\n\nWelcome ${userWrapper?.user?.displayName ?: ""}!".also {
                binding.welcomeTV.text = it
            }
        }

        binding.logOutBtn.setOnClickListener {
            publishSubject.onNext(Unit)
        }
    }

    override fun render(userWrapper: FirebaseUserWrapper) {
        if (userWrapper.isNull()) startActivity(intentFor<LoginActivity>().newTask().clearTask())
        else showMessage("La déconnexion a échoué")
    }

    private fun showMessage(msg: String) {
        binding.searchLayout.snack((msg), Snackbar.LENGTH_LONG) {
            action("OK") {
            }
        }
    }

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }

}