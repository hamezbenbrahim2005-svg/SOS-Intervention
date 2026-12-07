# Java conversion notes

- Converted all application Kotlin source files to Java: `MainActivity`, `DetailActivity`, `Expert`, `ExpertData`, and `ExpertAdapter`.
- Converted the sample local unit test and Android instrumentation test to Java.
- Added `ExpertIntentContract.java` to keep the intent-extra names shared and stable between the main and detail screens.
- Kept Android resources, layouts, manifest, and Gradle configuration intact. The `.gradle.kts` files are Gradle's Kotlin-based build-script DSL; they are not Kotlin application source code and do not require the app to be written in Kotlin.
- The original behavior and existing UI resources were retained.

The project has not been verified with a full Android Gradle build in this environment. Open it in Android Studio, sync Gradle, then run the app on an emulator/device before treating the conversion as build-verified.
