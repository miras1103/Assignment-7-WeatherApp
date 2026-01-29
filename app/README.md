# Assignment 7 — Weather App (Android, Kotlin)

## 📱 Description
This is a simple Android weather application developed using **Kotlin** and **Jetpack Compose**.
The app allows users to search for a city and view the current temperature and short-term forecast.
It follows the **MVVM architecture** and uses **Retrofit** for networking.

---

## ⚙️ Features
- Search weather by city name
- Display current temperature (°C / °F)
- 3-day weather forecast
- Offline cache using SharedPreferences
- Error handling for network issues
- Simple and clean UI built with Jetpack Compose

---

## 🏗 Architecture
The project follows **MVVM (Model–View–ViewModel)** architecture:

- **data** — API models and network layer
- **repository** — data access layer
- **uii** — ViewModels and UI logic
- **ui.theme** — Compose theme and styles
- **util** — local storage and helpers

---

## 🌐 API Used
- **Open-Meteo Weather API**
- **Open-Meteo Geocoding API**

---

## 🛠 Technologies
- Kotlin
- Android Studio
- Jetpack Compose
- Retrofit
- Coroutines
- SharedPreferences

---

## ▶️ How to Run
1. Open the project in Android Studio
2. Sync Gradle
3. Run the app on an emulator or physical device (API 26+)

---

## 📸 Screens
The app displays:
- City input field
- Search button
- Current temperature
- Forecast data
- Temperature unit switch (°C / °F)

---

## 👤 Author
**Name:** Miras  
**Course:** Native Mobile Development  
**Assignment:** 7
