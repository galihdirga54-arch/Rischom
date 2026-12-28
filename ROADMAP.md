# Roadmap

## M0 — Foundation (in progress)
- [x] Establish repository and reference-audit notes
- [x] Add initial Fabric/Gradle source scaffold
- [x] Select Minecraft 26.2 dependency coordinates and Java 25 toolchain
- [ ] Confirm clean CI build and dependency resolution
- [ ] Client launch smoke-test

## M1 — Control Center (in progress)
- [x] Mod Menu entrypoint
- [x] Initial in-game category navigation
- [x] Persistent master switches for feature domains
- [ ] Searchable settings and per-feature controls
- [ ] Reset-to-default and invalid-config recovery
- [ ] Import/export
- [ ] Verify layout and persistence in a running client
- [ ] No chat-based settings workflow

## M2 — Animation Core
- Animation data schema and parser
- Molang expression layer
- Controller state machine, transitions, blending and bone transforms
- Deterministic tick/update boundaries and profiling hooks

## M3 — Player System
- Third-person player rendering
- First-person body/arm presentation
- Skin geometry and cosmetic layers

## M4 — Entity & Mob System
- Renderer registration and data-driven entity bundles
- Mob animation families and special render layers

## M5 — Equipment & Attachable
- Equipment layers, held-item anchors, holsters and armor presentation

## M6 — Visual & Effects
- Particles, outlines, glint, hand effects and biome presentation

## M7 — Audio & Viewmodel
- Sound events and animation timelines
- Main/offhand viewmodel settings and transforms

## M8 — Compatibility & Performance
- Iris/shader and renderer compatibility probes
- Optional integrations, fallbacks, caches and performance tests

A milestone is not marked complete until it builds and its acceptance tests pass.
