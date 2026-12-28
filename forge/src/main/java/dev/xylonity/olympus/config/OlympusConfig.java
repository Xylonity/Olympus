package dev.xylonity.olympus.config;

import dev.xylonity.knightlib.api.config.AutoConfig;
import dev.xylonity.knightlib.api.config.ConfigEntry;

@AutoConfig(
        file = "olympus",
        title = "Olympus Common Config",
        accentColor = 0xFFD5B45C
)
public final class OlympusConfig {

    @ConfigEntry(
            category = "Artifacts",
            comment = "Whether Aphrodite's Lyre, the Bracers of Zeus, the Helmet of Hades, Hermes' Sandals, the Instruments of Hephaestus and Persephone's Cup can receive any enchantment from enchanting tables and anvils. Curios only applies a few enchantments from its slots (Fortune, Looting and curses), so most of them won't have an effect on the curios unless another mod handles them"
    )
    public static boolean ARTIFACTS_ENCHANTABLE = false;

    @ConfigEntry(
            category = "Aphrodite's Lyre",
            comment = "Whether the Song of Cythera breeding ability is enabled"
    )
    public static boolean APHRODITE_LYRE_SONG_OF_CYTHERA_ENABLED = true;

    @ConfigEntry(
            category = "Aphrodite's Lyre",
            comment = "Cooldown (in seconds) after playing Aphrodite's Lyre",
            min = 0.0D,
            max = 3600.0D
    )
    public static double APHRODITE_LYRE_COOLDOWN_SECONDS = 5.0D;

    @ConfigEntry(
            category = "Aphrodite's Lyre",
            comment = "Radius in which Aphrodite's Lyre puts animals in breeding (love mode)",
            min = 0.0D,
            max = 64.0D
    )
    public static double APHRODITE_LYRE_BREEDING_RADIUS = 8.0D;

    @ConfigEntry(
            category = "Artemis's Bow",
            comment = "Whether the Moonlit Hunt projectile speed and Looting ability is enabled"
    )
    public static boolean ARTEMIS_BOW_MOONLIT_HUNT_ENABLED = true;

    @ConfigEntry(
            category = "Artemis's Bow",
            comment = "Arrow speed multiplier for the Bow of Artemis",
            min = 0.1D,
            max = 10.0D
    )
    public static double ARTEMIS_BOW_PROJECTILE_SPEED_MULTIPLIER = 1.2D;

    @ConfigEntry(
            category = "Artemis's Bow",
            comment = "Extra Looting levels applied to kills made with the Bow of Artemis",
            min = 0,
            max = 100
    )
    public static int ARTEMIS_BOW_LOOTING_BONUS = 1;

    @ConfigEntry(
            category = "Artemis's Bow",
            comment = "Whether the Guardian Arrow tamed animal healing ability is enabled"
    )
    public static boolean ARTEMIS_BOW_GUARDIAN_ARROW_ENABLED = true;

