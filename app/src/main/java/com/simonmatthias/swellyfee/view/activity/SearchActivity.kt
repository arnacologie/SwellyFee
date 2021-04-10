package com.simonmatthias.swellyfee.view.activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.model.FirebaseUserWrapper
import kotlinx.android.synthetic.main.activity_search.*

class SearchActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)
        if (intent.extras != null) {
            val userWrapper = intent.extras!!.getParcelable<FirebaseUserWrapper>("userWrapper")
            "${userWrapper?.user?.uid}\n\nWelcome ${userWrapper?.user?.displayName}!".also { welcomeTV.text = it }
        }
    }
}