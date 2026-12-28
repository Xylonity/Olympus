package dev.xylonity.olympus.common.item;

import dev.xylonity.olympus.config.OlympusConfig;
import dev.xylonity.olympus.common.util.OlympusTooltip;
import dev.xylonity.olympus.network.OlympusNetwork;
import dev.xylonity.olympus.network.payload.LightningBoltPayload;
import dev.xylonity.olympus.registry.OlympusDamageTypes;
import dev.xylonity.olympus.registry.OlympusItems;
import dev.xylonity.olympus.registry.OlympusMobEffects;
import net.minecraft.core.registries.BuiltInRegistries;
import dev.xylonity.olympus.registry.OlympusParticles;
import dev.xylonity.olympus.registry.OlympusSounds;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class BracersOfZeusItem extends ArtifactItem implements ICurioItem {

    public BracersOfZeusItem(final Properties properties) {
        super(properties);
    }

    @Override
    public boolean canEquipFromUse(final SlotContext slotContext, final ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(final ItemStack stack, final Item.TooltipContext context, final List<Component> tooltip, final TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        final double minimumStun = OlympusConfig.ZEUS_BRACERS_MINIMUM_STUN_SECONDS;
        final double maximumStun = OlympusConfig.ZEUS_BRACERS_MAXIMUM_STUN_SECONDS;
        final String stunDuration = OlympusTooltip.number(Math.min(minimumStun, maximumStun)) + "–" + OlympusTooltip.seconds(Math.max(minimumStun, maximumStun));
        OlympusTooltip.append(tooltip::add, "bracers_of_zeus", 0xF2D35E,
                OlympusTooltip.abilityIf(OlympusConfig.ZEUS_BRACERS_CHAIN_LIGHTNING_ENABLED, 1,
                        OlympusTooltip.property("damage", OlympusTooltip.number(OlympusConfig.ZEUS_BRACERS_DAMAGE)),
                        OlympusTooltip.property("stun_duration", stunDuration),
                        OlympusTooltip.property("cooldown", OlympusTooltip.seconds(OlympusConfig.ZEUS_BRACERS_COOLDOWN_SECONDS))
                ),
                OlympusTooltip.abilityIf(OlympusConfig.ZEUS_BRACERS_CHAIN_LIGHTNING_ENABLED && OlympusConfig.ZEUS_BRACERS_LIGHTNING_BOUNCE_ENABLED, 2,
                        OlympusTooltip.property("chain_targets", Integer.toString(OlympusConfig.ZEUS_BRACERS_CHAIN_JUMPS)),
                        OlympusTooltip.property("chain_range", OlympusTooltip.number(OlympusConfig.ZEUS_BRACERS_CHAIN_RANGE))
                ));

    }

    /// Applies the special effect of the bracers (thunder damage)
    public static void tryActivateAbility(LivingEntity firstTarget, ServerPlayer player, DamageSource triggeringSource, float healthDamage) {
        // Only applied by the bracers damage type
        if (!OlympusConfig.ZEUS_BRACERS_CHAIN_LIGHTNING_ENABLED || !(firstTarget.level() instanceof ServerLevel level) || triggeringSource.is(OlympusDamageTypes.LIGHTNING) || healthDamage <= 0) {
            return;
        }

        // Checks if the bracers of zeus are equipped
        final Optional<ItemStack> equippedBracers = CuriosApi.getCuriosInventory(player)
                .flatMap(handler -> handler.findFirstCurio(OlympusItems.BRACERS_OF_ZEUS.get()))
                .map(SlotResult::stack);
        if (equippedBracers.isEmpty() || player.getCooldowns().isOnCooldown(equippedBracers.get().getItem())) {
            return;
        }

        // Cooldown
        final int cooldownTicks = Math.max(0, (int) Math.round(OlympusConfig.ZEUS_BRACERS_COOLDOWN_SECONDS * 20.0D));
        if (cooldownTicks > 0) {
            player.getCooldowns().addCooldown(equippedBracers.get().getItem(), cooldownTicks);
        }

        // Damage accumulators
        final float lightningDamage = (float) OlympusConfig.ZEUS_BRACERS_DAMAGE;
        final DamageSource damageSource = new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(OlympusDamageTypes.LIGHTNING), player);
        final Set<Integer> struckEntities = new HashSet<>();
        struckEntities.add(firstTarget.getId());

        // First lightning bolt from the sky to the hit entity
        final Vec3 ground = firstTarget.position();
        final Vec3 sky = new Vec3(firstTarget.getX(), level.getMaxBuildHeight() + 8, firstTarget.getZ());
        strike(level, player, firstTarget, sky, ground, lightningDamage, damageSource, true);

        if (!OlympusConfig.ZEUS_BRACERS_LIGHTNING_BOUNCE_ENABLED) {
            return;
        }

        // For each entity nearby, in chain (normal iterator)
        LivingEntity current = firstTarget;
        final int chainJumps = OlympusConfig.ZEUS_BRACERS_CHAIN_JUMPS;
        for (int jump = 0; jump < chainJumps; jump++) {
            final LivingEntity next = findNextTarget(level, player, current, struckEntities);
            if (next == null) {
                break;
            }

            // Won't affect the same entity again
            struckEntities.add(next.getId());
            // Lightning bolt
            final float chainDamageMultiplier = (float) OlympusConfig.ZEUS_BRACERS_CHAIN_DAMAGE_MULTIPLIER;
            strike(level, player, next, midpoint(current), midpoint(next), lightningDamage * chainDamageMultiplier, damageSource, false);
            current = next;
        }

    }

    private static LivingEntity findNextTarget(ServerLevel level, ServerPlayer player, LivingEntity origin, Set<Integer> struckEntities) {
        return level.getEntitiesOfClass(LivingEntity.class, origin.getBoundingBox().inflate(OlympusConfig.ZEUS_BRACERS_CHAIN_RANGE),
                        entity -> canChainTo(player, entity) && entity.isAlive() && !struckEntities.contains(entity.getId()) && !player.isAlliedTo(entity)
                )
                .stream()
                .min(Comparator.comparingDouble(origin::distanceToSqr))
                .orElse(null);
    }

    private static boolean canChainTo(final ServerPlayer player, final LivingEntity entity) {
        if (entity instanceof ServerPlayer target) {
            return OlympusConfig.ZEUS_BRACERS_AFFECTS_PLAYERS && OlympusConfig.ZEUS_BRACERS_CHAIN_AFFECTS_PLAYERS && target != player && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && player.canHarmPlayer(target);
        }

        return entity instanceof Enemy;
    }

    private static void strike(ServerLevel level, ServerPlayer player, LivingEntity target, Vec3 start, Vec3 end, float damage, DamageSource damageSource, boolean skyStrike) {
        // Lightning bolt particle and sound
        OlympusNetwork.sendNear(level, end, 128, LightningBoltPayload.TYPE, new LightningBoltPayload(start, end, skyStrike));
        level.playSound(null, end.x, end.y, end.z, OlympusSounds.ZEUS_BRACERS_LIGHTNING_STRIKE.get(), SoundSource.PLAYERS, skyStrike ? 2.5F : 0.8F, 0.9F + level.getRandom().nextFloat() * 0.2F);

        // Camera shake
        if (skyStrike && OlympusConfig.ZEUS_BRACERS_CAMERA_SHAKE_ENABLED) {
            OlympusNetwork.shake(level, end, 36, 1.7f, 35);
        }

        // Additional particles around
        spawnLightningSparks(level, target);

        // Applying the actual damage and status effect
        if (target.isAlive()) {
            target.hurt(damageSource, damage);
            final int configuredMin = OlympusConfig.secondsToTicks(OlympusConfig.ZEUS_BRACERS_MINIMUM_STUN_SECONDS);
            final int configuredMax = OlympusConfig.secondsToTicks(OlympusConfig.ZEUS_BRACERS_MAXIMUM_STUN_SECONDS);
            final int minStunTicks = Math.min(configuredMin, configuredMax);
            final int maxStunTicks = Math.max(configuredMin, configuredMax);
            final int stunTicks = minStunTicks == maxStunTicks ? minStunTicks : minStunTicks + player.getRandom().nextInt(maxStunTicks - minStunTicks + 1);
            if (stunTicks > 0) {
                target.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT.wrapAsHolder(OlympusMobEffects.LIGHTNING_STUN.get()), stunTicks), player);
            }
        }

    }

    private static void spawnLightningSparks(final ServerLevel level, final LivingEntity target) {
        final RandomSource random = level.getRandom();
        final int count = 5 + random.nextInt(6);
        final double horizontalRadius = target.getBbWidth() * 0.5D + 0.25D;
        final double height = Math.max(0.5D, target.getBbHeight());

        // Conical distribution (looking upwards)
        for (int index = 0; index < count; index++) {
            final double angle = random.nextDouble() * Math.PI * 2.0D;
            final double radius = horizontalRadius * (0.65D + random.nextDouble() * 0.5D);
            level.sendParticles(OlympusParticles.LIGHTNING_SPARKS.get(), target.getX() + Math.cos(angle) * radius, target.getY() + random.nextDouble() * height, target.getZ() + Math.sin(angle) * radius, 1, 0, 0, 0, 0);
        }

    }

    private static Vec3 midpoint(final LivingEntity entity) {
        return entity.position().add(0, entity.getBbHeight() * 0.5, 0);
    }

}