    @ConfigEntry(
            category = "Artemis's Bow",
            comment = "Fraction of the arrow's damage restored as health when hitting one of the shooter's tamed animals (0.35 = 35%)",
            min = 0.0D,
            max = 100.0D
    )
    public static double ARTEMIS_BOW_TAMED_HEALING_MULTIPLIER = 0.5D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Whether the Chain Lightning ability is enabled"
    )
    public static boolean ZEUS_BRACERS_CHAIN_LIGHTNING_ENABLED = true;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Whether lightning bounces from its first target to nearby enemies"
    )
    public static boolean ZEUS_BRACERS_LIGHTNING_BOUNCE_ENABLED = true;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Whether hitting another player spawns the lightning (PvP)"
    )
    public static boolean ZEUS_BRACERS_AFFECTS_PLAYERS = true;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Whether chained lightning can also bounce to nearby players, except teammates. Requires both the lightning bounce and the lightning against players to be enabled"
    )
    public static boolean ZEUS_BRACERS_CHAIN_AFFECTS_PLAYERS = false;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Additional lightning damage dealt by the Bracers of Zeus",
            min = 0.0D,
            max = 1000.0D
    )
    public static double ZEUS_BRACERS_DAMAGE = 8.0D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Cooldown (in seconds) of the Bracers of Zeus",
            min = 0.0D,
            max = 3600.0D
    )
    public static double ZEUS_BRACERS_COOLDOWN_SECONDS = 10.0D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Maximum number of additional targets hit by chained lightning",
            min = 0,
            max = 100
    )
    public static int ZEUS_BRACERS_CHAIN_JUMPS = 3;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Search range around the current chained lightning target",
            min = 0.0D,
            max = 128.0D
    )
    public static double ZEUS_BRACERS_CHAIN_RANGE = 8.0D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Damage multiplier applied to chained lightning after the first target",
            min = 0.0D,
            max = 100.0D
    )
    public static double ZEUS_BRACERS_CHAIN_DAMAGE_MULTIPLIER = 0.5D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Minimum duration (in seconds) of the lightning stun",
            min = 0.0D,
            max = 60.0D
    )
    public static double ZEUS_BRACERS_MINIMUM_STUN_SECONDS = 1.5D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Maximum duration (in seconds) of the lightning stun",
            min = 0.0D,
            max = 60.0D
    )
    public static double ZEUS_BRACERS_MAXIMUM_STUN_SECONDS = 3.5D;

    @ConfigEntry(
            category = "Bracers of Zeus",
            comment = "Whether the sky lightning strike of the Bracers of Zeus shakes the camera of nearby players"
    )
    public static boolean ZEUS_BRACERS_CAMERA_SHAKE_ENABLED = true;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Whether the Soul Harvest soul collection and damage bonus ability is enabled"
    )
    public static boolean PERSEPHONE_CUP_SOUL_HARVEST_ENABLED = true;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Duration (in seconds) of the Regeneration II effect granted by Persephone's Cup",
            min = 0.0D,
            max = 3600.0D
    )
    public static double PERSEPHONE_CUP_REGENERATION_SECONDS = 20.0D;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Whether Persephone's Cup damage bonus applies to every player weapon attack, including melee and ranged attacks"
    )
    public static boolean PERSEPHONE_CUP_DAMAGE_APPLIES_TO_WEAPONS = false;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Additional attack damage granted per stored soul",
            min = 0.0D,
            max = 100.0D
    )
    public static double PERSEPHONE_CUP_DAMAGE_PER_SOUL = 0.2D;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Whether the Spring's Return death protection ability is enabled"
    )
    public static boolean PERSEPHONE_CUP_SPRINGS_RETURN_ENABLED = true;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Percentage of maximum health restored by the Cup's death protection (0.3 = 30%)",
            min = 0.01D,
            max = 1.0D
    )
    public static double PERSEPHONE_CUP_RESTORED_HEALTH_PERCENTAGE = 0.3D;

    @ConfigEntry(
            category = "Persephone's Cup",
            comment = "Soul charges consumed when the Cup prevents death",
            min = 0,
            max = 40
    )
    public static int PERSEPHONE_CUP_DEATH_PROTECTION_CHARGE_COST = 40;

    @ConfigEntry(
            category = "Helmet of Hades",
            comment = "Whether the Soul's Defiance death protection ability is enabled"
    )
    public static boolean HELMET_OF_HADES_SOULS_DEFIANCE_ENABLED = true;

    @ConfigEntry(
            category = "Helmet of Hades",
            comment = "Cooldown (in seconds) of the Helmet of Hades death protection",
            min = 0.0D,
            max = 3600.0D
    )
    public static double HELMET_OF_HADES_COOLDOWN_SECONDS = 80.0D;

    @ConfigEntry(
            category = "Helmet of Hades",
            comment = "Armor points granted by the Helmet of Hades",
            min = 0.0D,
            max = 100.0D
    )
    public static double HELMET_OF_HADES_ARMOR = 2.0D;

    @ConfigEntry(
            category = "Helmet of Hades",
            comment = "Percentage of maximum health restored by the Helmet's death protection (0.5 = 50%)",
            min = 0.01D,
            max = 1.0D
    )
    public static double HELMET_OF_HADES_RESTORED_HEALTH_PERCENTAGE = 0.5D;

    @ConfigEntry(
            category = "Helmet of Hades",
            comment = "Duration (in seconds) of the Helmet's invisibility after preventing death",
            min = 0.0D,
            max = 3600.0D
    )
    public static double HELMET_OF_HADES_INVISIBILITY_SECONDS = 30.0D;

    @ConfigEntry(
            category = "Hermes' Sandals",
            comment = "Whether the Sandals of Wind movement speed and extra jump ability is enabled"
    )
    public static boolean HERMES_SANDALS_WIND_ENABLED = true;

    @ConfigEntry(
            category = "Hermes' Sandals",
            comment = "Armor points granted by Hermes' Sandals",
            min = 0.0D,
            max = 100.0D
    )
    public static double HERMES_SANDALS_ARMOR = 1.0D;

    @ConfigEntry(
            category = "Hermes' Sandals",
            comment = "Movement speed bonus granted by Hermes' Sandals (0.1 = 10% of base speed)",
            min = 0.0D,
            max = 10.0D
    )
    public static double HERMES_SANDALS_MOVEMENT_SPEED_BONUS = 0.1D;

    @ConfigEntry(
            category = "Hermes' Sandals",
            comment = "Number of extra mid-air jumps granted by Hermes' Sandals",
            min = 0,
            max = 2000
    )
    public static int HERMES_SANDALS_JUMP_AMOUNT = 3;

    @ConfigEntry(
            category = "Hermes' Sandals",
            comment = "Whether Hermes' Sandals spawn particles when performing an extra mid-air jump"
    )
    public static boolean HERMES_SANDALS_JUMP_PARTICLES_ENABLED = true;

    @ConfigEntry(
            category = "Hermes' Sandals",
            comment = "Whether Hermes' Sandals play a sound when performing an extra mid-air jump"
    )
    public static boolean HERMES_SANDALS_JUMP_SOUND_ENABLED = true;

    @ConfigEntry(
            category = "Instruments of Hephaestus",
            comment = "Whether the Divine Forge automatic repair ability is enabled"
    )
    public static boolean HEPHAESTUS_INSTRUMENTS_DIVINE_FORGE_ENABLED = true;

    @ConfigEntry(
            category = "Instruments of Hephaestus",
            comment = "Durability restored each time the Instruments repair an item",
            min = 1,
            max = 100000
    )
    public static int HEPHAESTUS_INSTRUMENTS_REPAIR_AMOUNT = 30;

    @ConfigEntry(
            category = "Instruments of Hephaestus",
            comment = "Cooldown (in seconds) between automatic repairs",
            min = 0.0D,
            max = 36000.0D
    )
    public static double HEPHAESTUS_INSTRUMENTS_REPAIR_COOLDOWN_SECONDS = 50.0D;

    @ConfigEntry(
            category = "Instruments of Hephaestus",
            comment = "Repair cooldown reduction (in seconds) after a kill",
            min = 0.0D,
            max = 36000.0D
    )
    public static double HEPHAESTUS_INSTRUMENTS_KILL_COOLDOWN_REDUCTION_SECONDS = 5.0D;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Whether the Lord of the Sea swim speed ability is enabled"
    )
    public static boolean POSEIDON_TRIDENT_LORD_OF_THE_SEA_ENABLED = true;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Melee attack damage added by Poseidon's Trident",
            min = 0.0D,
            max = 1000.0D
    )
    public static double POSEIDON_TRIDENT_ATTACK_DAMAGE_BONUS = 9.0D;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Attack speed modifier added while holding Poseidon's Trident (the player's base attack speed is 4.0)",
            min = -100.0D,
            max = 100.0D
    )
    public static double POSEIDON_TRIDENT_ATTACK_SPEED_MODIFIER = -2.8D;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Swim speed multiplier bonus while holding Poseidon's Trident (0.4 = 40%)",
            min = 0.0D,
            max = 10.0D
    )
    public static double POSEIDON_TRIDENT_SWIM_SPEED_BONUS = 0.4D;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Whether Poseidon's Trident can be thrown"
    )
    public static boolean POSEIDON_TRIDENT_THROW_ENABLED = true;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Whether a thrown Poseidon's Trident creates a damaging splash on impact"
    )
    public static boolean POSEIDON_TRIDENT_WRATH_OF_UNDERWATER_ENABLED = true;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Damage dealt to the entity directly hit by a thrown Poseidon's Trident",
            min = 0.0D,
            max = 1000.0D
    )
    public static double POSEIDON_TRIDENT_PROJECTILE_DAMAGE = 10.0D;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Damage dealt by the thrown trident's splash",
            min = 0.0D,
            max = 1000.0D
    )
    public static double POSEIDON_TRIDENT_SPLASH_DAMAGE = 10.0D;

    @ConfigEntry(
            category = "Poseidon's Trident",
            comment = "Radius of the thrown trident's damaging splash",
            min = 0.1D,
            max = 128.0D
    )
    public static double POSEIDON_TRIDENT_SPLASH_RADIUS = 3.5D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Whether the Ares' Descent charged ground ability is enabled"
    )
    public static boolean ARES_SPEAR_DESCENT_ENABLED = true;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Melee attack damage added by the Spear of Ares",
            min = 0.0D,
            max = 1000.0D
    )
    public static double ARES_SPEAR_ATTACK_DAMAGE_BONUS = 8.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Attack speed modifier added while holding the Spear of Ares (the player's base attack speed is 4.0)",
            min = -100.0D,
            max = 100.0D
    )
    public static double ARES_SPEAR_ATTACK_SPEED_MODIFIER = -2.7D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Extra melee reach granted while holding the Spear of Ares",
            min = 0.0D,
            max = 32.0D
    )
    public static double ARES_SPEAR_EXTRA_ATTACK_RANGE = 1.5D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Minimum distance to the target required to land a melee hit with the Spear of Ares. Set to 0 to allow close-range hits.",
            min = 0.0D,
            max = 32.0D
    )
    public static double ARES_SPEAR_MINIMUM_ATTACK_RANGE = 2.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Whether Spear of Ares melee attacks only land when fully charged. Disable it if it conflicts with combat mods like Better Combat or Epic Fight"
    )
    public static boolean ARES_SPEAR_REQUIRES_FULL_CHARGE = true;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Whether the Spear of Ares can be thrown"
    )
    public static boolean ARES_SPEAR_THROW_ENABLED = true;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Whether a thrown Spear of Ares pins and carries hit entities"
    )
    public static boolean ARES_SPEAR_REAPERS_JAVELIN_ENABLED = true;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Damage dealt when the thrown Spear of Ares hits an entity",
            min = 0.0D,
            max = 1000.0D
    )
    public static double ARES_SPEAR_PROJECTILE_DAMAGE = 8.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Damage dealt to pinned entities when the Spear of Ares hits a wall",
            min = 0.0D,
            max = 1000.0D
    )
    public static double ARES_SPEAR_WALL_IMPACT_DAMAGE = 6.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Maximum distance entities can be carried by a thrown Spear of Ares",
            min = 0.0D,
            max = 128.0D
    )
    public static double ARES_SPEAR_PINNED_ENTITY_DISTANCE = 10.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Duration (in seconds) of Slowness after a pinned entity hits a wall",
            min = 0.0D,
            max = 3600.0D
    )
    public static double ARES_SPEAR_WALL_SLOWNESS_SECONDS = 3.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Cooldown (in seconds) after throwing the Spear of Ares",
            min = 0.0D,
            max = 3600.0D
    )
    public static double ARES_SPEAR_THROW_COOLDOWN_SECONDS = 2.5D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Cooldown (in seconds) of the Spear of Ares ground ability",
            min = 0.0D,
            max = 3600.0D
    )
    public static double ARES_SPEAR_ABILITY_COOLDOWN_SECONDS = 6.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Minimum fall distance required to activate the Spear of Ares ground ability",
            min = 0.0D,
            max = 256.0D
    )
    public static double ARES_SPEAR_ABILITY_MINIMUM_FALL_DISTANCE = 2.5;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Damage dealt by the summoned spears from the ground ability",
            min = 0.0D,
            max = 1000.0D
    )
    public static double ARES_SPEAR_ABILITY_DAMAGE = 15.0D;

    @ConfigEntry(
            category = "Spear of Ares",
            comment = "Radius of the Spear of Ares ground ability",
            min = 0.1D,
            max = 128.0D
    )
    public static double ARES_SPEAR_ABILITY_RADIUS = 3.0D;

    @ConfigEntry(
            category = "Harpy",
            comment = "Harpy natural spawn: [weight, minAmount, maxAmount, biomes and tags... (as many as you want)]. Set the weight to 0 to disable natural spawning",
            requiresRestart = true
    )
    public static String HARPY_SPAWN = "15, 1, 2, #forge:is_mountain";

    @ConfigEntry(
            category = "Harpy",
            comment = "Elite harpy natural spawn: [weight, minAmount, maxAmount, biomes and tags... (as many as you want)]. Set the weight to 0 to disable natural spawning",
            requiresRestart = true
    )
    public static String ELITE_HARPY_SPAWN = "2, 1, 1, #forge:is_mountain";

    @ConfigEntry(
            category = "Harpy",
            comment = "Whether harpies only attack players after being provoked. Celestial Parthenon harpies always attack"
    )
    public static boolean HARPY_NEUTRAL = false;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Number of regular harpies spawned in the first wave",
            min = 0,
            max = 64
    )
    public static int PARTHENON_FIRST_WAVE_HARPIES = 2;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Number of regular harpies spawned in the second wave",
            min = 0,
            max = 64
    )
    public static int PARTHENON_SECOND_WAVE_HARPIES = 2;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Number of elite harpies spawned in the second wave",
            min = 0,
            max = 64
    )
    public static int PARTHENON_SECOND_WAVE_ELITE_HARPIES = 1;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Whether Celestial Parthenons generate naturally",
            requiresRestart = true
    )
    public static boolean PARTHENON_GENERATION_ENABLED = true;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Comma-separated dimension ids (minecraft:overworld, parallax:sere, etc.) allowed for natural generation. Use * for all dimensions, or leave empty to allow none. Biomes and height must also be suitable",
            requiresRestart = true
    )
    public static String PARTHENON_DIMENSIONS = "minecraft:overworld";

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Use datapack biome, start_height and placement values instead of the config below. Enabled and dimension restrictions still apply",
            requiresRestart = true
    )
    public static boolean PARTHENON_USE_DATAPACK_SETTINGS = false;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Comma-separated biome ids or biome tags. Use * for all biomes, or leave empty to use the structure's datapack biomes",
            requiresRestart = true
    )
    public static String PARTHENON_BIOMES = "";

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Placement region size in chunks (24 chunks = 384 blocks). Larger values makes the structure spawning rarer",
            min = 1,
            max = 4096,
            requiresRestart = true
    )
    public static int PARTHENON_SPACING = 24;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Minimum separation between placement regions in chunks",
            min = 0,
            max = 4095,
            requiresRestart = true
    )
    public static int PARTHENON_SEPARATION = 8;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Chance of attempting generation in each placement region (1 = 100%, 0 = disabled)",
            min = 0,
            max = 1,
            requiresRestart = true
    )
    public static double PARTHENON_GENERATION_CHANCE = 1;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Minimum generation Y, where the height range is restricted to the dimension's build limits",
            min = -2032,
            max = 2031,
            requiresRestart = true
    )
    public static int PARTHENON_MIN_HEIGHT = 155;

    @ConfigEntry(
            category = "Celestial Parthenon",
            comment = "Maximum generation Y, where the height range is restricted to the dimension's build limits",
            min = -2032,
            max = 2031,
            requiresRestart = true
    )
    public static int PARTHENON_MAX_HEIGHT = 190;

    @ConfigEntry(
            category = "Poppy of Demeter",
            comment = "Whether the Crimson Petals plant growth ability is enabled"
    )
    public static boolean DEMETER_POPPY_CRIMSON_PETALS_ENABLED = true;

    @ConfigEntry(
            category = "Poppy of Demeter",
            comment = "Radius in which the Poppy of Demeter searches for growable blocks",
            min = 1,
            max = 32
    )
    public static int DEMETER_POPPY_RADIUS = 5;

    @ConfigEntry(
            category = "Poppy of Demeter",
            comment = "Time (in seconds) between growth accelerations",
            min = 0.2D,
            max = 3600.0D
    )
    public static double DEMETER_POPPY_GROWTH_INTERVAL_SECONDS = 2.0D;

    @ConfigEntry(
            category = "Poppy of Demeter",
            comment = "Number of growth accelerations before the Poppy chooses a different block",
            min = 1,
            max = 1000
    )
    public static int DEMETER_POPPY_GROWTHS_PER_TARGET = 3;

    public static int secondsToTicks(final double seconds) {
        return Math.max(0, (int) Math.round(seconds * 20.0D));
    }

}
