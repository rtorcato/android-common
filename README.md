<!-- brand-kit:banner:start -->
<picture>
  <source media="(max-width: 640px)" srcset="./brand/banner-mobile.png">
  <img src="./brand/banner.png" alt="Jetpack Compose and Kotlin helpers for building native Android apps quicker." width="1600">
</picture>
<!-- brand-kit:banner:end -->

# android-common

[![CI](https://github.com/rtorcato/android-common/actions/workflows/ci.yml/badge.svg)](https://github.com/rtorcato/android-common/actions/workflows/ci.yml)
[![minSdk 26](https://img.shields.io/badge/minSdk-26-brightgreen.svg)](https://developer.android.com/about/dashboards)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](./LICENSE)

Jetpack Compose and Kotlin helpers for building native Android apps quicker. It is the Android counterpart to [`swift-common`](https://github.com/rtorcato/swift-common) on iOS. Native only: no React Native, Expo or Flutter.

> **Status: setup.** The build, checks and CI are in place; there is no public API yet. See [ROADMAP.md](ROADMAP.md).

## Modules

- **`android-common`**: the Android library (Kotlin, Jetpack Compose, Material 3).
- **`sample`**: a demo app for the library's components.

## Requirements

- `minSdk` 26 (Android 8.0), `compileSdk` 37.2
- JDK 21 to build

## Installation

Not published yet. Publishing (Maven Central or GitHub Packages) will be decided before the first release; until then, depend on it from source.

## Development

```bash
./gradlew spotlessCheck detekt lint testDebugUnitTest
./gradlew :android-common:assembleRelease :sample:assembleDebug
```

See [CONTRIBUTING.md](CONTRIBUTING.md) for the full setup, and [AGENTS.md](AGENTS.md) if you work with an AI coding agent.

## License

[Apache 2.0](LICENSE)
