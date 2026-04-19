# mvldev-assignment-b5-a0-6b-dc-f6-4f-14-38-AndroidDev-Yatishkumar-Omkarappa

# Booking — Cab Ride Booking App

Booking is an Android application that allows users to book cab rides by selecting pickup and drop-off locations on an interactive map. The app also fetches real-time air quality information based on the user's current location, giving riders environmental context before they travel.

![App Demo](screenshot/book_demo.gif)

---

## Features

### Location Permission
On launching the app for the first time, the user is prompted to grant location permission. Once granted, the app fetches the device's current location and centers the map accordingly.

### Home Screen
The Home Screen is the primary screen of the app. It displays an interactive Google Map centered on the user's current location. From here the user can:
- View their current location as a marker on the map
- Select a **From** location (pickup point)
- Select a **To** location (drop-off point)
- Proceed to book a ride once both locations are selected

The screen also displays the current **air quality index (AQI)** for the user's location, fetched in the background on launch.

### Nickname Screen
A dedicated screen that allows users to assign a custom nickname to a saved location. This makes it easier to identify frequently used pickup or drop-off points without having to read full addresses. The nickname is associated with the location and displayed across the app wherever that location appears.

### Booking Screen
The Booking Screen presents a summary of the selected ride — the From location, To location, and their respective nicknames if assigned. The user can review the details and confirm the booking. The `/books`  and `/history` API call on this screen is handled via a **stub**, returning mock data to simulate a real booking response during development.

---

## Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Architecture | Clean Architecture + MVVM |
| Dependency Injection | Hilt |
| Networking | Retrofit + OkHttp |
| Maps | Google Maps SDK for Android |
| Location | Google Play Services — FusedLocationProviderClient |
| Air Quality | Remote API via Retrofit |
| Mocking | Stubs for `/books` and `/history` API calls |

---

## Architecture

The app follows **Clean Architecture** principles with a clear separation of concerns across three layers.

**Presentation Layer** contains the Composable screens and ViewModels. Each screen has its own ViewModel that exposes a UI state as a `StateFlow`. The screen observes this state and recomposes reactively. The ViewModel delegates all business operations to Use Cases and never directly accesses data sources.

**Domain Layer** is pure Kotlin with no Android or framework dependencies. It contains the business models, repository interfaces, and use cases. Each use case represents a single business operation such as fetching the current location, resolving air quality data, or confirming a booking.

**Data Layer** handles all data operations. It contains Retrofit API interfaces, request and response DTOs, and repository implementations. DTOs are mapped to domain models at the data layer boundary so that no serialization annotations leak into the domain or presentation layers. The repository implementation is the single place in the codebase where exceptions are caught and wrapped into `Result` types, keeping all layers above it free of try-catch blocks.

---

## Stubs

The `/books` and `/history` endpoint is currently backed by a **stub implementation**. We can enable or disable stubs from geadle file. Instead of making a real network call, the stub returns a hardcoded mock response that simulates a successful booking. This allows the Booking Screen to be developed and tested independently of a live backend. Swapping the stub for a real Retrofit implementation requires no changes outside the data layer.

---

## Project Structure

```
└── com
    └── yatish
        └── booking
            ├── data
            │    ├── extension
            │    ├── remote
            │    └── repository
            ├── di
            │    ├── book
            │    ├── location
            │    └── network
            ├── domain
            │    ├── model
            │    ├── repository
            │    └── usecase
            └── presentation
                ├── BookingApp.kt
                ├── MainActivity.kt
                ├── navigation
                ├── screen
                └── theme

```
---

Android test 
https://www.notion.so/mvlchain/MVL-Android-Test-Paper-30bd814b821b80f199defaa238c66405?source=copy_link
