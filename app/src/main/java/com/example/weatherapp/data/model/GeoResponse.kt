package com.example.weatherapp.data.model

data class GeoResponse(val results: List<GeoItem>?)
data class GeoItem(
    val latitude: Double,
    val longitude: Double,
    val name: String
)
