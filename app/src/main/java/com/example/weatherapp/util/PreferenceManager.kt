package com.example.weatherapp.util

import android.content.Context

class PreferenceManager(context: Context) {

    private val prefs =
        context.getSharedPreferences("weather_prefs", Context.MODE_PRIVATE)

    fun saveTemp(temp: Double) {
        prefs.edit().putFloat("temp", temp.toFloat()).apply()
    }

    fun loadTemp(): Double? =
        if (prefs.contains("temp")) prefs.getFloat("temp", 0f).toDouble() else null

    fun isCelsius(): Boolean =
        prefs.getBoolean("celsius", true)

    fun toggleUnit() {
        prefs.edit().putBoolean("celsius", !isCelsius()).apply()
    }
}
