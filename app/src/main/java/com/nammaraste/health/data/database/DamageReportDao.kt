package com.nammaraste.health.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammaraste.health.data.model.DamageReport

@Dao
interface DamageReportDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: DamageReport)

    @Query("SELECT * FROM damage_reports WHERE roadId = :roadId ORDER BY timestamp DESC")
    fun getReportsForRoad(roadId: Int): LiveData<List<DamageReport>>

    @Query("SELECT * FROM damage_reports ORDER BY timestamp DESC")
    fun getAllReports(): LiveData<List<DamageReport>>

    @Query("SELECT COUNT(*) FROM damage_reports WHERE roadId = :roadId AND isResolved = 0")
    suspend fun getActiveReportCountForRoad(roadId: Int): Int

    @Query("SELECT COUNT(*) FROM damage_reports WHERE roadId = :roadId AND latitude BETWEEN :minLat AND :maxLat AND longitude BETWEEN :minLng AND :maxLng AND isResolved = 0")
    suspend fun getReportsInSegment(
        roadId: Int,
        minLat: Double,
        maxLat: Double,
        minLng: Double,
        maxLng: Double
    ): Int

    @Query("UPDATE damage_reports SET isResolved = 1 WHERE id = :reportId")
    suspend fun resolveReport(reportId: Int)
}