package com.mlmesa.unedata.di

import android.content.Context
import androidx.room.Room
import com.mlmesa.unedata.data.local.database.EnergyDataDao
import com.mlmesa.unedata.data.local.database.EnergyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideEnergyDatabase(@ApplicationContext context: Context): EnergyDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            EnergyDatabase::class.java,
            "energy_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideEnergyDataDao(database: EnergyDatabase): EnergyDataDao {
        return database.energyDataDao()
    }
}