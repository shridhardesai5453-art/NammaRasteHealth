package com.nammaraste.health.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "roads")
data class Road(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val roadName: String,
    val villageName: String,
    val taluka: String,
    val district: String,
    val lengthKm: Double,
    val builtDate: String,
    val warrantyExpiryDate: String,
    val contractorId: Int,
    val startLatitude: Double,
    val startLongitude: Double,
    val endLatitude: Double,
    val endLongitude: Double,
    val healthScore: Int = 100
)