# Gym Chart

A personal workout app for Android. Plan your gym sessions, count your sets, log your weights and track your progress.

## Features

- **Profile:** name, age, height, weight and training start date.
- **Plan:** choose exercises for 13 body parts, with 2 to 4 sets each. Turn the trainer session on or off. Set cardio time in 5-minute steps.
- **Workout:** one card per body part. Tap an exercise after each set (yellow, blue, then green when done). Tap to pick the weight. Reps box, undo and a 30 or 45 second rest timer.
- **Go heavier hint:** shows when you finish all sets at the same weight on your last 3 days.
- **Muscle map:** a front and back body drawing that shows which of the 11 muscle groups you trained.
- **Progress:** weekly and monthly calendar, streaks, sets per muscle group, exercise weight graph and past days.
- **Weight:** body weight log, target weight and a Sunday weigh-in reminder.
- Light and dark mode.
- Data stays on the phone. No login and no internet needed.

## How it is built

The whole app screen is one web page, `app/src/main/assets/index.html`, shown inside an Android WebView by `MainActivity.kt`. The fonts are packed into the page, so the app works offline.

## Build and run

1. Open this folder in Android Studio and wait for Gradle sync to finish.
2. Connect an Android phone with USB debugging turned on, then press **Run**.

To make an install file: **Build → Generate App Bundles or APKs → Generate APKs**. The file is saved at `app/build/outputs/apk/debug/app-debug.apk`.

## Not built yet

- PDF export (hidden in the app for now)
- Sunday phone notification
- Music for each body part
- Play Store release build
