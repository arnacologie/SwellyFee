package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractor
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import com.simonmatthias.swellyfee.view.LoginView
import com.simonmatthias.swellyfee.view.SearchView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class LoginPresenter(private val firebaseInteractor: FirebaseInteractor) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: LoginView

    fun bind(view: LoginView) {
        this.view = view
        compositeDisposable.add(observerRegisterUser())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observerRegisterUser() = view.signInIntent()
        .doOnNext { Timber.d("Intent: signIn the user") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<FirebaseUserWrapper> { firebaseInteractor.loginUser(it) }
        .subscribe{view.render(it)}
}