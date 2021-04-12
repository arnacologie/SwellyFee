package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.presenter.MainPresenter
import com.simonmatthias.swellyfee.view.MainView
import io.reactivex.rxjava3.core.Observable
import org.jetbrains.anko.*

class PrepActivity : AppCompatActivity(), MainView {

    override fun isUserConnectedIntent(): Observable<Unit> = Observable.just(Unit)

    private lateinit var presenter: MainPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportActionBar?.hide()
        presenter = MainPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
    }

    override fun render(authState: AuthState) {
        when (authState) {
            is AuthState.DataState -> startActivity(
                intentFor<HomeActivity>().newTask().clearTask()
            )
            is AuthState.ErrorState -> startActivity(intentFor<LoginActivity>().newTask().clearTask())
        }
    }

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }

}

