package com.example.weatherapp.data.repository

import com.example.weatherapp.data.remote.RetrofitClient
import com.example.weatherapp.util.PreferenceManager

class WeatherRepository(
    private val prefs: PreferenceManager
) {

    suspend fun load(city: String): Pair<Double, List<Double>> {
        val geo = RetrofitClient.geo.search(city).results?.first()
            ?: error("City not found")

        val res = RetrofitClient.weather.forecast(
            geo.latitude,
            geo.longitude
        )

        val temp = res.current_weather.temperature
        prefs.saveTemp(temp)

        return temp to (res.daily?.temperature_2m_max?.take(3) ?: emptyList())
    }

    fun cachedTemp(): Double? = prefs.loadTemp()
}
