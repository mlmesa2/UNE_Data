package com.mlmesa.unedata.domain.model

data class EnergyStats(
    val averageDeficit: Int,
    val averageCapacity: Int,
    val averageDemand: Int,
    val averageSolarProduction: Int
)
