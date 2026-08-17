# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
./gradlew assembleDebug          # Build debug APK
./gradlew assembleRelease        # Build release APK
./gradlew installDebug           # Build and install on connected device
./gradlew test                   # Run unit tests
./gradlew connectedAndroidTest   # Run instrumented tests (requires device/emulator)
./gradlew lint                   # Run lint checks
```

## Project Overview

ComNet is an Android app acting as a community broadcaster and **UnifiedPush distributor**. It maintains a persistent foreground service with a Phoenix WebSocket connection to deliver real-time notifications to the device and forward them to other apps via UnifiedPush.

- **Min SDK**: 24 | **Target SDK**: 36 | **Namespace**: `wiki.comnet.broadcaster`
- **Version catalog**: `gradle/libs.versions.toml`

## Architecture

Clean Architecture + MVVM, single `:app` module, logically organized into feature packages:

```
app/src/main/java/wiki/comnet/broadcaster/
├── app/          # Application class, MainActivity, service, workers, receivers
├── core/         # Shared DI, AppDatabase, Result<T> wrapper, common utilities
├── features/
│   ├── auth/          # Keycloak / OpenID Connect via AppAuth
│   ├── websocket/     # Phoenix channels via JavaPhoenixClient
│   ├── notification/  # Local notification management + UnifiedPush distribution
│   ├── ble/           # BLE mesh advertising/scanning
│   ├── comnet/        # Community networking services
│   └── logging/       # Structured log persistence + sync
└── ui/           # Compose theme
```

Each feature follows the pattern: `di/` → `data/` (Retrofit, Room, repository impls) → `domain/` (interfaces, use cases, models) → `presentation/` (ViewModels, Compose screens).

## Key Patterns

**Result wrapper**: `core/common/Result.kt` — sealed class with `Success`, `Error`, `Loading`, `Initial`. All repository interfaces return `Result<T>`. Use `.onSuccess {}`, `.onError {}`, `.map {}` extensions.

**DI**: Hilt throughout. `@ServiceScope` qualifier provides an app-wide `CoroutineScope(IO + SupervisorJob)`. Repository modules use `@Binds`; use-case modules use `@Provides`.

**WebSocket**: Phoenix channels via `JavaPhoenixClient`. Connection state in `StateFlow<Boolean>`, messages in `SharedFlow<WebSocketMessage>`. `WebSocketRepositoryImpl` handles reconnect backoff and lazy socket init.

**Foreground service**: `NotificationBroadcastService` is the orchestration core — manages WebSocket, BLE, auth token refresh, and notification tracking simultaneously. Holds a partial WakeLock. State persisted via SharedPreferences for restart recovery.

**WorkManager**: Workers auto-enqueued at app start in `CommunityNetApp.onCreate()`:
- `PollWorker` — 15 min, requires network
- `NotificationBroadcastWatchdogWorker` — 15 min
- `CleanUpNotificationTrackingWorker` — 7 days
- `LogSyncWorker` — 15 min, requires network

**Room DB**: `AppDatabase` (v2) with two entities: `NotificationTracking`, `LogEntry`. Migration 1→2 defined in `RoomModule.kt` as `MIGRATION_1_2`.

## Backend Configuration

Endpoints are `BuildConfig` fields in `app/build.gradle.kts` `defaultConfig`:

```kotlin
buildConfigField("String", "SOCKET_URL", "\"wss://websocket.comnet.wiki/socket/websocket\"")
buildConfigField("String", "KEYCLOAK_ENDPOINT", "\"https://keycloak.comnet.wiki\"")
buildConfigField("String", "KEYCLOAK_REALM", "\"internal_realm\"")
```

For local dev, edit these fields. **Do not commit local URL changes** — restore defaults before opening a PR.

## Auth Flow

AppAuth SDK → Keycloak OIDC. Custom redirect scheme: `comnet-app://`. Deep links: `https://app.comnet.wiki/r/*`. Token refresh runs as a background coroutine job inside the foreground service.
