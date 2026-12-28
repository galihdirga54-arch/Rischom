# Build status

## Selected target coordinates

- Minecraft 26.2
- Fabric Loader 0.19.5
- Fabric API 0.161.2+26.2
- Fabric Loom 1.17.17
- Gradle 9.6.1
- Java 25
- Mod Menu 20.0.5

The build script follows the unobfuscated 26.x Loom model: no mappings dependency and plain implementation dependencies for Fabric Loader and Fabric API. Mod Menu is added as the Control Center integration dependency.

## Verification status

- [x] Build script aligned to the 26.2 unobfuscated Loom model
- [x] CI workflow added
- [x] Mod Menu entrypoint and initial Control Center source added
- [x] Properties-based category master-switch persistence added
- [ ] First GitHub Actions build confirmed green
- [ ] Client launch smoke test completed
- [ ] Mod Menu integration and persistence tested in-game
- [ ] GUI scaling and navigation tested in-game

No successful CI run or in-game verification has been observed yet. Do not treat source presence as proof of runtime compatibility.
