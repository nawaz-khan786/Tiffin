# Tiffin – Android Developer Intern Assignment

## What I Cut and Why

To complete the core requirements within the available time, I prioritised the main user journey and kept the implementation simple.

- **Backend Integration:** Used a local JSON asset instead of a backend API, as the assignment required approximately 12 kitchens.
- **Real Payment Gateway:** Implemented a demo purchase flow without integrating a real payment SDK, as instructed.
- **Order Placement and Delivery Tracking:** Deferred these features to keep the focus on kitchen discovery, details, and subscription.
- **Advanced Analytics:** Used Logcat-based analytics instead of a third-party analytics platform.

## Project Overview

Tiffin is a Kotlin-based Android application built using Jetpack Compose. It allows users to explore tiffin kitchens, view kitchen details and weekly menus, and access a demo subscription paywall.

### Main Features

- Kitchen listing with 12 sample kitchens.
- Search kitchens by name, cuisine, and area.
- Kitchen details and weekly menu.
- Subscription paywall showing ₹1 today and ₹249/month after 24 hours.
- Demo purchase flow with persistent purchase status.
- Paywall appears on the third app launch and whenever the user taps Subscribe.
- After a successful demo purchase, the paywall is not shown again.
- Local JSON data and DataStore preferences.
- Logcat-based analytics events.

### Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- ViewModel
- Kotlin Coroutines and StateFlow
- DataStore Preferences
- Local JSON assets

## Task 2 – Fix Agent Code

The provided code had four major problems:

### 1. Mutable List Is Not Observable Compose State

**Problem:** `mutableListOf()` does not automatically notify Compose when its contents change.

**Solution:** Use `StateFlow` in the ViewModel and collect it in the UI.

### 2. Unstable LaunchedEffect Key

**Problem:** Using `items` as the effect key can cause unnecessary effect restarts because a new list is created during recomposition.

**Solution:** Use a stable key, such as `vm`, and control loading from the ViewModel.

### 3. Blocking Network Call on Main Thread

**Problem:** `URL.readText()` performs blocking work and can freeze the UI.

**Solution:** Perform network operations on `Dispatchers.IO`, preferably through a repository.

### 4. Hardcoded Secret API Key

**Problem:** A secret key included in an Android APK can be extracted.

**Solution:** Keep secret keys on a secure backend and let the Android app communicate with that backend.

**Recommended architecture:**

`Composable UI → ViewModel → Repository → Backend API`

## Task 3 – Release Note

### Tiffin v1.0.0

**What's New**

- Explore a collection of tiffin kitchens.
- Search kitchens by name, cuisine, and area.
- View kitchen information and weekly menus.
- Access a simple subscription paywall.
- Demo purchase status is saved locally.
- Improved UI with a clean and user-friendly design.

### Manual Testing Before Release

The following checks were performed:

- Opened the app and verified kitchen listing.
- Checked kitchen search functionality.
- Opened kitchen details and verified weekly menu.
- Tested the Subscribe and demo purchase flow.
- Checked that purchase status persists after closing and reopening the app.
- Tested screen rotation.
- Checked Logcat analytics events.
- Installed and opened the debug APK on a physical Android 15 device.

### Potential Production Failure

A likely failure is stale or unavailable kitchen data. If the app later depends on a network API, users may see outdated information or loading failures.

**Proactive detection:**
- Monitor crashes and API failures.
- Add error logging and retry handling.
- Monitor loading failures and data freshness.

### Rollback Plan

If a serious issue occurs during an 11 PM release:

1. Stop the rollout immediately.
2. Review crash reports and logs.
3. Identify the affected functionality.
4. Roll back to the last stable version.
5. Verify the stable release and prepare a tested hotfix.

### Next Three Features

1. **Flexible Subscription:** Allow users to pause, resume, or skip subscriptions during travel or leave.
2. **Daily Meal Availability:** Allow kitchen owners to update daily meals and sold-out status.
3. **Group Tiffin Orders:** Enable office and hostel users to combine their orders.

## Task 4 – AI Usage Disclosure

### AI Tool Used

ChatGPT.

### AI Contribution

100% of the production code was generated with AI assistance.

I used conversational, step-by-step instructions to guide the AI during project development and implementation.

### Actual AI Error Identified and Fixed

During development, the generated `PaywallScreen.kt` used `Locale.getDefault()` inside a Compose context, which triggered the `NonObservableLocale` lint warning.

I identified the issue by running:

```bash
.\gradlew.bat lint
```

I replaced `Locale.getDefault()` with `Locale.US`, added the required import, and ran lint again.

The build completed successfully.

### Manual Work and Verification

Although the production code was AI-generated, I manually performed build and testing verification.

Commands executed:

```bash
.\gradlew.bat clean
.\gradlew.bat check
.\gradlew.bat lint
.\gradlew.bat test
.\gradlew.bat assembleDebug
```

I also:
- Located and transferred the debug APK.
- Installed the APK on a physical Android device.
- Opened the app and checked its main functionality.
- Verified the purchase persistence and screen rotation behaviour.

## Build and Run

1. Open the project in Android Studio.
2. Allow Gradle Sync to complete.
3. Run the app on an Android device or emulator.

To build the debug APK:

```bash
.\gradlew.bat assembleDebug
```

The generated APK is located at:

`app/build/outputs/apk/debug/app-debug.apk`

## Project Status

The app has been built, the debug APK has been installed on a physical Android 15 device, and the main application flow has been tested.