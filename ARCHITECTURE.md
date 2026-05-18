# NexPlay Architecture Blueprint (Production-Ready)

## Module Layout
- `app`: app shell, DI bootstrap, navigation host.
- `core:*`: design system, navigation contracts, common utils, persistence primitives.
- `domain`: use cases, business models, repository interfaces.
- `data`: repository implementations, media scanning, Room/DataStore/WorkManager orchestration.
- `player`: Media3 session, ExoPlayer controller, foreground service, PiP hooks.
- `feature-*`: vertical feature UIs + ViewModels (Home, Video, Audio, Search, Settings).

## Clean Architecture Rules
1. Feature -> Domain only.
2. Data implements Domain interfaces.
3. Player is isolated and consumed through interfaces.
4. State is exposed with immutable `StateFlow` and one-off UI events.

## UX/Design System
- Material 3 + dynamic colors.
- Edge-to-edge first.
- Glass-like elevated overlays for player controls.
- 8dp spacing scale with adaptive large-screen rules.
- Motion hierarchy: container transforms, shared axis screen transitions, spring micro-interactions.

## Performance Practices
- Lazy paging for libraries and folders.
- `derivedStateOf` for scroll-driven controls.
- Precomputed thumbnails + Coil memory policy.
- Player keeps single ExoPlayer instance scoped to process.
- WorkManager incremental media index refresh.

## Media Features Mapping
- Playback: Media3 ExoPlayer + MediaSession + notification actions.
- Background playback: foreground service + lock-screen transport controls.
- Resume watching: persisted `lastPositionMs` and auto-seek.
- Streaming: URI resolver for HLS/MP4/M3U8.
- Subtitles/tracks/speed/gestures: Player feature module.

## CI/CD
- Enforce ktlint + detekt + unit tests per module.
- Baseline profile generation for startup and player screen.
- Release tracks with staged rollout and crash monitoring.
