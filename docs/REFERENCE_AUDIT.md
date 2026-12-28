# QUASONT reference audit

## Scope and evidence

Inspected the user-provided `QUASONT! 1.13 26.2 ASS.jar` as a ZIP/JAR archive. The inspection covered `fabric.mod.json`, `META-INF/MANIFEST.MF`, resource inventory, class inventory, and Java public/private member signatures using `javap`. This is a structural and API-surface audit, not a full behavioral reconstruction or decompilation of every method.

## Important version discrepancy

The embedded `fabric.mod.json` declares `minecraft: ~26.2`, `fabricloader >=0.19.5`, Java `>=25`, and a GeckoLib dependency `>=5.5.5`. However, the inspected manifest reports `Fabric-Minecraft-Version: 26.3`, Fabric Loader `0.20.1`, Loom `1.14.10`, and Gradle `9.2.1`. This discrepancy must be resolved against the actual runtime and mappings before selecting RISCHOM build coordinates. Do not infer exact compatibility solely from the filename.

## Packaging and composition

The JAR contains 636 `.class` files and 22,322 total archive entries. Metadata identifies `base_upstream_mod` as `ActionsAndStuff-1_13-port4.jar`, and the archive includes several bundled resource-pack namespaces. This means observed functionality must be classified as upstream/inherited, Quasont-specific, or uncertain before RISCHOM adopts an equivalent feature.

The metadata declares All Rights Reserved and explicitly prohibits modification, unpacking, reverse engineering and redistribution without permission. The user states permission was obtained; this audit does not independently verify its scope. RISCHOM will use the archive as a reference for requirements and behavior, not copy its bytecode or bundled art/audio/models into this repository.

## Verified class families / subsystem signals

### Bedrock-style animation and Molang

Class inventory includes `com.ans.client.bedrock.EntityBundle`, `EntityRuntime`, `FrameResult`, `BoneTransforms`, `AnimationLookup`, `RenderLayer`, `ActorScales`, plus Molang packages and `com.ans.client.gecko.AnsMathParser`. Public/private signatures inspected for `EntityRuntime` show controller/animation players, transitions, state runs, timeline sounds/particles, runtime ticking, bone TRS/origin access and frame results. This supports a substantial animation runtime, not merely static model playback.

### Animated entities and mob rendering

`AnimatedMob`, `AnimatedMobs`, `AnsMobs`, `MobPacks`, mob group registries, and specialized renderer/layer classes are present. The code surface suggests per-entity bundle selection, renderer factories, shadow radius, death rotation and living/non-living distinctions.

### Player and skin presentation

Class families include `FirstPerson`, `DollSkinLayers3D`, `SkinDoll`, `FirstPersonRenderFilter`, and related mixins. These indicate first-person filtering and custom 3D skin geometry. Exact behavior and provenance require method-level inspection and runtime tests.

### Equipment and attachables

`Attachables`, `AttachableRenderer`, `AttachableQueries`, `TextureMeshes`, `EquipmentLayer`, `HolsterItems`, `ShieldPatterns`, and `TrimTextures` are present. Signatures show bone-anchor resolution and relative transform submission for attachables.

### Visual effects and death effects

DMGI packages include `DeathData`, `DeathEffects`, `ModelFx`, `Effects`, `Overlay`, `Particle`, and `Projection`. Quasont-specific classes include `QuasontHandGlow`. These suggest configurable effects, death presentation and hand glow.

### UI and configuration

Screens include `AnsHubScreen`, `QuasontScreen`, `DmgiSettingsScreen`, and `ViewmodelConfigScreen`. `QuasontScreen` signatures expose grouped tabs, scrolling, expanded sections, drag handling, choice/segmented controls, previews and persistent settings. `ViewmodelSetting` includes per-axis offset, rotation and scale settings for hands/items.

### Networking and offhand state

`AnsNet`, packet classes for stand pose/state, `OffhandSwingTracker`, and `OffhandUseTracker` are present. This implies some state synchronization and tracking beyond purely visual settings.

### Compatibility and performance

Mixins and compatibility classes reference Iris, shader paths, GeckoLib, Jacaranda and renderer internals. `com.ans.perf` and `com.ans.perfutil` include render, swing, particle and entity-related optimizations. Compatibility must be feature-gated and tested; mixins against renderer internals are version-sensitive.

## What is not yet established

- Which resources and code originated in the upstream Actions & Stuff port versus Quasont additions.
- Exact feature semantics, defaults, edge cases and all settings mappings.
- Whether every listed compatibility path is active for the target game build.
- Runtime performance impact and multiplayer/server behavior for each feature.

## Next audit tasks

1. Trace `QuasontScreen` settings IDs to config fields and UI behavior.
2. Inspect `HubFilter` and identify which upstream settings are surfaced or hidden.
3. Trace `QuasontHandGlow` and its mixin call sites.
4. Inspect viewmodel config persistence, serialization and transform application.
5. Map `EntityBundle` JSON schema to actual bundled entity definitions and timeline/controller behavior.
6. Classify assets/resources by provenance before any reuse; default to original RISCHOM assets.
