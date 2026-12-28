# RISCHOM

**An all-in-one client-side Minecraft Java mod project.**

RISCHOM is an original implementation guided by a structural and API-surface audit of the user-provided QUASONT reference JAR. It is not a repack or source-code fork. No reference bytecode, textures, sounds, models or bundled assets are copied into this repository.

## Target toolchain

- Minecraft Java: **26.2**
- Mod loader: **Fabric**
- Java: **25**
- Fabric Loom: **1.17.17**
- Fabric Loader: **0.19.5**
- Fabric API: **0.161.2+26.2**
- Gradle: **9.6.1** (CI-pinned)
- Mod Menu: **20.0.5**

## Project principles

1. Inspect and document before implementing a subsystem.
2. Keep features independently configurable and safe to disable.
3. Keep the Control Center inside the mod UI; do not use chat spam or chat commands as the primary settings interface.
4. Preserve working modules when later milestones are added.
5. Mark features as planned, partial, implemented, or disabled honestly.

## Planned systems

- Animation runtime, controllers, Molang and bone transforms
- Player model, skin layers, first-person and third-person presentation
- Animated entity and mob rendering
- Equipment, attachables, armor and held-item presentation
- Visual effects, particles, outlines and biome presentation
- Audio and animation-triggered events
- First-person viewmodel controls
- Compatibility and performance safeguards

## Current status

M0 foundation is scaffolded; first clean CI build and client launch are still unverified. M1 has its first implementation: Mod Menu entrypoint, category navigation, master switches per feature domain, and a properties-based persistent config. The UI has not yet been verified in a running Minecraft client, and reset/search/import-export plus per-feature controls remain future M1 work.

See [ROADMAP.md](ROADMAP.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/REFERENCE_AUDIT.md](docs/REFERENCE_AUDIT.md), and [docs/BUILD_STATUS.md](docs/BUILD_STATUS.md).
