package com.simonmatthias.swellyfee.view.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.simonmatthias.swellyfee.data.model.DataSource
import com.simonmatthias.swellyfee.databinding.FragmentDeliveryTabBinding
import com.simonmatthias.swellyfee.view.SearchView
import com.simonmatthias.swellyfee.view.adapter.DeliveryAdRecyclerAdapter
import com.simonmatthias.swellyfee.view.adapter.TopSpacingItemDecoration
import timber.log.Timber


class DeliveryTabFragment : Fragment() {

    private lateinit var deliveryAdAdapter: DeliveryAdRecyclerAdapter
    private var _binding: FragmentDeliveryTabBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDeliveryTabBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initRecyclerView()
        addDataSet()

        Timber.d("class ${requireParentFragment().javaClass.toString()}")
    }

    private fun addDataSet(){
        val data = DataSource.createDeliveryDataSet()
        deliveryAdAdapter.submitList(data)
    }

    private fun initRecyclerView(){
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(activity)
            val topSpacingDecoration = TopSpacingItemDecoration(30)
            addItemDecoration(topSpacingDecoration)
            deliveryAdAdapter = DeliveryAdRecyclerAdapter()
            adapter = deliveryAdAdapter
        }
    }

    companion object {
        fun newInstance() : DeliveryTabFragment = DeliveryTabFragment()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}