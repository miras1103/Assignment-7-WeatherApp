package com.example.weatherapp.uii

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.weatherapp.util.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow

class SettingsViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = PreferenceManager(app)
    val isCelsius = MutableStateFlow(prefs.isCelsius())

    fun toggle() {
        prefs.toggleUnit()
        isCelsius.value = prefs.isCelsius()
    }
}
