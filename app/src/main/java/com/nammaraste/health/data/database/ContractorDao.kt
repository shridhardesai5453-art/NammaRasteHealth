package com.nammaraste.health.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammaraste.health.data.model.Contractor

@Dao
interface ContractorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContractor(contractor: Contractor)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllContractors(contractors: List<Contractor>)

    @Query("SELECT * FROM contractors")
    fun getAllContractors(): LiveData<List<Contractor>>

    @Query("SELECT * FROM contractors WHERE id = :contractorId")
    fun getContractorById(contractorId: Int): LiveData<Contractor>
}