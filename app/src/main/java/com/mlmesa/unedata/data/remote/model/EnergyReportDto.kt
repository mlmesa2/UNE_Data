package com.mlmesa.unedata.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EnergyReportDto(
    @SerialName("message_date") val messageDate: String,
    @SerialName("report_date") val reportDate: String?,
    @SerialName("energy_data") val energyData: EnergyDataDto? = null,
    @SerialName("message_id") val messageId: Int
)