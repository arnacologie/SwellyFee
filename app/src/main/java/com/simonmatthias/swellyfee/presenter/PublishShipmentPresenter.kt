package com.simonmatthias.swellyfee.presenter

import com.simonmatthias.swellyfee.data.FirebaseInteractorImpl
import com.simonmatthias.swellyfee.domain.AuthState
import com.simonmatthias.swellyfee.domain.SwellyState
import com.simonmatthias.swellyfee.view.PrepView
import com.simonmatthias.swellyfee.view.PublishDeliveryView
import com.simonmatthias.swellyfee.view.PublishShipmentView
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import timber.log.Timber

class PublishShipmentPresenter(private val firebaseInteractor: FirebaseInteractorImpl) {
    private val compositeDisposable = CompositeDisposable()
    private lateinit var view: PublishShipmentView

    fun bind(view: PublishShipmentView) {
        this.view = view
        compositeDisposable.add(observeAddShipmentIntent())
    }

    fun unbind() {
        if (!compositeDisposable.isDisposed) {
            compositeDisposable.dispose()
        }
    }

    private fun observeAddShipmentIntent() = view.addShipmentIntent()
        .doOnNext { Timber.d("Intent: add shipmentAd to external ddb") }
        .subscribeOn(AndroidSchedulers.mainThread())
        .observeOn(Schedulers.io())
        .flatMap<SwellyState> { firebaseInteractor.addShipment(it) }
        .subscribe{view.render(it)}
}