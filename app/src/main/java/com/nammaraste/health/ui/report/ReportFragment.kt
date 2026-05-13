package com.nammaraste.health.ui.report

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.databinding.FragmentReportBinding
import com.nammaraste.health.utils.Utils
import com.nammaraste.health.viewmodel.RoadViewModel

class ReportFragment : Fragment() {

    private var _binding: FragmentReportBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RoadViewModel by activityViewModels()
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var currentLat = 13.1367
    private var currentLng = 77.9456
    private var roadsList = listOf<Road>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        fetchLocation()
        setupSpinners()
        setTimestamp()

        binding.btnSubmit.setOnClickListener { submitReport() }
    }

    private fun fetchLocation() {
        if (ActivityCompat.checkSelfPermission(
                requireContext(), Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
            binding.tvGpsStatus.text = "GPS: Permission needed"
            return
        }
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                currentLat = location.latitude
                currentLng = location.longitude
                binding.tvGpsStatus.text =
                    "GPS: ${String.format("%.4f", currentLat)}, ${String.format("%.4f", currentLng)}"
            } else {
                binding.tvGpsStatus.text = "GPS: Default location used"
            }
        }
    }

    private fun setupSpinners() {
        val damageAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            Utils.getDamageTypes()
        )
        damageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerDamageType.adapter = damageAdapter

        val severityAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            Utils.getSeverityLevels()
        )
        severityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerSeverity.adapter = severityAdapter

        viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
            roadsList = roads
            val roadAdapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                roads.map { it.roadName }
            )
            roadAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerRoad.adapter = roadAdapter
        }
    }

    private fun setTimestamp() {
        binding.tvTimestamp.text = "Timestamp: ${Utils.formatTimestamp(System.currentTimeMillis())}"
    }

    private fun submitReport() {
        if (roadsList.isEmpty()) {
            Toast.makeText(requireContext(), "No roads available", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedRoad = roadsList[binding.spinnerRoad.selectedItemPosition]
        val report = DamageReport(
            roadId = selectedRoad.id,
            damageType = binding.spinnerDamageType.selectedItem.toString(),
            description = binding.etDescription.text.toString(),
            latitude = currentLat,
            longitude = currentLng,
            severity = binding.spinnerSeverity.selectedItem.toString(),
            timestamp = System.currentTimeMillis()
        )

        viewModel.submitDamageReport(report)
        Toast.makeText(requireContext(), "✓ Report submitted! Health score updated.", Toast.LENGTH_LONG).show()
        binding.etDescription.text.clear()
        setTimestamp()
        fetchLocation()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        if (requestCode == 100 && grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            fetchLocation()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}