package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.data.model.MinimalUserInfo
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.view.RegisterView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber
import java.util.*

class RegisterPresenter(private val firebaseInteractor: FirebaseInteractorImpl) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: RegisterView

    fun bind(view: RegisterView) {
        this.view = view
        compositeDisposable.add(observerRegisterUserIntent())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observerRegisterUserIntent() = view.registerUserIntent()
        .doOnNext { Timber.d("Intent: register the user") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<AuthState> { firebaseInteractor.createUser(it) }
        .flatMap<AuthState> { firebaseInteractor.updateProfile(it) }
        .flatMap<AuthState> { firebaseInteractor.setupNewUser(it) }
        .subscribe { view.render(it) }

}