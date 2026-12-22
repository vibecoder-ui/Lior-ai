# LIOR
**Intelligence that illuminates.**

LIOR is a native Android AI companion prototype. This first milestone demonstrates the app shell, overlay-permission flow, floating orb, and an interactive assistant panel.

## Requirements
- Android Studio (or another Android Gradle build environment)
- JDK 17
- Android SDK 35
- Android 8.0 (API 26) or later

## Build
Open this folder in Android Studio and let Gradle sync. Build the `app` module.

## Run
1. Install the app on your Android phone.
2. Open LIOR.
3. Tap **Grant overlay permission** and enable **Display over other apps**.
4. Return to LIOR and tap **I've granted permission**.
5. The floating L orb appears. Tap it to open the prototype panel.

## Current limitations
- The panel is a UI prototype. It does not yet connect to an AI model.
- The orb is not yet draggable.
- Voice activation, screen understanding, persistent memory, and secure AI backend are later milestones.
- Android may restrict overlays or background services depending on device settings and battery management.

## Privacy and security
LIOR does not capture the screen or listen in the background in this milestone. Screen sharing and microphone features must be explicitly permissioned and clearly indicated. Never put a private AI API key in the Android app or a public repository; use a secure backend for production.
