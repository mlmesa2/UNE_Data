package com.mlmesa.unedata.data.local.database

import androidx.room.*
import com.mlmesa.unedata.data.local.database.entities.EnergyDataEntity
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface EnergyDataDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEnergyData(energyData: List<EnergyDataEntity>)

    @Query("SELECT * FROM energy_data ORDER BY messageDate DESC")
    fun getAllEnergyData(): Flow<List<EnergyDataEntity>>

    @Query("SELECT * FROM energy_data WHERE messageDate BETWEEN :startDate AND :endDate ORDER BY messageDate ASC")
    fun getEnergyDataByDateRange(startDate: Date, endDate: Date): Flow<List<EnergyDataEntity>>

    @Query("SELECT AVG(COALESCE(peakProjectedDeficitMw, 0)) FROM energy_data WHERE messageDate BETWEEN :startDate AND :endDate")
    suspend fun getAverageDeficit(startDate: Date, endDate: Date): Double?

    @Query("SELECT AVG(COALESCE(peakProjectedAvailabilityMw, availabilityMw, 0)) FROM energy_data WHERE messageDate BETWEEN :startDate AND :endDate")
    suspend fun getAverageCapacity(startDate: Date, endDate: Date): Double?

    @Query("SELECT AVG(COALESCE(peakProjectedDemandMw, demandMw, 0)) FROM energy_data WHERE messageDate BETWEEN :startDate AND :endDate")
    suspend fun getAverageDemand(startDate: Date, endDate: Date): Double?

    @Query("SELECT AVG(COALESCE(solarProductionMw, 0)) FROM energy_data WHERE messageDate BETWEEN :startDate AND :endDate")
    suspend fun getAverageSolarProduction(startDate: Date, endDate: Date): Double?

    @Query("DELETE FROM energy_data")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM energy_data")
    suspend fun getDataCount(): Int

    @Query("SELECT * FROM energy_data ORDER BY messageId DESC LIMIT 1")
    suspend fun getLastEnergyData(): EnergyDataEntity?
}