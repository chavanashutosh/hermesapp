## Hermes Chat – Release APK Build Guide

### Build variants and outputs

- **Primary production variant**: `gplayRelease` in the `app` module.
- **Output location** (when the build succeeds):
  - ABI‑split APKs under `app/build/outputs/apk/gplay/release/`.
  - File names follow the pattern `app-gplay-<abi>-release.apk` (for example, `app-gplay-arm64-v8a-release.apk`).

### Prerequisites

- Java and Android SDK installed and configured (as required by the existing Gradle setup).
- Sufficient memory for R8/minification:
  - `org.gradle.jvmargs` in `gradle.properties` should allocate enough heap (for example, `-Xmx6g` or higher on machines with available RAM).
- Network access for Gradle to resolve all dependencies on a clean machine.

### Commands to build a production APK

From the project root:

```bash
./gradlew :app:assembleGplayRelease --configuration-cache
```

On Windows PowerShell:

```powershell
.\gradlew.bat :app:assembleGplayRelease --configuration-cache
```

After a successful build, check the output directory:

```powershell
dir app\build\outputs\apk\gplay\release
```

### Signing configuration

- The `release` build type in `app/build.gradle.kts` is currently configured to use the **debug** signing config:
  - `signingConfig = signingConfigs.getByName("debug")`.
- For a store‑uploadable “production” APK, configure a proper release keystore:
  - Add a `signingConfigs { create("release") { ... } }` block in `app/build.gradle.kts` (using a secure keystore, alias, and passwords).
  - Point `buildTypes.release.signingConfig` at `signingConfigs.getByName("release")`.
  - Prefer loading credentials from Gradle properties or environment variables rather than hard‑coding them.

### Notes on configuration cache

- The root `build.gradle.kts` no longer registers unsupported global build listeners (`buildFinished`, `taskGraph.beforeTask`, etc.), so the Gradle configuration cache can remain **enabled**.
- If you add new build logic, avoid using global Gradle listeners; prefer task‑local `doFirst`/`doLast` hooks or typed task configuration (`tasks.withType<...>().configureEach { ... }`), which are compatible with the configuration cache.

