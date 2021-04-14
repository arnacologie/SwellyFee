package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AppCompatDelegate
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.presenter.MainPresenter
import com.simonmatthias.swellyfee.view.PrepView
import io.reactivex.rxjava3.core.Observable
import org.jetbrains.anko.*

class PrepActivity : AppCompatActivity(), PrepView {

    override fun isUserConnectedIntent(): Observable<Unit> = Observable.just(Unit)

    private lateinit var presenter: MainPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_prep)
        supportActionBar?.hide()
        presenter = MainPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    }

    override fun render(swellyState: SwellyState) {
        when (swellyState) {
            is SwellyState.SwellyUserState -> startActivity(
                intentFor<MainActivity>().newTask().clearTask()
            )
            is SwellyState.ErrorState -> startActivity(intentFor<LoginActivity>().newTask().clearTask())
        }
    }

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }

}

