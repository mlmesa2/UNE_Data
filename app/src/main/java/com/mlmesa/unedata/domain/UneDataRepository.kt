package com.mlmesa.unedata.domain

import com.mlmesa.unedata.common.Result
import com.mlmesa.unedata.domain.model.EnergyData
import com.mlmesa.unedata.domain.model.EnergyStats
import kotlinx.coroutines.flow.Flow
import java.util.Date

interface EnergyRepository {
    suspend fun syncEnergyData(): Result<Unit>
    suspend fun getConsumptionData(startDate: Date, endDate: Date): Flow<List<EnergyData>>?
    suspend fun getEnergyStats(startDate: Date, endDate: Date): Flow<EnergyStats>
    suspend fun getLastEnergyData(): Flow<EnergyData>
    suspend fun hasEnergyData(): Boolean
}