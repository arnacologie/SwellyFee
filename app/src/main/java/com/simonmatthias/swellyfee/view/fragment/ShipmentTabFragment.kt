package com.simonmatthias.swellyfee.view.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.simonmatthias.swellyfee.R
import com.simonmatthias.swellyfee.data.model.DataSource
import com.simonmatthias.swellyfee.databinding.FragmentDeliveryTabBinding
import com.simonmatthias.swellyfee.databinding.FragmentShipmentTabBinding
import com.simonmatthias.swellyfee.view.adapter.DeliveryAdRecyclerAdapter
import com.simonmatthias.swellyfee.view.adapter.ShipmentAdRecyclerAdapter
import com.simonmatthias.swellyfee.view.adapter.TopSpacingItemDecoration

class ShipmentTabFragment : Fragment() {

    private lateinit var shipmentAdAdapter: ShipmentAdRecyclerAdapter
    private var _binding: FragmentShipmentTabBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentShipmentTabBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initRecyclerView()
        addDataSet()
    }

    private fun addDataSet(){
        val data = DataSource.createShipmentDataSet()
        shipmentAdAdapter.submitList(data)
    }

    private fun initRecyclerView(){
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(activity)
            val topSpacingDecoration = TopSpacingItemDecoration(30)
            addItemDecoration(topSpacingDecoration)
            shipmentAdAdapter = ShipmentAdRecyclerAdapter()
            adapter = shipmentAdAdapter
        }
    }

    companion object {
        fun newInstance() : ShipmentTabFragment = ShipmentTabFragment()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}