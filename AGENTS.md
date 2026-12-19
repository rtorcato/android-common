# AGENTS.md

Guidance for AI coding agents (and humans) working in `android-common`.

## What this is

`android-common` is to native Android what [`swift-common`](https://github.com/rtorcato/swift-common) is to iOS: Jetpack Compose and Kotlin helpers for building apps quicker. **Native only**: no React Native, Expo or Flutter.

The repo is in its setup stage. There is no public API yet; this file grows as helpers land.

## Layout

| Path | What |
|---|---|
| `android-common/` | The Android library module (Compose enabled, explicit API mode). Namespace `dev.torcato.android.common`. |
| `sample/` | A demo app that depends on the library. Empty until there are components to show. |
| `gradle/libs.versions.toml` | The version catalog. Every dependency and plugin version lives here. |
| `config/detekt/detekt.yml` | detekt overrides on top of the default rules. |
| `gradle/verification-metadata.xml` | Gradle dependency verification: SHA-256 of every plugin and library artifact. |

## Toolchain

- Gradle Kotlin DSL with the Gradle wrapper. Always run `./gradlew`, never a system `gradle`.
- JDK 21 to run Gradle; the code compiles to Java 17 bytecode.
- AGP 9 with built-in Kotlin: modules apply `com.android.library` / `com.android.application` plus `org.jetbrains.kotlin.plugin.compose`, **not** `org.jetbrains.kotlin.android`.
- `minSdk` 26, `compileSdk` 37.2 (Compose needs the 37.1+ minor SDK).

Don't upgrade AGP, Gradle or Kotlin as a side effect of other work. Version bumps come in their own PR (Dependabot opens most of them).

## Dependency verification

Gradle checks every downloaded plugin and library against `gradle/verification-metadata.xml` and fails the build on a mismatch or an unlisted artifact. Whenever you add or bump a dependency or plugin (Dependabot PRs included), regenerate it and review the diff:

```bash
./gradlew --write-verification-metadata sha256 --continue spotlessCheck detekt lint testDebugUnitTest :android-common:assembleRelease :sample:assembleDebug
```

Check that the diff lists only the artifacts you changed, and commit the file with the bump. Never edit checksums by hand to make a failure go away: a mismatch on an artifact you didn't touch is a supply-chain signal, so stop and ask the owner. Gradle only records the artifacts for the OS it ran on (the `aapt2` jar), so the macOS and Windows jars are listed by hand; add them for a new `aapt2` version too.

## Checks

These are the commands CI runs (`.github/workflows/ci.yml`); run them before you push:

```bash
./gradlew spotlessCheck        # ktlint formatting (./gradlew spotlessApply fixes it)
./gradlew detekt               # static analysis
./gradlew lint                 # Android lint
./gradlew testDebugUnitTest    # JVM unit tests (JUnit 4 + Robolectric + Compose UI test)
./gradlew :android-common:assembleRelease :sample:assembleDebug
```

## Conventions

- Library code is `public` only on purpose: explicit API mode makes every public declaration state its visibility and type.
- Composables follow the [Compose API guidelines](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/compose/docs/compose-api-guidelines.md): PascalCase names, a `modifier: Modifier = Modifier` first optional parameter, no side effects in composition.
- Support dark mode, font scaling, TalkBack content descriptions and 48dp touch targets in anything visual.
- UI work (components, layout, styling) needs an approved design before code.
- Unit tests go in `src/test` and run on the JVM with Robolectric; prefer them over instrumented tests.
- [Conventional Commits](https://www.conventionalcommits.org/) (`feat:`, `fix:`, `chore:`, `docs:`, `test:`, `ci:`, `build:`, `refactor:`).

## Don't

- Don't commit signing material (keystores, `.jks`, `.p12`) or `google-services.json` with real keys.
- Don't add publishing (Maven Central, GitHub Packages) or release workflows yet; that decision is the owner's.
- Don't add React Native, Expo or Flutter code.
