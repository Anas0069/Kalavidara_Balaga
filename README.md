# Kalavidara-Balaga

**Kalavidara-Balaga (Artists' Alliance)** is an Android application acting as a digital marketplace to connect traditional Karnataka folk artist troupes with customers, event managers, and cultural organizers.

This document outlines the actual structure and implementation details of the codebase. For detailed product specifications, design goals, and database schemas, please refer to the [PRODUCT_SPEC.md](./PRODUCT_SPEC.md).

## Technology Stack

* **UI Framework:** Jetpack Compose (Single-Activity Architecture)
* **Language:** Kotlin
* **Backend Services:** Firebase (Firestore, Authentication, Storage, Analytics)
* **Networking:** Retrofit2 & OkHttp (for external API integrations)
* **Image Loading:** Coil

## Project Structure

The project follows a standard Android app structure using Kotlin and Jetpack Compose. Most of the core functionality is contained within the `app` module.

```text
app/src/main/kotlin/com/kalavidara/balaga/
├── MainActivity.kt
├── data/
│   ├── models/
│   │   └── Models.kt
│   ├── remote/
│   │   ├── ApiService.kt
│   │   └── RetrofitClient.kt
│   └── repository/
│       └── ApiRepository.kt
└── ui/
    └── theme/
        └── Theme.kt
```

### 1. UI Layer (`MainActivity.kt`)
Currently, the entire presentation layer is consolidated in `MainActivity.kt`. It contains over 4000 lines of code and handles:
* **Jetpack Navigation Component (`NavHost`):** Manages routing across ~19 destinations including Splash, Login, Registration, Customer/Artist Dashboards, Bookings, Gallery, and Chat screens.
* **Jetpack Compose Screens:** UI definitions for all the individual screens and reusable composable components.
* **Firebase Integration (`FirestoreRepository`):** A repository singleton defined inside `MainActivity.kt` that directly interfaces with:
  * **Firebase Auth:** Handles user authentication (login/signup) and manages `UserRole` (Artist vs Customer).
  * **Firestore Database:** Listens to artists' data, user roles, bookings/inquiries, and real-time chat messages.
  * **Firebase Storage:** Manages uploads for artists' gallery images.
* **Mock Data (`SampleData`):** A fallback data source populated with rich default mock data of artists across various art forms (Dollu Kunitha, Yakshagana, Veeragase, etc.) if Firestore returns empty.

### 2. Data Layer (`data/`)

* **`models/Models.kt`:** 
  Defines the core domain data classes such as `UserRole`, `AppUser`, `Artist`, `BookingInquiry`, `CustomerReview`, `ArtistInquiry`, and `ChatMessage`.

* **`remote/ApiService.kt` & `remote/RetrofitClient.kt`:**
  Provides a Retrofit-based networking interface configured to communicate with REST APIs. Includes routes for `/auth`, `/artists`, and `/bookings`. Although the app heavily relies on Firebase directly via `MainActivity.kt`, this Retrofit setup facilitates integration with any custom backend (e.g., Node.js or MySQL).

* **`repository/ApiRepository.kt`:**
  A repository wrapper around `ApiService` to handle Retrofit API calls efficiently. 

### 3. Theme Layer (`ui/theme/`)

* **`Theme.kt`:** 
  Contains standard Jetpack Compose Material 3 theme definitions, typography, and color schemes customized for the app.

## Key Features Implemented

* **Role-Based Authentication:** Distinct user journeys for "Customers" and "Artists".
* **Real-time Chat:** Listeners attached to Firestore collections for booking-related chat messaging.
* **Artist Discovery:** Customers can browse through a catalog of traditional artists, filter by category/art form, view rich profiles with galleries, and send booking inquiries.
* **Artist Dashboard:** Artists can manage their profile, accept/reject booking inquiries, and update their media gallery.
* **Rich UI Styling:** Employs beautiful gradients, Canvas drawing (cultural backdrops), and polished Material 3 components.

## Getting Started

1. **Firebase Configuration:** Ensure the `google-services.json` is correctly set up in the `app/` directory and Firebase Auth (Email/Password), Firestore, and Storage are enabled in your Firebase console.
2. **Build the project:** Open in Android Studio and build the project using Gradle.
3. **Run the app:** Deploy to an Android emulator or a physical device running API level 26 or above.
