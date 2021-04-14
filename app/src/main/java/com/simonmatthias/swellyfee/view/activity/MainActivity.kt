package com.simonmatthias.swellyfee.view.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.google.android.libraries.places.api.Places
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.ActivityMainBinding
import com.simonmatthias.swellyfee.view.fragment.*
import org.jetbrains.anko.*
import timber.log.Timber
import java.util.*


class MainActivity : AppCompatActivity(){
    //TODO create newinstance of fragments only when null
    private lateinit var binding: ActivityMainBinding

    private val mOnNavigationItemSelectedListener = BottomNavigationView.OnNavigationItemSelectedListener { item ->
        when (item.itemId) {
            R.id.search -> {
                val searchFragment = SearchFragment.newInstance()
                    openFragment(searchFragment)

                return@OnNavigationItemSelectedListener true
            }
            R.id.favorites -> {
                val favoritesFragment = FavoritesFragment.newInstance()
                openFragment(favoritesFragment)
                return@OnNavigationItemSelectedListener true
            }
            R.id.publish -> {
                val publishFragment = PublishFragment.newInstance()
                openFragment(publishFragment)
                return@OnNavigationItemSelectedListener true
            }
            R.id.messages -> {
                val messagesFragment = MessagesFragment.newInstance()
                openFragment(messagesFragment)
                return@OnNavigationItemSelectedListener true
            }
            R.id.profile -> {
                val profileFragment = ProfileFragment.newInstance()
                openFragment(profileFragment)
                return@OnNavigationItemSelectedListener true
            }

        }
        false
    }

    private fun openFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.container, fragment)
        transaction.commit()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()
        binding.bottomNavigation.selectedItemId = R.id.search
        openFragment(SearchFragment.newInstance())
        binding.bottomNavigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener)
        binding.bottomNavigation.setOnNavigationItemReselectedListener{}


        val apiKey = "AIzaSyDI58V9aZcE7geW7G3mniEHlXNV82MQpTA"
        Places.initialize(applicationContext, apiKey, Locale.FRENCH)
    /* if (intent.extras != null) {
            val swellyUser = intent.extras!!.getSerializable("userWrapper") as SwellyUser?
            "Bonjour,\n${swellyUser?.name ?: "Nom manquant"}".also {
                binding.welcomeTV.text = it
            }
        }*/
    }

}