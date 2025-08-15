package com.mlmesa.unedata.data.remote

import com.mlmesa.unedata.common.Result
import com.mlmesa.unedata.data.remote.api.EnergyApiService
import com.mlmesa.unedata.data.remote.model.EnergyReportDto
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.jvm.java

private const val UNE_DATA_URL = "https://roig.is-a.dev"

interface UneDataNetworkDataSource {
    suspend fun getUneData(): Result<List<EnergyReportDto>>
}

@Singleton
class RetrofitUneDataNetwork @Inject constructor(
    networkJson: Json,
    okhttpCallFactory: dagger.Lazy<okhttp3.Call.Factory>
): UneDataNetworkDataSource {

    private val networkApi = Retrofit.Builder()
        .baseUrl(UNE_DATA_URL)
        .callFactory { okhttpCallFactory.get().newCall(it)  }
        .addConverterFactory(ScalarsConverterFactory.create())
        .addConverterFactory(networkJson.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(EnergyApiService::class.java)

    override suspend fun getUneData(): Result<List<EnergyReportDto>> = safeApiCall {
        networkApi.getEnergyData()
    }
}