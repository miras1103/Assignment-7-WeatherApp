package com.example.weatherapp.data.model

data class WeatherResponse(
    val current_weather: CurrentWeather,
    val daily: Daily?
)

data class CurrentWeather(
    val temperature: Double
)

data class Daily(
    val time: List<String>,
    val temperature_2m_max: List<Double>
)
