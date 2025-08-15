package com.mlmesa.unedata.di

import com.mlmesa.unedata.data.local.database.EnergyDataDao
import com.mlmesa.unedata.data.remote.RetrofitUneDataNetwork
import com.mlmesa.unedata.data.remote.UneDataNetworkDataSource
import com.mlmesa.unedata.data.repository.EnergyRepositoryImp
import com.mlmesa.unedata.domain.EnergyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideEnergyRepository(
        api: UneDataNetworkDataSource,
        energyDao: EnergyDataDao
    ): EnergyRepository {
        return EnergyRepositoryImp(api, energyDao)
    }

}