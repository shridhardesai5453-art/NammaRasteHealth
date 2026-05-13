package com.nammaraste.health.data.model

import androidx.room.Embedded
import androidx.room.Relation

data class RoadWithReports(
    @Embedded val road: Road,
    @Relation(
        parentColumn = "id",
        entityColumn = "roadId"
    )
    val reports: List<DamageReport>
)