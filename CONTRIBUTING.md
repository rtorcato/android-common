# Contributing

Thanks for your interest in `android-common`. It's a Jetpack Compose and Kotlin helper library for native Android apps; contributions that keep it small, correct and well tested are welcome.

## Set up

- JDK 21 (Temurin or the JBR bundled with Android Studio)
- The Android SDK with platform 37.2 (Android Studio installs it)
- Open the repo root in Android Studio, or use the Gradle wrapper from a terminal

## Build and test

```bash
./gradlew spotlessCheck        # formatting (ktlint); ./gradlew spotlessApply fixes it
./gradlew detekt               # static analysis
./gradlew lint                 # Android lint
./gradlew testDebugUnitTest    # unit tests
./gradlew :android-common:assembleRelease :sample:assembleDebug
```

CI runs the same commands on every pull request.

## Where code goes

- `android-common/`: the library. Public API needs explicit visibility (explicit API mode).
- `sample/`: demos of library features. Not published.

Dependency and plugin versions go in `gradle/libs.versions.toml`, never inline in a build file.

Gradle verifies every dependency against `gradle/verification-metadata.xml`. When you add or bump one, regenerate it and commit the result; the command and the review rules are in [AGENTS.md](AGENTS.md#dependency-verification).

## Commits

This repo uses [Conventional Commits](https://www.conventionalcommits.org/): `feat:`, `fix:`, `chore:`, `docs:`, `refactor:`, `test:`, `build:`, `ci:`, `perf:`, `style:`, `revert:`.

## Pull requests

- CI must pass: formatting, detekt, lint, unit tests and the assemble step.
- Say what you tested on (emulator API level or device) and whether the change is breaking. UI changes need screenshots in light and dark mode and at the largest font size.
