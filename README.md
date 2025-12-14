# CarDoctor - Smart Car Maintenance and Repair Services Application

## Overview

CarDoctor is a comprehensive Android mobile application designed to revolutionize the way car owners manage their vehicle maintenance and repair services. This application provides an intuitive platform for users to book car repair services, locate nearby service centers, and manage their vehicle information seamlessly. The project leverages modern Android development practices and integrates cutting-edge technologies such as OCR (Optical Character Recognition) for vehicle identification and Google Maps for location-based services.

This is an academic project developed as part of my software engineering studies, where I personally designed, developed, and implemented all features from scratch.

---

## Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Architecture](#architecture)
- [Installation](#installation)
- [Configuration](#configuration)
- [Project Structure](#project-structure)
- [Screenshots](#screenshots)
- [Technical Implementations](#technical-implementations)
- [Future Enhancements](#future-enhancements)
- [Collaboration](#collaboration)
- [Contact](#contact)
- [License](#license)

---

## Features

### Authentication and Security
- Secure user registration and login system powered by Firebase Authentication
- Email and password-based authentication with validation
- Password recovery functionality via email
- OTP (One-Time Password) verification for enhanced security
- Session management and secure user data storage using Firebase Firestore

### Vehicle Management
- Multi-brand car selection supporting major manufacturers (BMW, Mercedes, Audi, Ford, Chevrolet, Hyundai, GMC, Cadillac, Chrysler, Dodge, and more)
- OCR-powered chassis number recognition using Google Vision API
- OCR-powered license plate (immatriculation) recognition
- Image cropping functionality for accurate OCR processing
- Vehicle information validation system
- Local storage for persisting selected vehicle data

### Service Booking System
- Multiple repair service categories:
  - Steering Repair
  - Battery Repair
  - Car Engine Repair
  - Car Wash
- Appointment scheduling and reservation management
- Service booking confirmation and tracking
- Payment integration with multiple payment methods
- Add and manage payment cards

### Location Services
- Google Maps integration for service center location
- Real-time GPS location tracking
- Location search functionality with geocoding
- Interactive map with marker placement
- Location permission handling and validation
- Address resolution from coordinates (reverse geocoding)

### User Interface and Experience
- Modern Material Design implementation
- Smooth onboarding screens for first-time users
- Custom bottom navigation using MeowBottomNavigation library
- Lottie animations for enhanced visual feedback
- Dark mode support with preference persistence
- Custom splash screen with branding
- Progress indicators and loading states
- Custom dialogs for user interactions

### Network and Connectivity
- Real-time network connectivity monitoring
- Automatic network change detection using BroadcastReceiver
- User-friendly offline state handling with retry functionality
- Internet connection status alerts

### Additional Features
- Multi-language support (Arabic and English)
- Custom status bar color management
- Form validation utilities
- Local data persistence using SharedPreferences

---

## Technologies Used

### Programming Language
| Technology | Purpose |
|------------|---------|
| Java | Primary development language |
| XML | UI layouts and resources |

### Android SDK and Libraries
| Library/SDK | Version | Purpose |
|-------------|---------|---------|
| Android SDK | 34 (Target) / 21 (Min) | Core Android development |
| AndroidX AppCompat | 1.6.1 | Backward compatibility |
| Material Design Components | 1.8.0 | UI components |
| ConstraintLayout | 2.1.4 | Flexible layouts |
| AndroidX Activity | 1.8.0 | Activity management |
| AndroidX Browser | 1.3.0 | Custom tabs support |

### Firebase Services
| Service | Version | Purpose |
|---------|---------|---------|
| Firebase Authentication | 21.0.1 | User authentication |
| Firebase Firestore | 24.0.0 | Cloud database |

### Google Services
| Service | Version | Purpose |
|---------|---------|---------|
| Google Maps SDK | 18.2.0 | Maps and location |
| Google Vision API | 20.1.3 | OCR functionality |
| Play Services | - | Google integrations |

### Third-Party Libraries
| Library | Version | Purpose |
|---------|---------|---------|
| MeowBottomNavigation | 1.2.0 | Custom bottom navigation |
| Lottie | 6.0.0 | Animations |
| Android Image Cropper | 2.8.0 | Image cropping for OCR |

### Development Tools
| Tool | Purpose |
|------|---------|
| Android Studio | IDE |
| Gradle | Build system |
| Git | Version control |

---

## Architecture

The application follows a modular architecture pattern with clear separation of concerns:

```
com.example.cardoctor/
├── Activities/
│   ├── SplashScreen.java
│   ├── GetStarted.java
│   ├── Login.java
│   ├── Register.java
│   ├── ForgotPassword.java
│   ├── OTP_Verification.java
│   ├── SelectCar.java
│   ├── SearchModel.java
│   ├── CarInfo.java
│   ├── GetLocation.java
│   └── Main.java
├── Fragments (menu_frags)/
│   ├── HomeFrag.java
│   ├── ServicesFrag.java
│   ├── PaymentFrag.java
│   ├── SettingsFrag.java
│   ├── ReservationFrag.java
│   ├── BookAppointmentFrag.java
│   ├── AddCardFrag.java
│   ├── PaymentMethod.java
│   └── SuccessPaymentFrag.java
├── Helpers/
│   ├── User.java
│   └── LocalStorage.java
├── Utility/
│   ├── Common.java
│   ├── FieldValidator.java
│   ├── CarInfoValidator.java
│   ├── NetworkChangeListener.java
│   ├── DarkModePrefManager.java
│   ├── ProgressBar.java
│   └── StatusBarColorUtil.java
└── Adapters/
    └── RecyclerViewAdapter.java
```

---

## Installation

### Prerequisites
- Android Studio Arctic Fox or later
- JDK 8 or higher
- Android SDK 34
- Google Play Services
- Firebase account

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/chouaib-saad/CarDoctor.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory

3. **Configure Firebase**
   - Create a new Firebase project at [Firebase Console](https://console.firebase.google.com/)
   - Add an Android app with package name `com.example.cardoctor`
   - Download `google-services.json` and place it in the `app/` directory
   - Enable Authentication (Email/Password) in Firebase Console
   - Enable Firestore Database

4. **Configure Google Maps API**
   - Obtain a Google Maps API key from [Google Cloud Console](https://console.cloud.google.com/)
   - Add your API key to `local.properties`:
     ```properties
     MAPS_API_KEY=your_api_key_here
     ```

5. **Build and Run**
   ```bash
   ./gradlew assembleDebug
   ```
   Or use Android Studio's Run button

---

## Configuration

### Environment Variables
Create or update `local.properties` in the root directory:

```properties
sdk.dir=/path/to/android/sdk
MAPS_API_KEY=your_google_maps_api_key
```

### Firebase Configuration
Ensure `google-services.json` is properly configured with:
- Authentication enabled
- Firestore database rules configured
- Proper SHA-1 fingerprint added

---

## Project Structure

```
CarDoctor/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/cardoctor/
│   │   │   ├── res/
│   │   │   │   ├── layout/          # XML layouts
│   │   │   │   ├── drawable/        # Icons and drawables
│   │   │   │   ├── values/          # Strings, colors, styles
│   │   │   │   ├── anim/            # Animations
│   │   │   │   ├── font/            # Custom fonts
│   │   │   │   └── raw/             # Raw resources (Lottie)
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle
│   └── google-services.json
├── gradle/
├── build.gradle
├── settings.gradle
└── README.md
```

---

## Technical Implementations

### OCR Implementation
The application utilizes Google Vision API for text recognition:
- Chassis number extraction from vehicle documentation
- License plate number recognition
- Pattern matching using regex for accurate data extraction
- Image cropping integration for improved accuracy

### Network Monitoring
Real-time connectivity monitoring using BroadcastReceiver:
- Automatic detection of network state changes
- Custom dialog display for offline states
- Retry mechanism with visual feedback
- Graceful handling of connectivity issues

### Location Services
Comprehensive location handling:
- Runtime permission management
- GPS provider validation
- Geocoding and reverse geocoding
- Interactive map marker placement

### Security Measures
- Input validation on all forms
- Secure Firebase Authentication
- Protected API keys using Secrets Gradle Plugin
- ProGuard configuration for release builds

---

## Future Enhancements

- Push notifications for service reminders
- In-app chat with service providers
- Service history tracking
- Rating and review system
- Multiple vehicle management
- Integration with payment gateways
- Mechanic/Service provider portal
- Real-time service tracking

---

## Collaboration

I welcome collaborators who are interested in enhancing this project. If you would like to contribute to the development of CarDoctor, please feel free to:

1. Fork the repository
2. Create a feature branch
3. Submit a pull request

Areas where collaboration is particularly welcome:
- UI/UX improvements
- Additional language support
- New service integrations
- Performance optimizations
- Testing and bug fixes

---

## Contact

**Developer:** Chouaib Saad

- **Email:** choiyebsaad2000@gmail.com
- **Portfolio:** [https://chouaib-saad.vercel.app/](https://chouaib-saad.vercel.app/)
- **GitHub:** [https://github.com/chouaib-saad](https://github.com/chouaib-saad)

---

## License

Copyright 2024 Chouaib Saad. All Rights Reserved.

This project is developed for academic purposes. Unauthorized copying, modification, or distribution of this software, via any medium, is strictly prohibited without explicit permission from the author.

---

Made with dedication by Chouaib Saad
