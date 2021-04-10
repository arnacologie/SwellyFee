package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractor
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.view.MainView
import com.simonmatthias.swellyfee.view.RegisterView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class RegisterPresenter(private val firebaseInteractor: FirebaseInteractor) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: RegisterView

    fun bind(view: RegisterView) {
        this.view = view
        compositeDisposable.add(observerRegisterUser())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observerRegisterUser() = view.registerUser()
        .doOnNext { Timber.d("Intent: register the user") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<FirebaseUserWrapper> { firebaseInteractor.createUser(it) }
        .subscribe{view.render(it)}
}