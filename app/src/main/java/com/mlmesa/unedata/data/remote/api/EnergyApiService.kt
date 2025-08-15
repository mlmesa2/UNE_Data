package com.mlmesa.unedata.data.remote.api

import com.mlmesa.unedata.data.remote.model.EnergyReportDto
import retrofit2.Response
import retrofit2.http.GET

interface EnergyApiService {
    @GET("/report/data.json")
    suspend fun getEnergyData(): Response<List<EnergyReportDto>>
}