# Dara Bank

**Secure mobile banking built with Kotlin Multiplatform**

Dara Bank is a cross-platform mobile banking app built with Kotlin Multiplatform and Compose Multiplatform. It includes secure sign-in, account overview, spending insights, money transfer, QR payment, card controls, bill payment, savings goals, support, notifications, biometric login flow, Firebase Authentication, Firestore sync, and dark mode.

## Key Features

- Login and register screens with basic input validation
- Account form with email and phone entry points
- Firebase-ready authenticated session model
- Fingerprint / Face ID sign-in flow
- Account balance dashboard
- Money transfer flow with balance validation
- QR payment approval flow
- Beneficiary / payee management
- Transaction history
- Notification center
- Light and dark mode
- AI-ready spending insights page
- Card management with freeze/unfreeze and spending limit controls
- Bill payment for common utilities
- Loan overview and payment tracking
- Branch and ATM locator
- Savings goals with contribution tracking
- Support center with ticket creation
- Customer profile and security settings
- Shared UI code for Android, iOS, and Desktop JVM
- Real banking-style bottom navigation with a More services page
- Firebase Firestore sync screen for account data

## Core Banking Features

This project covers the strongest features expected in a modern mobile banking app:

- Login / Register
- Firebase Authentication integration
- Account balance
- Transfer money
- Transaction history
- QR Payment
- Beneficiary / Payee management
- Notifications
- Dark mode
- Fingerprint / Face ID sign-in flow

## Tech Stack

- Kotlin Multiplatform
- Compose Multiplatform
- Material 3
- Gradle Kotlin DSL
- Android target
- iOS target
- Desktop JVM target

## Project Structure

```text
composeApp/src/commonMain/kotlin/com/dara/mobilebankingapp
├── App.kt                  # App entry point, session state, feature routing
├── domain/
│   ├── BankingModels.kt        # Domain models, seed data, validation, insight helpers
│   └── AuthSession.kt          # Authenticated session model
└── ui/
    ├── components/
    │   └── UiComponents.kt     # Shared UI components used across features
    ├── screens/
    │   ├── AuthScreen.kt       # Login, register, and biometric sign-in
    │   ├── DashboardScreen.kt  # Account balance and recent activity
    │   ├── InsightsScreen.kt   # AI-ready financial insights
    │   ├── PaymentsScreen.kt   # Transfer, QR payment, and bill payment
    │   ├── BeneficiariesScreen.kt
    │   ├── CardManagementScreen.kt
    │   ├── LoansScreen.kt
    │   ├── SavingsGoalsScreen.kt
    │   ├── LocationsScreen.kt
    │   ├── MoreScreen.kt
    │   ├── ActivityScreens.kt
    │   ├── SupportScreen.kt
    │   └── SettingsScreen.kt
    ├── shell/
    │   └── BankingScaffold.kt  # Authenticated shell, header, tab navigation
    └── theme/
        └── BankingTheme.kt     # Light and dark banking color schemes
```

## Product Quality

This app highlights practical mobile banking concepts:

- Secure customer authentication flow
- Session-based user experience
- AI-ready financial insight workflow
- Balance-aware transfer validation
- Card freeze and spending limit workflow
- Bill payment workflow
- Savings goal progress tracking
- Customer support ticket workflow
- Transaction list modeling
- Notification UX
- Mobile-first Compose architecture
- Clean separation between UI, domain models, validation, and theme

## Current Scope

Dara Bank uses Firebase Authentication for email/password accounts and Firestore for per-user data sync. Phone OTP requires the native Firebase verification callback setup before production release.

Recommended next backend modules:

- Auth API: register, login, refresh token, logout
- Account API: balances and account metadata
- Transfer API: recipient validation and transfer submission
- Transaction API: paginated transaction history
- Notification API: push notification registration and alerts
- Support API: ticket creation and case status
- Insights API: AI-generated financial recommendations

## Firebase Setup

The app is prepared for Firebase Firestore on Android and iOS.

1. Open Firebase Console and create/select your Firebase project.
2. Add an Android app with this package name:

```text
com.dara.mobilebankingapp
```

3. Download `google-services.json`.
4. Place it here:

```text
composeApp/google-services.json
```

5. Enable Cloud Firestore in Firebase Console.
6. Enable Firebase Authentication and make the signed-in Firebase user UID match the `AuthSession.userId` passed to the Firestore store.
7. Run the Android app and open:

```text
More -> Database -> Sync to Firebase
```

The app writes one private user document:

```text
users/{userId}/banking/snapshot
```

`firestore.rules` rejects public access and allows only the authenticated Firebase user to read and write their own snapshot:

```text
firebase deploy --only firestore:rules
```

Do not deploy public `allow read, write: if true` rules for a real banking-style app.

## Production Auth Setup

Dara Bank prepares the login and signup experience for mobile banking users:

- Firebase email/password account using any valid email
- Phone sign-in with OTP
- Biometric sign-in entry point after a saved account exists

For a real release, connect these entry points to Firebase Authentication:

1. Enable Email/Password and Phone providers in Firebase Console.
2. Add SHA-1 and SHA-256 Android fingerprints to the Firebase Android app.
3. Use Firebase phone authentication for OTP verification.
4. Store each user's Firestore data under `users/{firebaseAuth.uid}/banking/snapshot`.

## Run Android

On Windows:

```powershell
.\gradlew.bat :composeApp:assembleDebug
```

On macOS or Linux:

```shell
./gradlew :composeApp:assembleDebug
```

## Run Desktop

On Windows:

```powershell
.\gradlew.bat :composeApp:run
```

On macOS or Linux:

```shell
./gradlew :composeApp:run
```

## Run Tests

```powershell
.\gradlew.bat :composeApp:jvmTest
```

## Summary

Dara Bank is a cross-platform fintech app focused on secure banking workflows, clean mobile UI, Firebase-backed account data, and maintainable application structure.

For a complete page-by-page explanation, see [PORTFOLIO_OVERVIEW.md](./PORTFOLIO_OVERVIEW.md).
