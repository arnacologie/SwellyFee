package com.simonmatthias.swellyfee

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.firebase.auth.FirebaseUser
import kotlinx.android.synthetic.main.activity_search.*

class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        if (intent.extras != null) {
            val user = intent.extras!!.getParcelable<FirebaseUser>("user")
            "${user.toString()}\n\nWelcome!".also { welcomeTV.text = it }
        }
    }
}