package com.mlmesa.unedata.data.local.database.entities


import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "energy_data")
data class EnergyDataEntity(
    @PrimaryKey val messageId: Int,
    val messageDate: Date,
    val reportDate: String?,
    val availabilityMw: Int?,
    val demandMw: Int?,
    val currentAffectationMw: Int?,
    val peakProjectedAvailabilityMw: Int?,
    val peakProjectedDemandMw: Int?,
    val peakProjectedDeficitMw: Int?,
    val peakProjectedAffectationMw: Int?,
    val middayProjectedAffectationMw: Int?,
    val solarProductionMwh: Int?,
    val solarProductionMw: Double?,
    val solarPeakPowerMw: Int?,
    val previousDayMaxAffectationMw: Int?
)