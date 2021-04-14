package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.view.PrepView
import com.simonmatthias.swellyfee.view.PublishDeliveryView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class PublishShipmentPresenter(private val firebaseInteractor: FirebaseInteractorImpl) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: PublishDeliveryView

    fun bind(view: PublishDeliveryView) {
        this.view = view
        compositeDisposable.add(observeAddDeliveryIntent())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observeAddDeliveryIntent() = view.addDeliveryIntent()
        .doOnNext { Timber.d("Intent: add deliveryAd to external ddb") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<SwellyState> { firebaseInteractor.addDelivery(it) }
        .subscribe{view.render(it)}
}