package com.example.weatherapp.uii

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.repository.WeatherRepository
import com.example.weatherapp.util.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = PreferenceManager(app)
    private val repo = WeatherRepository(prefs)

    val loading = MutableStateFlow(false)
    val error = MutableStateFlow<String?>(null)
    val temp = MutableStateFlow<Double?>(null)
    val forecast = MutableStateFlow<List<Double>>(emptyList())

    fun load(city: String) {
        viewModelScope.launch {
            loading.value = true
            error.value = null
            try {
                val (t, f) = repo.load(city)
                temp.value = t
                forecast.value = f
            } catch (e: Exception) {
                temp.value = repo.cachedTemp()
                error.value = "Offline / city not found"
            } finally {
                loading.value = false
            }
        }
    }
}
// core weather loading logic
