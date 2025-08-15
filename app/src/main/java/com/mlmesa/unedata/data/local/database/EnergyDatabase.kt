package com.mlmesa.unedata.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.mlmesa.unedata.data.local.database.entities.EnergyDataEntity

@Database(
    entities = [EnergyDataEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateConverter::class)
abstract class EnergyDatabase : RoomDatabase() {

    abstract fun energyDataDao(): EnergyDataDao
}