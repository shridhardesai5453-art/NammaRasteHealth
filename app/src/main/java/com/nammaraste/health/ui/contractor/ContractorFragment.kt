package com.nammaraste.health.ui.contractor

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.health.databinding.FragmentContractorBinding
import com.nammaraste.health.viewmodel.RoadViewModel

class ContractorFragment : Fragment() {

    private var _binding: FragmentContractorBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RoadViewModel by activityViewModels()
    private lateinit var adapter: ContractorAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContractorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ContractorAdapter()
        binding.rvContractors.layoutManager = LinearLayoutManager(requireContext())
        binding.rvContractors.adapter = adapter

        viewModel.allContractors.observe(viewLifecycleOwner) { contractors ->
            adapter.submitList(contractors)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}