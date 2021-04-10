package com.simonmatthias.swellyfee

import android.app.Application
import timber.log.Timber

import timber.log.Timber.DebugTree


class SwellyFee : Application() {

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(DebugTree())
        }
    }
}