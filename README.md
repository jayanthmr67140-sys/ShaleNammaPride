# 🏫 Shale Namma Pride (ಶಾಲೆ ನಮ್ಮ ಹೆಮ್ಮೆ)

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-blue.svg?logo=kotlin)](http://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Compose-1.5.0-success.svg?logo=android)](https://developer.android.com/jetpack/compose)
[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com)
[![License](https://img.shields.io/badge/License-MIT-orange.svg)](LICENSE)

**Shale Namma Pride** ("Our School, Our Pride") is a modern Android application built to bridge the gap between students, alumni, and educational institutions. It provides a seamless platform for school updates, event tracking, and community building.

---

## ✨ Features

- **Modern UI/UX:** Fully built using **Jetpack Compose** for a reactive, smooth, and declarative user interface.
- **State Management:** Robust architecture ensuring UI feedback logic and state states are handled flawlessly.
- **Event Dashboard:** Real-time updates on school events, sports meets, and academic schedules.
- **Alumni Network:** Connect with past students and build a strong mentorship community.
- **Automated Testing:** High test coverage utilizing modern automated testing frameworks for Compose.
- **Eco-Friendly Initiatives Tracker:** Includes a specialized module for tracking campus environmental efforts (e.g., water conservation and resource management).

---

## 🛠 Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Architecture:** MVVM (Model-View-ViewModel) with Clean Architecture principles
- **Asynchronous Programming:** Kotlin Coroutines & Flow
- **Dependency Injection:** Hilt / Dagger
- **Networking:** Retrofit2 & OkHttp
- **Local Storage:** Room Database / DataStore
- **Testing:** JUnit4, MockK, Espresso, and Compose Testing libraries

---

## 📂 Project Structure

```text
ShaleNammaPride/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/jayanthmr67140/shalenammapride/
│   │   │   │   ├── core/           # Core utilities, extensions, and design system
│   │   │   │   ├── data/           # Repositories, local DB, and network sources
│   │   │   │   ├── domain/         # Use cases and business logic
│   │   │   │   ├── presentation/   # ViewModels, UI State, and Compose Screens
│   │   │   │   └── MainActivity.kt
│   │   │   └── AndroidManifest.xml
│   │   └── test/                   # Unit tests
│   │   └── androidTest/            # UI and Integration tests
│
├── build.gradle.kts                # Project-level Gradle config
├── settings.gradle.kts             # Settings and module inclusions
└── README.md                       # Project documentation
