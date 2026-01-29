# WeatherApp (Assignment 7)

## Description
This is a simple Android weather application developed in Kotlin using Jetpack Compose.
The app fetches real-time weather data from a remote API and displays the current temperature for a selected city.

## Technologies Used
- Kotlin
- Android Studio
- Jetpack Compose
- Retrofit
- Coroutines
- MVVM architecture

## Project Structure
- data
    - model: data classes for API responses
    - remote: Retrofit API interfaces and client
    - repository: WeatherRepository for data handling
- ui.theme: Compose theme (colors, typography)
- uii: ViewModels and UI logic
- util: shared utilities
- MainActivity: application entry point

## Features
- Input field for city name
- Button to load weather data
- Display of current temperature
- Network request using Retrofit
- Background execution using Coroutines

## How to Run
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run the app on an emulator or physical device.
4. Enter a city name and press the button to load weather data.

## Notes
- The application follows MVVM architecture.
- All network operations are executed off the main thread.
- The project was developed as part of Assignment 7 for Native Mobile Development.
## Submission
This project was submitted as part of Assignment 7.