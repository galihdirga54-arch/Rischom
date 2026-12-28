# Milestone acceptance criteria

## M0
- Repository has a coherent source/resource layout and build configuration.
- Fabric metadata parses and points to real entrypoint classes.
- Clean build succeeds with pinned, verified Minecraft/Fabric coordinates.
- Client launches and logs RISCHOM initialization without exceptions.

## M1
- Mod Menu exposes one RISCHOM entry.
- Control Center opens without chat commands or chat messages.
- Navigation and settings controls work at common GUI scales.
- Changes persist across restart; reset and invalid config recovery work.

## M2+
- Each subsystem has tests, diagnostics and a disable switch.
- No milestone is complete based on source presence alone; verify runtime behavior.