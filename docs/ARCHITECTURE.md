# RISCHOM architecture

## Design goals

RISCHOM is a modular Fabric client mod. Each feature is independently configurable, lifecycle-managed and observable. Rendering hooks must be narrow, guarded and avoid doing file I/O or expensive parsing in frame callbacks.

## Proposed package layout

- `dev.rischom.core`: bootstrap, lifecycle, feature registry and diagnostics
- `dev.rischom.config`: schema, persistence, migrations and validation
- `dev.rischom.ui`: Control Center, navigation, widgets and previews
- `dev.rischom.animation`: animation definitions, runtime, controllers, Molang and bone transforms
- `dev.rischom.player`: player render features and cosmetics
- `dev.rischom.entity`: animated entity definitions and renderer adapters
- `dev.rischom.equipment`: armor, attachables and item anchors
- `dev.rischom.visual`: particles, overlays, colors and effects
- `dev.rischom.audio`: sound definitions and event dispatch
- `dev.rischom.viewmodel`: first-person transforms and hand/item profiles
- `dev.rischom.compat`: optional integrations and capability probes
- `dev.rischom.perf`: caches, LOD and diagnostics

## Module contract

Each module should expose a stable identifier, domain, default-enabled policy, dependency/capability requirements, config schema, lifecycle hooks and diagnostics. A failed optional module must be isolated and must not prevent the Control Center or unrelated modules from loading.

## Control Center

Open from Mod Menu and, where appropriate, a keybind. Use a sidebar for Overview, Animation, Mobs, Player, Equipment, Visual Effects, Audio, Viewmodel, Performance, Compatibility and Advanced. Settings persist to a versioned config file under the Fabric config directory. UI state must never rely on chat output.

## Runtime boundaries

- Parse resource JSON and compile animation expressions during resource reload, not per frame.
- Keep game-thread-only operations on the client thread.
- Cache immutable render data with explicit invalidation on resource reload/world changes.
- Avoid global unbounded entity maps; use weak or lifecycle-scoped tracking.
- Provide safe fallback when optional mods or renderer internals are absent.
- Instrument animation tick, render submission, cache hit/miss and compatibility probes.

## Testing strategy

Unit-test config migration, parsers, controller transitions and math. Add GameTest/client smoke tests for registration and UI. Verify dedicated-server classloading even when features are client-only. Benchmark entity counts and resource reloads before enabling expensive features by default.
