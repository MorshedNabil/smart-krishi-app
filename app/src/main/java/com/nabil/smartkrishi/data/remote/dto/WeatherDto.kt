package com.nabil.smartkrishi.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Weather DTOs matching the Django Weather API response structure.
 */
@Serializable
data class WeatherResponseDto(
    @SerialName("current")
    val current: CurrentWeatherDto? = null,

    @SerialName("hourly")
    val hourly: List<HourlyWeatherDto>? = emptyList(),

    @SerialName("daily")
    val daily: List<DailyWeatherDto>? = emptyList()
)

@Serializable
data class CurrentWeatherDto(
    @SerialName("time")
    val time: String? = null,

    @SerialName("temperature_2m")
    val temperature2m: Double? = null,

    @SerialName("relative_humidity_2m")
    val relativeHumidity2m: Double? = null,

    @SerialName("is_day")
    val isDay: Int? = null,

    @SerialName("rain")
    val rain: Double? = null,

    @SerialName("precipitation")
    val precipitation: Double? = null,

    @SerialName("wind_speed_10m")
    val windSpeed10m: Double? = null
)

@Serializable
data class HourlyWeatherDto(
    @SerialName("date")
    val date: String? = null,

    @SerialName("temperature_2m")
    val temperature2m: Double? = null,

    @SerialName("rain")
    val rain: Double? = null,

    @SerialName("relative_humidity_2m")
    val relativeHumidity2m: Double? = null,

    @SerialName("wind_speed_10m")
    val windSpeed10m: Double? = null,

    @SerialName("soil_temperature_0cm")
    val soilTemperature0cm: Double? = null
)

@Serializable
data class DailyWeatherDto(
    @SerialName("date")
    val date: String? = null,

    @SerialName("sunrise")
    val sunrise: String? = null,

    @SerialName("sunset")
    val sunset: String? = null,

    @SerialName("showers_sum")
    val showersSum: Double? = null,

    @SerialName("temperature_2m_max")
    val temperature2mMax: Double? = null,

    @SerialName("temperature_2m_min")
    val temperature2mMin: Double? = null,

    @SerialName("uv_index_max")
    val uvIndexMax: Double? = null
)
