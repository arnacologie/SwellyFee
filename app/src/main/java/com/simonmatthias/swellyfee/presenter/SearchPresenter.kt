package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.view.SearchView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class SearchPresenter(private val firebaseInteractor: FirebaseInteractorImpl) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: SearchView

    fun bind(view: SearchView) {
        this.view = view
        compositeDisposable.add(observerRegisterUser())
        compositeDisposable.add(observerGetDataListByCityIntent())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observerRegisterUser() = view.logOutIntent()
        .doOnNext { Timber.d("Intent: log out the user") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<SwellyState> { firebaseInteractor.logOut() }
        .subscribe{view.render(it)}

    private fun observerGetDataListByCityIntent() = view.getDataListByCityIntent()
        .doOnNext { Timber.d("Intent: get data list by cityCountry") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<SwellyState> { firebaseInteractor.getDataListByCity(it) }
        .subscribe{view.render(it)}
}