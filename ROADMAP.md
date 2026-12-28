# Roadmap

## M0 — Foundation (in progress)
- [x] Establish repository and reference-audit notes
- [ ] Add validated Fabric/Gradle source scaffold
- [ ] Confirm exact Minecraft 26.2 mappings and dependency coordinates
- [ ] First compile and smoke-test on a clean client

## M1 — Control Center
- Mod Menu entrypoint
- Native in-game category navigation and searchable settings
- Persistent config, reset-to-default, import/export and feature status
- No chat-based settings workflow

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