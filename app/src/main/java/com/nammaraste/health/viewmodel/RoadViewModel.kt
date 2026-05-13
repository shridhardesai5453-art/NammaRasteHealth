package com.nammaraste.health.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.nammaraste.health.data.model.Contractor
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.model.RoadWithReports
import com.nammaraste.health.data.repository.RoadRepository
import kotlinx.coroutines.launch

class RoadViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = RoadRepository(application)

    // ─── Roads ─────────────────────────────────────────────────
    val allRoads: LiveData<List<Road>> = repository.allRoads
    val bestRoads: LiveData<List<Road>> = repository.bestRoads
    val totalRoadsCount: LiveData<Int> = repository.totalRoadsCount
    val healthyRoadsCount: LiveData<Int> = repository.healthyRoadsCount
    val criticalRoadsCount: LiveData<Int> = repository.criticalRoadsCount

    private val _searchResults = MutableLiveData<LiveData<List<Road>>>()
    val searchResults: MutableLiveData<LiveData<List<Road>>> = _searchResults

    private val _selectedRoad = MutableLiveData<Int>()

    fun searchRoads(query: String): LiveData<List<Road>> {
        return repository.searchRoads(query)
    }

    fun getRoadById(roadId: Int): LiveData<Road> {
        return repository.getRoadById(roadId)
    }

    fun getRoadWithReports(roadId: Int): LiveData<RoadWithReports> {
        return repository.getRoadWithReports(roadId)
    }

    fun insertRoad(road: Road) = viewModelScope.launch {
        repository.insertRoad(road)
    }

    // ─── Contractors ───────────────────────────────────────────
    val allContractors: LiveData<List<Contractor>> = repository.allContractors

    fun getContractorById(contractorId: Int): LiveData<Contractor> {
        return repository.getContractorById(contractorId)
    }

    // ─── Reports ───────────────────────────────────────────────
    val allReports: LiveData<List<DamageReport>> = repository.allReports

    fun getReportsForRoad(roadId: Int): LiveData<List<DamageReport>> {
        return repository.getReportsForRoad(roadId)
    }

    fun submitDamageReport(report: DamageReport) = viewModelScope.launch {
        repository.insertReport(report)
    }

    fun resolveReport(reportId: Int, roadId: Int) = viewModelScope.launch {
        repository.resolveReport(reportId, roadId)
    }

    // ─── Health Score Helper ───────────────────────────────────
    fun getHealthLabel(score: Int): String {
        return when {
            score >= 70 -> "Good"
            score >= 40 -> "At Risk"
            else -> "Critical"
        }
    }

    fun getHealthColor(score: Int): String {
        return when {
            score >= 70 -> "GREEN"
            score >= 40 -> "AMBER"
            else -> "RED"
        }
    }
}