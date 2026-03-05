# Calculator Android App (Kotlin)
## Calculator Android App (Kotlin)

![Calculator screenshot](CALCULATOR.png)

A minimal Android calculator app implemented in Kotlin. This project mirrors the structure and Gradle configuration of the Business Card app so it can be opened and run in Android Studio the same way.

## Features

- Simple two-number calculator supporting add, subtract, multiply and divide.
- Large, accessible buttons and clear result display.
- Minimal, single-activity design.

## Project structure (important files)

- `build.gradle.kts` – Root Gradle configuration.
- `settings.gradle.kts` – Project setup.
- `app/build.gradle.kts` – Android app module configuration (Kotlin + XML layout).
- `app/src/main/AndroidManifest.xml` – Application manifest.
- `app/src/main/java/com/example/calculator/MainActivity.kt` – Main Activity written in Kotlin.
- `app/src/main/res/layout/activity_main.xml` – Main screen layout (calculator UI).
- `app/src/main/res/values/strings.xml` – Text values.

## How to open and run

1. Open Android Studio.
2. Choose "Open an existing project" and select the `CALCULATOR-APP` folder.
3. Let Android Studio download Gradle dependencies and index the project.
4. Run the `app` configuration on a device or emulator.

## Notes

This project intentionally mirrors the Business Card app's Gradle and SDK settings so both projects can be opened with the same environment.
