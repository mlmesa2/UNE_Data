package com.mlmesa.unedata.data.repository

import com.mlmesa.unedata.data.local.database.entities.EnergyDataEntity
import com.mlmesa.unedata.data.remote.model.EnergyReportDto
import java.text.SimpleDateFormat
import java.util.*

object EnergyDataMapper {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())

    fun mapToEntity(dto: EnergyReportDto): EnergyDataEntity? {
        return try {
            val messageDate = dateFormat.parse(dto.messageDate) ?: return null

            EnergyDataEntity(
                messageId = dto.messageId,
                messageDate = messageDate,
                reportDate = dto.reportDate,
                availabilityMw = dto.energyData?.availabilityMw,
                demandMw = dto.energyData?.demandMw,
                currentAffectationMw = dto.energyData?.currentAffectationMw,
                peakProjectedAvailabilityMw = dto.energyData?.peakProjectedAvailabilityMw,
                peakProjectedDemandMw = dto.energyData?.peakProjectedDemandMw,
                peakProjectedDeficitMw = dto.energyData?.peakProjectedDeficitMw,
                peakProjectedAffectationMw = dto.energyData?.peakProjectedAffectationMw,
                middayProjectedAffectationMw = dto.energyData?.middayProjectedAffectationMw,
                solarProductionMwh = dto.energyData?.solarProductionMwh,
                solarProductionMw = dto.energyData?.solarProductionMw,
                solarPeakPowerMw = dto.energyData?.solarPeakPowerMw,
                previousDayMaxAffectationMw = dto.energyData?.previousDayMaxAffectationMw
            )
        } catch (e: Exception) {
            null
        }
    }
}