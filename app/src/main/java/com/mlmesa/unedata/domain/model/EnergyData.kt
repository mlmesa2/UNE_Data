package com.mlmesa.unedata.domain.model

import java.util.Date

data class EnergyData(
    val messageId: Int,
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