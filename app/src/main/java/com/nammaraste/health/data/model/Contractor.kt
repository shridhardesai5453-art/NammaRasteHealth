package com.nammaraste.health.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contractors")
data class Contractor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val companyName: String,
    val phone: String,
    val email: String,
    val licenseNumber: String,
    val totalRoadsBuilt: Int = 0,
    val rating: Float = 0f
)