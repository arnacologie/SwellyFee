package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.presenter.MainPresenter
import com.simonmatthias.swellyfee.view.MainView
import io.reactivex.rxjava3.core.Observable
import org.jetbrains.anko.*

class MainActivity : AppCompatActivity(), MainView {

    override fun isUserConnectedIntent(): Observable<Unit> = Observable.just(Unit)

    private lateinit var presenter: MainPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        presenter = MainPresenter(FirebaseInteractorImpl())
        presenter.bind(this)
    }

    override fun render(userWrapper: FirebaseUserWrapper) {
        if (!userWrapper.isNull()) startActivity(intentFor<SearchActivity>("userWrapper" to userWrapper).newTask().clearTask())
        else startActivity(intentFor<LoginActivity>().newTask().clearTask())
    }

    fun goToLoginActivity(view: View) = startActivity<LoginActivity>()

    override fun onStop() {
        presenter.unbind()
        super.onStop()
    }

}

