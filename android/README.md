# SolarView Android App

Full-stack solar monitoring app matching the SolarView UI design.

## Screens

1. **Welcome** – onboarding with solar home background  
2. **Dashboard** – Monitoring System with current power + bottom nav  
3. **Analytics** – gauge, weekly summary, production trend chart  

## Requirements

- JDK 17+
- Android SDK (API 35)
- Android Studio (recommended) **or** command-line Gradle

## Open in Android Studio (APK)

1. Open **Android Studio**
2. **File → Open** → select this folder:  
   `SOLAR APP/android`
3. Wait for Gradle sync
4. Click **Run** (green play) on an emulator/device  
   **or** **Build → Build Bundle(s) / APK(s) → Build APK(s)**

APK output:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

## Build APK from terminal

```powershell
cd "C:\Users\hp\Desktop\GENERAL-IOT\SOLAR APP\android"
.\gradlew.bat assembleDebug
```

Install:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

## Backend API (optional)

The app works offline with built-in mock data. To use the live API:

```powershell
cd "C:\Users\hp\Desktop\GENERAL-IOT\SOLAR APP\backend"
npm install
npm start
```

API: `http://localhost:3001/api/dashboard`  
Emulator uses `http://10.0.2.2:3001/` automatically.

## Stack

- Kotlin + Jetpack Compose
- Navigation Compose
- Retrofit (API)
- Coil (images)
- Node/Express backend
