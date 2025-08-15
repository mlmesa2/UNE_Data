package com.mlmesa.unedata.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EnergyDataDto(
    @SerialName("availability_mw") val availabilityMw: Int? = null,
    @SerialName("demand_mw") val demandMw: Int? = null,
    @SerialName("current_affectation_mw") val currentAffectationMw: Int? = null,
    @SerialName("peak_projected_availability_mw") val peakProjectedAvailabilityMw: Int? = null,
    @SerialName("peak_projected_demand_mw") val peakProjectedDemandMw: Int? = null,
    @SerialName("peak_projected_deficit_mw") val peakProjectedDeficitMw: Int? = null,
    @SerialName("peak_projected_affectation_mw") val peakProjectedAffectationMw: Int? = null,
    @SerialName("midday_projected_affectation_mw") val middayProjectedAffectationMw: Int? = null,
    @SerialName("solar_production_mwh") val solarProductionMwh: Int? = null,
    @SerialName("solar_production_mw") val solarProductionMw: Double? = null,
    @SerialName("solar_peak_power_mw") val solarPeakPowerMw: Int? = null,
    @SerialName("previous_day_max_affectation_mw") val previousDayMaxAffectationMw: Int? = null
)