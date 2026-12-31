# Echoes of the Deep

A Fabric mod for Minecraft 1.21.1 (Java 21) about a forgotten civilization buried beneath the Overworld.

## Implemented foundation

- Resonant Crystal block and item registration.
- Echo Compass that searches a 24-block radius for the nearest Resonant Crystal and reports its offset.
- Memory Lantern item registration.
- Five ancient civilization building blocks: Ancient Stone Bricks, Carved Ancient Stone, Resonant Lamp, Memory Glass, and Ancient Metal Block.
- Procedural Ancient Ruin world-generation feature: a supported underground stone hall with carved pillars, a resonant centerpiece, lamps, and an entry stair.
- Configured and placed feature data hooks the ruin into Overworld underground structure generation (rare placement between Y -48 and -24).
- Crafting recipes and localized names for the ancient building palette.
- Blockstates, block/item models, loot tables, English names, and crafting recipes for the ancient building palette.
- A detailed eight-build structure blueprint in `docs/STRUCTURE_BLUEPRINTS.md`.
- Crafting recipes for both relics.
- Resonant Crystal block loot table.
- Configured and placed feature definitions for deep Resonant Crystal ore generation.
- Eight data-driven biome definitions:
  - Crystal Hollows
  - Forgotten Gardens
  - Sunken Depths
  - Ashen Kingdom
  - Silent Expanse
  - Hollow Kingdom
  - Mechanical Abyss
  - Frozen Below

## Important world-generation status

The eight biome registry definitions are present as datapack resources. They are not yet selected by an active dimension biome source, so they will not naturally appear in ordinary Overworld exploration until that integration is implemented. The Resonant Crystal ore feature is hooked into Overworld biome generation.

## Build

Requirements: Java 21 and Gradle. Run:

```sh
gradle build --no-daemon
```

The distributable JAR is produced in `build/libs/`.

## Planned next systems

- Underground biome-source integration and cave terrain shaping.
- Expanded multi-building districts (capital, palace, castle, library, laboratory, railway, cathedral, and vault) built from the first procedural ruin foundation.
- Region-specific blocks, vegetation, mobs, loot, sounds, and progression.
- Discovery Journal, restoration events, and Resonance energy systems.

This project is in active development; the current repository is not yet a finished playable mod.
