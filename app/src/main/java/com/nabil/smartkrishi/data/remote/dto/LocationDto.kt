package com.nabil.smartkrishi.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Network DTO matching the nested location response structure from the backend API.
 */
@Serializable
data class DivisionDto(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("districts")
    val districts: List<DistrictDto>? = emptyList()
)

@Serializable
data class DistrictDto(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("villages")
    val villages: List<VillageDto>? = emptyList()
)

@Serializable
data class VillageDto(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String
)
