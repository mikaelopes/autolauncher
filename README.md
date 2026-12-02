# Painel: offline launcher for Android car head units

[![Build APK](https://github.com/mikaelopes/autolauncher/actions/workflows/build.yml/badge.svg)](https://github.com/mikaelopes/autolauncher/actions/workflows/build.yml)

A replacement home screen for cheap Android head units (1280×800). Stock launchers on these units are slow and cluttered, so I built my own for my car.

## Features

- Driver-side shortcuts (tap to open, long-press to swap or rename)
- Clock, GPS speed and an optional speed alert
- Media card with album art and playback controls (via notification access)
- Offline map with pre-downloaded tiles (MapLibre)
- Weather that caches the last value for 6 hours when the unit is offline
- Night mode with automatic dimming based on sunrise/sunset, calculated locally
- Editable layout: move blocks, flip sides, pick an accent color

## Stack

Kotlin · Jetpack Compose · MapLibre · OkHttp · Gradle (KTS) · GitHub Actions

## How it ships

Every push builds a signed APK in GitHub Actions:

1. The signing key is restored from repository secrets (`PAINEL_KEYSTORE_B64`, `PAINEL_KEYSTORE_PASSWORD`). No key material is committed.
2. The build fails with readable `::error` annotations, so failures show up straight in the Actions UI.
3. The job checks the signature and version with `apksigner`/`aapt` before publishing.
4. Pushes to `main` publish a GitHub Release. The head unit installs the latest version directly from `releases/latest/download/Painel.apk`.

## Build locally

```bash
export PAINEL_KEYSTORE=/path/to/painel-release.keystore   # optional; uses the debug key if unset
export PAINEL_KEYSTORE_PASSWORD=...
./gradlew assembleDebug
```

## Install on the head unit

Step-by-step guide (Portuguese): [docs/INSTALACAO.md](docs/INSTALACAO.md)
