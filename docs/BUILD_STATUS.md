# Build status

## Selected target coordinates

- Minecraft 26.2
- Fabric Loader 0.19.5
- Fabric API 0.161.2+26.2
- Fabric Loom 1.17.17
- Gradle 9.6.1
- Java 25

The build script follows the unobfuscated 26.x Loom model: no mappings dependency and plain implementation dependencies for Fabric Loader and Fabric API.

## Verification status

- [x] Build script aligned to the 26.2 unobfuscated Loom model
- [x] CI workflow added
- [ ] First GitHub Actions build confirmed green
- [ ] Client launch smoke test completed
- [ ] Mod Menu integration tested in-game

Do not treat source presence or a successful compile as proof of in-game compatibility. Update this file when actual CI and runtime results are available.