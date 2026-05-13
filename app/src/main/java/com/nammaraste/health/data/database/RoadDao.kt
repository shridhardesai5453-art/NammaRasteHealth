package com.nammaraste.health.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.model.RoadWithReports

@Dao
interface RoadDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoad(road: Road)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllRoads(roads: List<Road>)

    @Update
    suspend fun updateRoad(road: Road)

    @Delete
    suspend fun deleteRoad(road: Road)

    @Query("SELECT * FROM roads ORDER BY healthScore ASC")
    fun getAllRoads(): LiveData<List<Road>>

    @Query("SELECT * FROM roads WHERE taluka = :taluka ORDER BY healthScore ASC")
    fun getRoadsByTaluka(taluka: String): LiveData<List<Road>>

    @Query("SELECT * FROM roads WHERE id = :roadId")
    fun getRoadById(roadId: Int): LiveData<Road>

    @Query("SELECT * FROM roads WHERE roadName LIKE '%' || :query || '%' OR villageName LIKE '%' || :query || '%'")
    fun searchRoads(query: String): LiveData<List<Road>>

    @Query("SELECT * FROM roads ORDER BY healthScore DESC LIMIT 5")
    fun getBestRoads(): LiveData<List<Road>>

    @Query("UPDATE roads SET healthScore = :score WHERE id = :roadId")
    suspend fun updateHealthScore(roadId: Int, score: Int)

    @Transaction
    @Query("SELECT * FROM roads WHERE id = :roadId")
    fun getRoadWithReports(roadId: Int): LiveData<RoadWithReports>

    @Query("SELECT COUNT(*) FROM roads")
    fun getTotalRoadsCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM roads WHERE healthScore >= 70")
    fun getHealthyRoadsCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM roads WHERE healthScore < 40")
    fun getCriticalRoadsCount(): LiveData<Int>
}