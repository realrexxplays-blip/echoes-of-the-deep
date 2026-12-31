# Ancient Civilization Structure Blueprints

These are the canonical build specifications for the first structure-generation pass. All dimensions are approximate block footprints; entrances and corridors must connect to natural cave openings and avoid carving through protected bedrock.

## 1. The Resonant Capital
- Footprint: 220 x 180 blocks; central dome rises 75 blocks above the plaza.
- Layout: circular central plaza, four radial avenues, six residential terraces, two market courts, aqueducts, gardens, and a perimeter wall.
- Landmark: a 31-block-wide domed palace with a vertical Resonance beam.
- Palette: ancient stone bricks, carved ancient stone, memory glass, resonant lamps, polished deepslate, and copper details.
- Gameplay: central Discovery Journal landmark; several sealed doors opened by regional keystones.

## 2. The Royal Palace
- Footprint: 96 x 72; height 48.
- Layout: grand stair, twin wings, throne hall, balcony ring, archive chamber, and a lower sealed vault.
- Gameplay: first major lore encounter and the Ancient Keystone reward.

## 3. The Underground Castle
- Footprint: 88 x 70; four corner towers, curtain wall, keep, courtyard, barracks, and a hidden escape tunnel.
- Palette: dark stone, ancient metal, banners, lava-lit defensive channels.
- Gameplay: guarded armory, map fragments, and optional side rooms.

## 4. The Grand Library
- Footprint: 64 x 52; three storeys around a central atrium.
- Layout: concentric galleries, bridges, reading desks, map room, and a sealed memory archive.
- Gameplay: collectible memory records reveal conflicting accounts of the civilization's fall.

## 5. The Resonance Laboratory
- Footprint: 72 x 56; central crystal chamber with four experiment wings.
- Layout: observation windows, containment bays, control gallery, maintenance tunnels.
- Gameplay: environmental puzzles and the first explanation of Resonance machinery.

## 6. The Ancient Railway
- Main tunnel width: 9 blocks; station halls 31 x 19.
- Connects capital, palace district, mines, laboratory, and one abandoned outpost.
- Gameplay: broken switches, optional minecart route, maintenance caches, and shortcut unlocks.

## 7. The Grand Cathedral
- Footprint: 58 x 90; nave, transepts, side chapels, high windows, and a deep crypt.
- Landmark: a resonant-glass rose window and a crystal-backed altar.
- Gameplay: environmental storytelling and a hidden crypt route.

## 8. The Hidden Vault
- Footprint: 35 x 35; concentric security rings around a central relic pedestal.
- Layout: decoy chambers, pressure-plate puzzle spaces, storage alcoves, and a final circular chamber.
- Gameplay: artifact cache and a high-value lore discovery.

## Generation rules
- Structures should be rare, separated by substantial distances, and grouped into connected districts rather than scattered as unrelated buildings.
- Place only in sufficiently large underground air spaces or carve a bounded chamber with supported ceilings, pillars, and natural cave transitions.
- Never replace bedrock, portal blocks, or player-placed blocks.
- Use structure-specific palettes and loot tables; avoid repeating the same room layout.
- The first implementation milestone is the block palette and asset registration. The above are design specifications, not yet generated structure templates.


## Implemented procedural archetypes (initial in-game generation)
The registered `ancient_ruin` feature now randomly builds one of nine compact underground room types:
- Resonance hall: circular dais, crystal focus, four resonant aisle lamps, and carved pillars.
- Archive: four book galleries, reading lectern, memory-glass trim, and balcony lighting.
- Laboratory: metal containment frame, memory-glass experiment floor, crystal focus, and control details.
- Railway station: central minecart rail, platform edges, station supports, and resonant platform lamps.
- Vault: concentric metal security rings, central crystal pedestal, barred access points, and warning lights.
- Palace hall: symmetrical throne hall, raised dais, royal columns, and memory-glass gallery.
- Castle keep: defensive perimeter, four corner towers, battlements, and inner keep.
- Cathedral: long nave, transepts, side columns, luminous apse, and crystal altar.
- Capital forum: radial avenues, civic plaza, central crystal monument, and four lamp pylons.

These are real procedural feature layouts, not pre-rendered images or NBT templates. The larger city-scale buildings listed above remain a later generation milestone.
