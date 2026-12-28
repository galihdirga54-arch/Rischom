# RISCHOM

**An all-in-one client-side Minecraft Java mod project.**

RISCHOM is being developed as an original implementation inspired by a feature audit of the user-provided QUASONT! reference JAR. It is not a repack or a source-code fork. No reference JAR classes, textures, sounds, models, or other bundled assets are copied into this repository.

## Target

- Minecraft Java: 26.2 (target requested for this project; validate exact game mappings and loader toolchain before release)
- Loader: Fabric
- Java: 25+
- Project phase: M0 foundation / reference audit

## Project principles

1. Inspect and document before implementing a subsystem.
2. Keep all features independently configurable and safe to disable.
3. Keep the in-game Control Center inside the mod UI; do not use chat spam or chat commands as the primary settings interface.
4. Preserve working modules when later milestones are added.
5. Mark features as planned, partial, implemented, or disabled honestly.

## Planned systems

- Animation runtime and Bedrock-style animation data
- Player model, skin layers, first-person and third-person presentation
- Animated entity and mob rendering
- Equipment, attachables, armor and held-item presentation
- Visual effects, particles, outlines and biome presentation
- Audio and animation-triggered events
- First-person viewmodel controls
- Compatibility and performance safeguards

## Repository status

This initial commit establishes the project architecture and documentation. It is not yet a playable mod release. Build and runtime compatibility must be verified against the exact Minecraft 26.2 toolchain before publishing a JAR.

See [docs/REFERENCE_AUDIT.md](docs/REFERENCE_AUDIT.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), and [ROADMAP.md](ROADMAP.md).
