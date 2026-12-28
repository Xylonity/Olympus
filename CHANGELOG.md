# 1.1.5
- Added a config option to disable the Bracers of Zeus lightning against players
- Fixed the Bracers of Zeus not spawning a lightning when hitting players
- Fixed the Bracers of Zeus chained lightning stopping when the nearest mob wasn't hostile

# 1.1.4
- Added the Polished Pentelic Marble Wall and the Cracked Pentelic Marble Brick Stairs, Slab and Wall
- Pentelic Marble can now be cut in the stonecutter into any of its polished, brick and column variants, and Polished Pentelic Marble into any brick variant
- Olympus stairs and slabs are now part of the stairs and slabs tags, so other mods recognize them

# 1.1.3
- The Poppy of Demeter is no longer a small flower, so it won't generate in other mods' biomes and endermen can't pick it up
- Fixed the Poppy of Demeter spreading uncontrollably in some modded biomes, it no longer accelerates grass, moss or nylium

# 1.1.2
- Added a config option to make the artifacts without durability (Aphrodite's Lyre, Bracers of Zeus, Helmet of Hades, Hermes' Sandals, Instruments of Hephaestus and Persephone's Cup) enchantable with any enchantment

# 1.1.1
- Added config options to customize the spawn biomes, weight and group size of harpies and elite harpies
- Added a config option to make harpies neutral, so they only attack players after being provoked (Celestial Parthenon harpies always attack)
- Olympus curios now follow Curios slot tags, so they can be moved to other slots with a datapack

# 1.1.0
- Reworked the visuals for the lightning stun screen effect
- The Spear of Ares can now be enchanted with sword enchantments
- Fixed the Helmet of Hades cooldown being reset after leaving and rejoining the world
- Fixed the Bow of Artemis effects applying to any projectile launched while holding it
- Fixed Bow of Artemis arrows gaining extra speed again after going through a portal

# 1.0.15
- Fixed a crash when rendering a thrown Spear of Ares or Poseidon's Trident alongside Origins

# 1.0.14
- Fixed the thrown Spear of Ares not displaying its charged appearance

# 1.0.13
- Added config options to modify the Spear of Ares minimum melee attack range and extra reach
- Added a config option to disable the Spear of Ares fully charged attack requirement

# 1.0.12
- Added a config option to disable Hermes' Sandals mid air jump sound
- Added a config option to disable Bracers of Zeus' sky lightning camera shake

# 1.0.11
- Added a config option to disable Hermes' Sandals mid air jump particles

# 1.0.10
- Added some basic advancements

# 1.0.9
- Micro-optimization for the Poppy of Demeter, now checks for nearby blocks once per second if the poppy is idling
- Fixed a case where the Aphrodite's Lyre keeps playing the music after a slot change while using it

# 1.0.8
- Changed the modid from olympus to olympusmythology to avoid clashing with a private library with the same id (crashing on load with mods like tempad)
- Things should be migrated automatically, but existing generated structures may fail (it's better to do this now before the mod becomes more popular)
- Sorry for the inconvenient, I tried my best. Remember to save your world before uploading

# 1.0.7
- Fixed a case where the Hades Invisibility status effect screen filter wouldn't compute transparency when using Iris Shaders

# 1.0.6
- Moved armor rendering call, potentially fixing wrong transforms when using external mods that tweak bone mutations (like the resourcepack Fresh Animations: Player Extension)

# 1.0.5
- Added configurability to the Celestial Parthenon structure spawning, such as permitted biomes, dimensions, % of spawning, structure separation, etc.
- Fixed a case where the Spear of Ares hand transforms could potentially conflict with other mods

# 1.0.4
- Added extra config options to enable/disable item abilities at will
- Decreased min default spear of ares ground ability height from 3 to 2.5
- Persephone's Cup now empties by default when preventing a mortal blow

# 1.0.3
- Increased Harpy melee attack range

# 1.0.2
- Fixed Poppy of Demeter item name using a wrong translation key

# 1.0.1
- Added missing tooltip to the Parthenon Key item
- Added 3 additional config entries to configure the Parthenon Spawner harpy spawn count

# 1.0.0
- Added a config entry to modify the Hermes' Sandals max airborne jump amount
- No longer requiring geckolib to launch the mod
- Increased Artemis's Bow durability to 2000
- Added better combat compat for the spear of ares
- Fixed harpy projectile using a corrupted geo model
- Fixed a case where the ribbon trail of some projectiles wasn't properly centered
- Fixed harpy feathers spawning in a wrong position when dashing