package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.view.MainView
import io.reactivex.rxjava3.core.Observable
import org.jetbrains.anko.startActivity

class MainActivity : AppCompatActivity(), MainView {
    override fun checkUserConnectionIntent(): Observable<Unit> = Observable.just(Unit)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun goToLoginActivity(view: View) = startActivity<LoginActivity>();


}

