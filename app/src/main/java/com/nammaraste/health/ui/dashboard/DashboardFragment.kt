package com.nammaraste.health.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.health.databinding.FragmentDashboardBinding
import com.nammaraste.health.ui.roads.RoadAdapter
import com.nammaraste.health.viewmodel.RoadViewModel

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RoadViewModel by activityViewModels()
    private lateinit var allRoadsAdapter: RoadAdapter
    private lateinit var bestRoadsAdapter: RoadAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerViews()
        observeData()
    }

    private fun setupRecyclerViews() {
        allRoadsAdapter = RoadAdapter { road ->
            Toast.makeText(requireContext(), road.roadName, Toast.LENGTH_SHORT).show()
        }
        binding.rvRoads.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRoads.adapter = allRoadsAdapter

        bestRoadsAdapter = RoadAdapter { road ->
            Toast.makeText(requireContext(), road.roadName, Toast.LENGTH_SHORT).show()
        }
        binding.rvBestRoads.layoutManager = LinearLayoutManager(requireContext())
        binding.rvBestRoads.adapter = bestRoadsAdapter
    }

    private fun observeData() {
        viewModel.totalRoadsCount.observe(viewLifecycleOwner) {
            binding.tvTotalRoads.text = it.toString()
        }
        viewModel.healthyRoadsCount.observe(viewLifecycleOwner) {
            binding.tvHealthyRoads.text = it.toString()
        }
        viewModel.criticalRoadsCount.observe(viewLifecycleOwner) {
            binding.tvCriticalRoads.text = it.toString()
        }
        viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
            allRoadsAdapter.submitList(roads)
            val atRisk = roads.count { it.healthScore in 40..69 }
            binding.tvAtRiskRoads.text = atRisk.toString()
        }
        viewModel.bestRoads.observe(viewLifecycleOwner) { roads ->
            bestRoadsAdapter.submitList(roads)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}