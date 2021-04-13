package com.simonmatthias.swellyfee.view.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.simonmatthias.swellyfee.view.fragment.DeliveryTabFragment
import com.simonmatthias.swellyfee.view.fragment.ShipmentTabFragment

class PublishPageAdapter(fragment: Fragment) :
    FragmentStateAdapter(fragment) {

    companion object {
        private const val TAB_COUNT: Int = 2;
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> DeliveryTabFragment.newInstance()
            1 -> ShipmentTabFragment.newInstance()
            else -> DeliveryTabFragment.newInstance()
        }
    }

    override fun getItemCount(): Int {
        return TAB_COUNT;
    }

}