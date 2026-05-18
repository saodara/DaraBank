# Mobile Banking App

**Best Overall Banking Interview Project**

A professional mobile banking portfolio project built with Kotlin Multiplatform and Compose Multiplatform. The app demonstrates a realistic fintech workflow: secure sign-in, account overview, spending insights, money transfer, QR payment, card controls, bill payment, savings goals, support tickets, notifications, biometric login flow, and dark mode.

This project is designed for HR screening and technical interviews. It shows that the app is not only a UI mockup, but a structured mobile product with clear state handling, validation, reusable components, and cross-platform architecture.

## Key Features

- Login and register screens with basic input validation
- Account form with email, +855 phone number, Google, Facebook, and provider sign-in entry points
- Demo JWT-style authenticated session model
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
- Firebase Firestore sync screen for portfolio data

## Core Banking Interview Features

This project covers the strongest features banks expect to see in a mobile banking portfolio app:

- Login / Register
- JWT Authentication concept with token display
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
│   └── AuthSession.kt          # Demo JWT-style session model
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

## Why This Project Is Interview-Ready

This app highlights practical banking concepts that hiring teams expect in fintech projects:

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

The current version uses local in-memory authentication so the full mobile experience can be reviewed without a backend. Firestore sync is structured as a real per-user database integration and is ready to connect to Firebase Authentication or a production API identity provider.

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
6. For production use, enable Firebase Authentication and make the signed-in Firebase user UID match the `AuthSession.userId` passed to the Firestore store. The included local auth is for portfolio/demo review only.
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

The current app prepares the login and signup experience for mobile banking users:

- Firebase email/password account using any valid email
- Phone sign-in with OTP
- Google sign-in with the native account picker
- Facebook sign-in with the native login flow
- Other provider sign-in through a secure backend session
- Biometric sign-in entry point after a saved account exists

For a real release, connect these entry points to Firebase Authentication:

1. Enable Email/Password, Phone, Google, and any supported OAuth providers in Firebase Console.
2. Add SHA-1 and SHA-256 Android fingerprints to the Firebase Android app.
3. Configure Google Sign-In with the Firebase web client ID.
4. Configure Facebook Login in Firebase Console with the Facebook app ID and app secret.
5. Use Firebase phone authentication for OTP verification.
6. Connect Google and Facebook buttons to their native provider SDK flows.
7. For Telegram or other providers, verify the provider login on your backend before creating the app session.
8. Store each user's Firestore data under `users/{firebaseAuth.uid}/banking/snapshot`.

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

## Portfolio Summary

Mobile Banking App is a cross-platform fintech demo focused on secure banking workflows, clean mobile UI, and maintainable application structure. It is suitable for showcasing mobile engineering fundamentals, fintech product understanding, and readiness to integrate with production backend services.

For a complete page-by-page explanation, see [PORTFOLIO_OVERVIEW.md](./PORTFOLIO_OVERVIEW.md).
