package com.nammaraste.health.data.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.nammaraste.health.data.database.AppDatabase
import com.nammaraste.health.data.model.Contractor
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.model.RoadWithReports

class RoadRepository(context: Context) {

    private val roadDao = AppDatabase.getDatabase(context).roadDao()
    private val contractorDao = AppDatabase.getDatabase(context).contractorDao()
    private val damageReportDao = AppDatabase.getDatabase(context).damageReportDao()

    // ─── Road Operations ───────────────────────────────────────
    val allRoads: LiveData<List<Road>> = roadDao.getAllRoads()
    val bestRoads: LiveData<List<Road>> = roadDao.getBestRoads()
    val totalRoadsCount: LiveData<Int> = roadDao.getTotalRoadsCount()
    val healthyRoadsCount: LiveData<Int> = roadDao.getHealthyRoadsCount()
    val criticalRoadsCount: LiveData<Int> = roadDao.getCriticalRoadsCount()

    fun searchRoads(query: String): LiveData<List<Road>> {
        return roadDao.searchRoads(query)
    }

    fun getRoadById(roadId: Int): LiveData<Road> {
        return roadDao.getRoadById(roadId)
    }

    fun getRoadWithReports(roadId: Int): LiveData<RoadWithReports> {
        return roadDao.getRoadWithReports(roadId)
    }

    suspend fun insertRoad(road: Road) {
        roadDao.insertRoad(road)
    }

    suspend fun updateRoad(road: Road) {
        roadDao.updateRoad(road)
    }

    suspend fun recalculateHealthScore(roadId: Int) {
        val activeReports = damageReportDao.getActiveReportCountForRoad(roadId)
        val newScore = when {
            activeReports == 0 -> 100
            activeReports <= 2 -> 85
            activeReports <= 5 -> 65
            activeReports <= 8 -> 40
            activeReports <= 12 -> 20
            else -> 10
        }
        roadDao.updateHealthScore(roadId, newScore)
    }

    // ─── Contractor Operations ─────────────────────────────────
    val allContractors: LiveData<List<Contractor>> = contractorDao.getAllContractors()

    fun getContractorById(contractorId: Int): LiveData<Contractor> {
        return contractorDao.getContractorById(contractorId)
    }

    // ─── Damage Report Operations ──────────────────────────────
    val allReports: LiveData<List<DamageReport>> = damageReportDao.getAllReports()

    fun getReportsForRoad(roadId: Int): LiveData<List<DamageReport>> {
        return damageReportDao.getReportsForRoad(roadId)
    }

    suspend fun insertReport(report: DamageReport) {
        damageReportDao.insertReport(report)
        recalculateHealthScore(report.roadId)
    }

    suspend fun resolveReport(reportId: Int, roadId: Int) {
        damageReportDao.resolveReport(reportId)
        recalculateHealthScore(roadId)
    }
}