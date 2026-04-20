# 🌤️ Android Weather App

Modern Android weather application built using **Kotlin** and **Jetpack Compose**, following **MVVM** and **Clean Architecture** principles.

---

## 📱 Demo

👉 https://www.youtube.com/watch?v=EKoiY_iMXPE

---

## 🧠 Architecture

This project follows a clean separation of concerns:

- **Presentation Layer (UI)** → Jetpack Compose
- **ViewModel** → State management using StateFlow
- **Domain Layer** → Business logic
- **Data Layer** → Repository pattern + API abstraction

✔️ MVVM  
✔️ Clean Architecture  
✔️ Scalable and maintainable structure  

---

## ⚙️ Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- StateFlow
- Hilt (Dependency Injection)
- Retrofit (planned / extendable)

---

## ✨ Features

- City selection
- Favorite cities system
- Scrollable hourly forecast
- 7-day forecast
- Modern UI with dynamic weather display
- Local caching using SharedPreferences

---

## 📂 Project Structure

```text
app/      -> UI and ViewModels
domain/   -> Business logic
data/     -> Repository and API layer
