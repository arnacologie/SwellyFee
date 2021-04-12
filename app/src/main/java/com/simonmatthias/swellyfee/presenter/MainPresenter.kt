package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.view.MainView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class MainPresenter(private val firebaseInteractor: FirebaseInteractorImpl) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: MainView

    fun bind(view: MainView) {
        this.view = view
        compositeDisposable.add(observerIsUserConnectedIntent())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observerIsUserConnectedIntent() = view.isUserConnectedIntent()
        .doOnNext { Timber.d("Intent: check if user is connected") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<AuthState> { firebaseInteractor.isUserConnected() }
        .subscribe{view.render(it)}

}