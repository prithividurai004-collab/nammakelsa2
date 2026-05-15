# Namma-Kelsa

Namma-Kelsa is a dignity-first labor marketplace app where customers can find daily wage skilled workers and workers can showcase their skills and manage bookings.

## Tech Stack
- **Kotlin** & **Jetpack Compose**
- **MVVM Architecture** & **Clean Architecture**
- **Hilt** for Dependency Injection
- **Navigation Compose**
- **Firebase** (Auth, Firestore, Storage)
- **Coil** for Image Loading
- **Material 3 UI**

## Project Structure
- `data/`: Local and remote data sources, repository implementations.
- `domain/`: Business logic, models, and repository interfaces.
- `presentation/`: UI screens, components, and ViewModels.
- `di/`: Hilt modules.
- `navigation/`: Navigation graph and screen definitions.

## Features Implemented
- **Splash Screen**: Animated entry.
- **Login Screen**: Phone authentication entry point.
- **Home Screen**: Search bar, popular skills, and nearby workers list.
- **Search Screen**: Skill filters and search functionality.
- **Worker Profile**: Detailed view of worker skills, rate, experience, and gallery.
- **Edit Profile**: Worker can update their professional details.
- **Work Gallery**: Upload and manage work images.
- **Availability**: Toggle work status.

## Firebase Setup Instructions
1. Create a project in [Firebase Console](https://console.firebase.google.com/).
2. Add an Android App with package name `com.example.nammakelsa`.
3. Download `google-services.json` and place it in the `app/` directory.
4. Enable **Phone Authentication** in Firebase Auth.
5. Create a **Firestore** database and **Storage** bucket.
6. Set Firestore rules to allow read/write for authenticated users.

## How to Run
1. Sync the project with Gradle files.
2. Ensure you have a device or emulator running.
3. Click the **Run** button in Android Studio.
4. The app will start with dummy data in the repository for immediate preview.

## Note
The current implementation uses dummy data in `WorkerRepositoryImpl` for demonstration purposes. Once Firebase is configured with the `google-services.json`, the app will interact with your Firestore collections.
