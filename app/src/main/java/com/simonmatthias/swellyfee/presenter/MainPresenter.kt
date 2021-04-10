package com.simonmatthias.swellyfee.presenter

import com.google.firebase.auth.FirebaseUser
import com.simonmatthias.swellyfee.data.FirebaseInteractor
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.view.MainView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class MainPresenter(private val firebaseInteractor: FirebaseInteractor) {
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
        .flatMap<FirebaseUserWrapper> { firebaseInteractor.isUserConnected() }
        .subscribe{view.render(it)}

}