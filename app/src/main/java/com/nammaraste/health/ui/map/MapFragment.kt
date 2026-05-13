package com.nammaraste.health.ui.map

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.PolylineOptions
import com.nammaraste.health.R
import com.nammaraste.health.databinding.FragmentMapBinding
import com.nammaraste.health.utils.Utils
import com.nammaraste.health.viewmodel.RoadViewModel

class MapFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RoadViewModel by activityViewModels()
    private var googleMap: GoogleMap? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val mapFragment = childFragmentManager
            .findFragmentById(R.id.map_view) as? SupportMapFragment
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true
        map.uiSettings.isScrollGesturesEnabled = true
        map.uiSettings.isZoomGesturesEnabled = true

        // Start with Karnataka overview
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(13.5, 77.8), 8f))

        viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
            map.clear()
            if (roads.isEmpty()) return@observe

            val boundsBuilder = LatLngBounds.Builder()
            var pointCount = 0

            roads.forEach { road ->
                val start = LatLng(road.startLatitude, road.startLongitude)
                val end = LatLng(road.endLatitude, road.endLongitude)
                val color = Utils.getHealthColor(road.healthScore)
                val label = Utils.getHealthLabel(road.healthScore)

                // Draw colored road line
                map.addPolyline(
                    PolylineOptions()
                        .add(start, end)
                        .width(14f)
                        .color(color)
                        .clickable(true)
                )

                // Colored marker
                val markerColor = when {
                    road.healthScore >= 70 -> BitmapDescriptorFactory.HUE_GREEN
                    road.healthScore >= 40 -> BitmapDescriptorFactory.HUE_ORANGE
                    else -> BitmapDescriptorFactory.HUE_RED
                }

                map.addMarker(
                    MarkerOptions()
                        .position(start)
                        .title(road.roadName)
                        .snippet("Score: ${road.healthScore} | $label | ${road.lengthKm}km")
                        .icon(BitmapDescriptorFactory.defaultMarker(markerColor))
                )

                map.addMarker(
                    MarkerOptions()
                        .position(end)
                        .title("${road.roadName} (End)")
                        .snippet("${road.villageName}, ${road.taluka}")
                        .icon(BitmapDescriptorFactory.defaultMarker(markerColor))
                )

                boundsBuilder.include(start)
                boundsBuilder.include(end)
                pointCount += 2
            }

            // Wait for map layout then zoom to fit ALL roads
            if (pointCount >= 2) {
                val mapView = childFragmentManager
                    .findFragmentById(R.id.map_view)?.view

                mapView?.post {
                    try {
                        val bounds = boundsBuilder.build()
                        map.animateCamera(
                            CameraUpdateFactory.newLatLngBounds(bounds, 120)
                        )
                    } catch (e: Exception) {
                        map.animateCamera(
                            CameraUpdateFactory.newLatLngZoom(LatLng(13.5, 77.8), 8f)
                        )
                    }
                }
            }

            // Tap marker — zoom in and show info
            map.setOnMarkerClickListener { marker ->
                map.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(marker.position, 14f)
                )
                marker.showInfoWindow()
                true
            }

            // Tap road line — zoom in
            map.setOnPolylineClickListener { polyline ->
                map.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(polyline.points[0], 14f)
                )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}