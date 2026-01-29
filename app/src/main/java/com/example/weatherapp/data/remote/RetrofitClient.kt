package com.example.weatherapp.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private fun retrofit(baseUrl: String): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    val geo: GeoApi =
        retrofit("https://geocoding-api.open-meteo.com/")
            .create(GeoApi::class.java)

    val weather: WeatherApi =
        retrofit("https://api.open-meteo.com/")
            .create(WeatherApi::class.java)
}
