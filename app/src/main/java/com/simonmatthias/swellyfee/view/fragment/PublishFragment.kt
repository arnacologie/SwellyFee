package com.simonmatthias.swellyfee.view.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.libraries.places.widget.AutocompleteSupportFragment
import com.google.android.material.tabs.TabLayoutMediator
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.databinding.FragmentPublishBinding
import com.simonmatthias.swellyfee.databinding.FragmentSearchBinding
import com.simonmatthias.swellyfee.view.adapter.PublishPageAdapter
import com.simonmatthias.swellyfee.view.adapter.SearchPageAdapter
import org.jetbrains.anko.backgroundColor

class PublishFragment : Fragment() {

    private var _binding: FragmentPublishBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPublishBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.tabLayout.isInlineLabel = true
        binding.viewPager2.isUserInputEnabled = false
        binding.viewPager2.adapter = PublishPageAdapter(this)
        TabLayoutMediator(binding.tabLayout, binding.viewPager2) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Demandes"
                    tab.setIcon(R.drawable.package_variant_closed)
                }
                1 -> {
                    tab.text = "Offres"
                    tab.setIcon(R.drawable.airplane)
                }
            }
        }.attach()
    }

    companion object {
        fun newInstance() : PublishFragment = PublishFragment()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}