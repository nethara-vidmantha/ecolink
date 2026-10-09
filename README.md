# EcoLink — Initialized Mobile Project Template

This folder (`initialized/`) contains the **clean, freshly generated baseline Android project** as it looks right after a developer clicks **"New Project" (Empty Activity with Jetpack Compose)** in Android Studio.

---

## 🎯 Purpose

In software development and university group projects:
1. **Commit 1**: The developer initializes the base mobile application (Gradle setup, Material 3 theme, base `MainActivity`).
2. **Commit 2**: The developer implements and commits the **Authentication Feature** (`ECO-21` Create Account & `ECO-22` Login Screens).

---

## 📁 Initialized Project Structure
```
initialized/
├── build.gradle.kts           # Root Gradle build script (Kotlin 2.1.0, AGP 8.7.3)
├── settings.gradle.kts        # Root settings with plugins and app module
├── gradle.properties          # AndroidX flags & memory settings
├── gradle/wrapper/            # Gradle 8.9 wrapper configuration
├── app/
│   ├── build.gradle.kts       # App module dependencies (Compose BOM 2024.12, Navigation)
│   └── src/main/
│       ├── AndroidManifest.xml # Base application manifest with internet permission
│       ├── res/values/        # strings.xml, colors.xml, themes.xml
│       └── java/com/ecolink/app/
│           ├── MainActivity.kt # Fresh base screen ("Project Initialized")
│           └── ui/theme/      # Base Color.kt, Theme.kt, Type.kt
└── GIT_COMMIT_WORKFLOW.md     # Step-by-step Git commit sequence
```

For the step-by-step commit commands, see `GIT_COMMIT_WORKFLOW.md`.
