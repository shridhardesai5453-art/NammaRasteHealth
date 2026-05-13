package com.nammaraste.health.ui.roads

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.health.databinding.FragmentRoadsBinding
import com.nammaraste.health.viewmodel.RoadViewModel

class RoadsFragment : Fragment() {

    private var _binding: FragmentRoadsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RoadViewModel by activityViewModels()
    private lateinit var adapter: RoadAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRoadsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = RoadAdapter { road ->
            Toast.makeText(requireContext(), "Selected: ${road.roadName}", Toast.LENGTH_SHORT).show()
        }

        binding.rvAllRoads.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAllRoads.adapter = adapter

        viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
            adapter.submitList(roads)
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim()
                if (query.isEmpty()) {
                    viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
                        adapter.submitList(roads)
                    }
                } else {
                    viewModel.searchRoads(query).observe(viewLifecycleOwner) { roads ->
                        adapter.submitList(roads)
                    }
                }
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}