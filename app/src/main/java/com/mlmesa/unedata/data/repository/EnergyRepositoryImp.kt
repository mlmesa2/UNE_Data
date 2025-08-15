package com.mlmesa.unedata.data.repository

import com.mlmesa.unedata.common.Result
import com.mlmesa.unedata.data.local.database.EnergyDataDao
import com.mlmesa.unedata.data.remote.RetrofitUneDataNetwork
import com.mlmesa.unedata.data.remote.UneDataNetworkDataSource
import com.mlmesa.unedata.domain.EnergyRepository
import com.mlmesa.unedata.domain.model.EnergyData
import com.mlmesa.unedata.domain.model.EnergyStats
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import java.util.Date
import javax.inject.Inject
import kotlin.collections.emptyList

class EnergyRepositoryImp @Inject constructor(
    private val api: UneDataNetworkDataSource,
    private val energyDao: EnergyDataDao
) : EnergyRepository {

    override suspend fun syncEnergyData(): Result<Unit> {
        return try {
            val response = api.getUneData()
            when (response) {
                is Result.Success -> {
                    val energyReports = response.data
                    val entities = energyReports.mapNotNull { EnergyDataMapper.mapToEntity(dto = it) }
                    energyDao.insertEnergyData(energyData = entities)
                    Result.Success(data = Unit)
            }
                is Result.Error -> {
                    Result.Error(exception = response.exception)
                }
                else -> Result.Loading
            }

        } catch (e: Exception) {
            Result.Error(exception = e)
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun getConsumptionData(
        startDate: Date, endDate: Date
    ): Flow<List<EnergyData>> =
        energyDao.getEnergyDataByDateRange(startDate, endDate).map { energyList ->
            energyList.map { entity ->
                EnergyData(
                    messageId = entity.messageId,
                    messageDate = entity.messageDate,
                    reportDate = entity.reportDate,
                    availabilityMw = entity.availabilityMw ?: 0,
                    demandMw = entity.demandMw ?: 0,
                    currentAffectationMw = entity.currentAffectationMw ?: 0,
                    peakProjectedAvailabilityMw = entity.peakProjectedAvailabilityMw ?: 0,
                    peakProjectedDemandMw = entity.peakProjectedDemandMw ?: 0,
                    peakProjectedDeficitMw = entity.peakProjectedDeficitMw ?: 0,
                    peakProjectedAffectationMw = entity.peakProjectedAffectationMw ?: 0,
                    middayProjectedAffectationMw = entity.middayProjectedAffectationMw ?: 0,
                    solarProductionMwh = entity.solarProductionMwh ?: 0,
                    solarProductionMw = entity.solarProductionMw ?: 0.0,
                    solarPeakPowerMw = entity.solarPeakPowerMw ?: 0,
                    previousDayMaxAffectationMw = entity.previousDayMaxAffectationMw ?: 0
                )
            }

        }
            .distinctUntilChanged()
            .flatMapLatest { mappedEnergyList ->
                if (mappedEnergyList.isEmpty()) {
                    flowOf(emptyList())
                } else {
                    flowOf(mappedEnergyList)
                }
            }

    override suspend fun getEnergyStats(
        startDate: Date,
        endDate: Date
    ): Flow<EnergyStats> = flow {
        val avgDeficit = energyDao.getAverageDeficit(startDate, endDate) ?: 0.0
        val avgCapacity = energyDao.getAverageCapacity(startDate, endDate) ?: 0.0
        val avgDemand = energyDao.getAverageDemand(startDate, endDate) ?: 0.0
        val avgSolar = energyDao.getAverageSolarProduction(startDate, endDate) ?: 0.0
        emit(
                EnergyStats(
                    averageDeficit = avgDeficit.toInt(),
                    averageCapacity = avgCapacity.toInt(),
                    averageDemand = avgDemand.toInt(),
                    averageSolarProduction = avgSolar.toInt()
                )
            )

    }

    override suspend fun hasEnergyData(): Boolean {
        return  energyDao.getDataCount() > 0
    }

    override suspend fun getLastEnergyData(): Flow<EnergyData> = flow {
        val energyData = energyDao.getLastEnergyData()
        EnergyData(
            messageId = energyData?.messageId ?: 0,
            messageDate = energyData?.messageDate ?: Date(),
            reportDate = energyData?.reportDate,
            availabilityMw = energyData?.availabilityMw ?: 0,
            demandMw = energyData?.demandMw ?: 0,
            currentAffectationMw = energyData?.currentAffectationMw ?: 0,
            peakProjectedAvailabilityMw = energyData?.peakProjectedAvailabilityMw ?: 0,
            peakProjectedDemandMw = energyData?.peakProjectedDemandMw ?: 0,
            peakProjectedDeficitMw = energyData?.peakProjectedDeficitMw ?: 0,
            peakProjectedAffectationMw = energyData?.peakProjectedAffectationMw ?: 0,
            middayProjectedAffectationMw = energyData?.middayProjectedAffectationMw ?: 0,
            solarProductionMwh = energyData?.solarProductionMwh ?: 0,
            solarProductionMw = energyData?.solarProductionMw ?: 0.0,
            solarPeakPowerMw = energyData?.solarPeakPowerMw ?: 0,
            previousDayMaxAffectationMw = energyData?.previousDayMaxAffectationMw ?: 0
        )
    }
}