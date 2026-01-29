package com.example.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.uii.SettingsViewModel
import com.example.weatherapp.uii.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Screen() } }
    }
}

@Composable
fun Screen(
    wm: WeatherViewModel = viewModel(),
    sm: SettingsViewModel = viewModel()
) {
    var city by remember { mutableStateOf("") }
    val temp by wm.temp.collectAsState()
    val forecast by wm.forecast.collectAsState()
    val loading by wm.loading.collectAsState()
    val error by wm.error.collectAsState()
    val isC by sm.isCelsius.collectAsState()

    Column(Modifier.padding(16.dp)) {
        Text("Weather App", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("City") },
            modifier = Modifier.fillMaxWidth()
        )

        Row {
            Button(onClick = { wm.load(city) }) {
                Text("Search")
            }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { sm.toggle() }) {
                Text(if (isC) "°C" else "°F")
            }
        }

        if (loading) CircularProgressIndicator()

        temp?.let {
            Text("Now: ${"%.1f".format(it)} ${if (isC) "°C" else "°F"}")
        }

        if (forecast.isNotEmpty()) {
            Text("3-day max:")
            forecast.forEach {
                Text("• ${"%.1f".format(it)}")
            }
        }

        error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}
