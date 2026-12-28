package dev.xylonity.olympus.common.event;

import dev.xylonity.olympus.Olympus;
import dev.xylonity.olympus.common.effect.InvisibilityOfHadesEffect;
import dev.xylonity.olympus.common.entity.HarpyEntity;
import dev.xylonity.olympus.common.util.ArtemisArrow;
import dev.xylonity.olympus.common.item.BracersOfZeusItem;
import dev.xylonity.olympus.common.item.HelmetOfHadesItem;
import dev.xylonity.olympus.common.item.HermesSandalsItem;
import dev.xylonity.olympus.common.item.InstrumentsOfHephaestusItem;
import dev.xylonity.olympus.common.item.PersephoneCupItem;
import dev.xylonity.olympus.common.item.PoseidonTridentItem;
import dev.xylonity.olympus.common.item.SpearOfAresItem;
import dev.xylonity.olympus.config.OlympusConfig;
import dev.xylonity.olympus.common.worldgen.ParthenonWorldgen;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.level.LevelEvent;
import dev.xylonity.olympus.registry.OlympusDamageTypes;
import dev.xylonity.olympus.registry.OlympusEntities;
import dev.xylonity.olympus.registry.OlympusItems;
import dev.xylonity.olympus.registry.OlympusMobEffects;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.ItemAttributeModifierEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.living.PotionColorCalculationEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.entity.projectile.AbstractArrow;

@Mod.EventBusSubscriber(modid = Olympus.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class OlympusServerEvents {

    @SubscribeEvent
    public static void registerAttributes(final EntityAttributeCreationEvent event) {
        event.put(OlympusEntities.HARPY.get(), HarpyEntity.createAttributes().build());
        event.put(OlympusEntities.ELITE_HARPY.get(), HarpyEntity.createEliteAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(final SpawnPlacementRegisterEvent event) {
        event.register(OlympusEntities.HARPY.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkAnyLightMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(OlympusEntities.ELITE_HARPY.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkAnyLightMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    @Mod.EventBusSubscriber(modid = Olympus.MOD_ID)
    public static final class ForgeEvents {

        @SubscribeEvent
        public static void onLevelLoad(final LevelEvent.Load event) {
            if (event.getLevel() instanceof ServerLevel level) {
                ParthenonWorldgen.loadLevel(level);
            }

        }

        @SubscribeEvent
        public static void onLevelUnload(final LevelEvent.Unload event) {
            if (event.getLevel() instanceof ServerLevel level) {
                ParthenonWorldgen.unloadLevel(level);
            }

        }

        @SubscribeEvent
        public static void onItemAttributeModifiers(final ItemAttributeModifierEvent event) {
            final ItemStack stack = event.getItemStack();

            if (stack.is(OlympusItems.POSEIDON_TRIDENT.get())) {
                if (event.getSlotType() == EquipmentSlot.MAINHAND) {
                    event.removeAttribute(Attributes.ATTACK_DAMAGE);
                    event.removeAttribute(Attributes.ATTACK_SPEED);
                    event.addModifier(
                            Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(PoseidonTridentItem.VANILLA_ATTACK_DAMAGE_MODIFIER_UUID, "olympus.poseidon_trident_damage", OlympusConfig.POSEIDON_TRIDENT_ATTACK_DAMAGE_BONUS, AttributeModifier.Operation.ADDITION)
                    );
                    event.addModifier(
                            Attributes.ATTACK_SPEED,
                            new AttributeModifier(PoseidonTridentItem.VANILLA_ATTACK_SPEED_MODIFIER_UUID, "olympus.poseidon_trident_speed", OlympusConfig.POSEIDON_TRIDENT_ATTACK_SPEED_MODIFIER, AttributeModifier.Operation.ADDITION)
                    );

                }
                if (OlympusConfig.POSEIDON_TRIDENT_LORD_OF_THE_SEA_ENABLED && (event.getSlotType() == EquipmentSlot.MAINHAND || event.getSlotType() == EquipmentSlot.OFFHAND)) {
                    event.addModifier(
                            ForgeMod.SWIM_SPEED.get(),
                            new AttributeModifier(UUID.fromString("2260df9a-7d89-4d88-a910-caf1f9203841"), "olympus.poseidon_trident_swim_speed", OlympusConfig.POSEIDON_TRIDENT_SWIM_SPEED_BONUS, AttributeModifier.Operation.MULTIPLY_TOTAL)
                    );

                }

            }
            else if (event.getSlotType() == EquipmentSlot.MAINHAND && stack.is(OlympusItems.SPEAR_OF_ARES.get())) {
                event.removeAttribute(Attributes.ATTACK_DAMAGE);
                event.removeAttribute(Attributes.ATTACK_SPEED);
                event.addModifier(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(PoseidonTridentItem.VANILLA_ATTACK_DAMAGE_MODIFIER_UUID, "olympus.ares_spear_damage", OlympusConfig.ARES_SPEAR_ATTACK_DAMAGE_BONUS, AttributeModifier.Operation.ADDITION)
                );
                event.addModifier(
                        Attributes.ATTACK_SPEED,
                        new AttributeModifier(PoseidonTridentItem.VANILLA_ATTACK_SPEED_MODIFIER_UUID, "olympus.ares_spear_speed", OlympusConfig.ARES_SPEAR_ATTACK_SPEED_MODIFIER, AttributeModifier.Operation.ADDITION)
                );
                event.addModifier(
                        ForgeMod.ENTITY_REACH.get(),
                        new AttributeModifier(SpearOfAresItem.ARES_SPEAR_REACH_UUID, "olympus.ares_spear_reach", OlympusConfig.ARES_SPEAR_EXTRA_ATTACK_RANGE, AttributeModifier.Operation.ADDITION)
                );

            }

        }

        @SubscribeEvent
        public static void onAttackEntity(final AttackEntityEvent event) {
            final var player = event.getEntity();
            if (!player.getMainHandItem().is(OlympusItems.SPEAR_OF_ARES.get())) {
                return;
            }

            // Backport of the mc26+ AttackRange (for the spears)
            final double distance = Math.sqrt(event.getTarget().getBoundingBox().distanceToSqr(player.getEyePosition()));
            final double maximumReach = (player.isCreative() ? 5.0 : 3.0) + OlympusConfig.ARES_SPEAR_EXTRA_ATTACK_RANGE;
            final float chargeValidationTicks = player.level().isClientSide ? 0.0F : 5.0F;
            final boolean isUncharged = OlympusConfig.ARES_SPEAR_REQUIRES_FULL_CHARGE && player.getAttackStrengthScale(chargeValidationTicks) < 1.0F;
            if (distance < OlympusConfig.ARES_SPEAR_MINIMUM_ATTACK_RANGE - 0.125 || distance > maximumReach + 0.125 || isUncharged) {
                event.setCanceled(true);
            }

        }

        @SubscribeEvent
        public static void onEntityJoinLevel(final EntityJoinLevelEvent event) {
            if (event.getLevel().isClientSide || event.loadedFromDisk() || !(event.getEntity() instanceof AbstractArrow arrow) || !(arrow instanceof ArtemisArrow artemisArrow) || artemisArrow.olympus$isArtemisArrow() || !(arrow.getOwner() instanceof LivingEntity owner)) {
                return;
            }

            // Only arrows actually shot by the bow, not any projectile launched while holding it
            final boolean artemisBow = owner instanceof Player ? owner.getUseItem().is(OlympusItems.BOW_OF_ARTEMIS.get()) : owner.getMainHandItem().is(OlympusItems.BOW_OF_ARTEMIS.get()) || owner.getOffhandItem().is(OlympusItems.BOW_OF_ARTEMIS.get());
            final boolean hasEnabledArrowAbility = OlympusConfig.ARTEMIS_BOW_MOONLIT_HUNT_ENABLED || OlympusConfig.ARTEMIS_BOW_GUARDIAN_ARROW_ENABLED;
            if (artemisBow && hasEnabledArrowAbility) {
                artemisArrow.olympus$setArtemisArrow(true);
                if (OlympusConfig.ARTEMIS_BOW_MOONLIT_HUNT_ENABLED) {
                    arrow.setDeltaMovement(arrow.getDeltaMovement().scale(OlympusConfig.ARTEMIS_BOW_PROJECTILE_SPEED_MULTIPLIER));
                }

            }

        }

        @SubscribeEvent
        public static void onLivingIncomingDamage(final LivingHurtEvent event) {
            if (!OlympusConfig.PERSEPHONE_CUP_DAMAGE_APPLIES_TO_WEAPONS || !(event.getSource().getEntity() instanceof ServerPlayer player)) {
                return;
            }

            // Applies the extra damage given by the cup to the weapon in use
            final ItemStack weapon = player.getMainHandItem();
            final boolean isDirectAttack = event.getSource().getDirectEntity() == player;
            final boolean isRangedWeaponAttack = event.getSource().getDirectEntity() != player && weapon != null && !weapon.isEmpty();
            if (!isDirectAttack && !isRangedWeaponAttack) {
                return;
            }

            final float damage = PersephoneCupItem.getEquippedDamageBonus(player);
            if (damage > 0) {
                event.setAmount(event.getAmount() + damage);
            }

        }

        @SubscribeEvent
        public static void onMobEffectAdded(final MobEffectEvent.Added event) {
            if (event.getEffectInstance().getEffect() == OlympusMobEffects.INVISIBILITY_OF_HADES.get()) {
                InvisibilityOfHadesEffect.onEffectStarted(event.getEntity());
            }

        }

        @SubscribeEvent
        public static void onPotionColorCalculation(final PotionColorCalculationEvent event) {
            if (event.getEffects().stream().noneMatch(instance -> instance.getEffect() == OlympusMobEffects.LIGHTNING_STUN.get())) {
                return;
            }

            final List<MobEffectInstance> effect = event.getEffects().stream()
                    .filter(instance -> instance.getEffect() != OlympusMobEffects.LIGHTNING_STUN.get())
                    .toList();
            event.setColor(PotionUtils.getColor(effect));
            event.shouldHideParticles(LivingEntity.areAllEffectsAmbient(effect));
        }

        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void onLivingDamagePre(final LivingDamageEvent event) {
            if (!(event.getEntity() instanceof ServerPlayer player) || event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY) || event.getAmount() < player.getHealth() + player.getAbsorptionAmount()) {
                return;
            }

            // Prevents the player from dying on a mortal hit if the helmet or the cup are present
            if (HelmetOfHadesItem.tryActivateAbility(player) || PersephoneCupItem.tryActivateAbility(player)) {
                event.setAmount(0);
            }

        }

        @SubscribeEvent
        public static void onLivingChangeTarget(final LivingChangeTargetEvent event) {
            final LivingEntity target = event.getNewTarget();
            // Clears the current target when the invisibility of hades status effect is applied
            if (target != null && InvisibilityOfHadesEffect.preventsTargeting(target)) {
                event.setNewTarget(null);
            }

        }

        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void onLivingDeath(final LivingDeathEvent event) {
            if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
                return;
            }

            // Spawns a soul if the cup is equipped
            if (event.getEntity() instanceof Mob defeatedMob) {
                PersephoneCupItem.spawnSoulOnKill(defeatedMob, player);
            }

            // Charges the spear of ares active ability
            SpearOfAresItem.chargeSpecialAbilityForKill(player, event.getSource());
            // Reduces the instruments of hephaestus repair cooldown
            InstrumentsOfHephaestusItem.reduceCooldownOnKill(player);
        }

        @SubscribeEvent
        public static void onLivingFall(final LivingFallEvent event) {
            // If the spear of ares active ability is active, cancels the damage
            if (event.getEntity() instanceof ServerPlayer player && SpearOfAresItem.handleSpecialLanding(player, event.getDistance())) {
                event.setCanceled(true);
            }

        }

        @SubscribeEvent
        public static void onPlayerTick(final TickEvent.PlayerTickEvent event) {
            if (event.phase == TickEvent.Phase.END && event.player instanceof ServerPlayer player) {
                HermesSandalsItem.rechargeExtraJumps(player);
                SpearOfAresItem.updateSpecialFall(player);
            }

        }

        @SubscribeEvent
        public static void onLivingDamagePost(final LivingDamageEvent event) {
            if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
                return;
            }

            // On entity hit, if the player has the invisibility of hades affect, the duration is halved
            if (event.getEntity() != player && !event.getSource().is(OlympusDamageTypes.LIGHTNING) && event.getAmount() > 0) {
                InvisibilityOfHadesEffect.shortenAfterAttack(player);
            }

            // Bracers of zeus lightning bolt
            if (event.getEntity() instanceof Mob target) {
                BracersOfZeusItem.tryActivateAbility(target, player, event.getSource(), event.getAmount());
            }
            else if (OlympusConfig.ZEUS_BRACERS_AFFECTS_PLAYERS && event.getEntity() instanceof ServerPlayer target && target != player) {
                // Queued until the current hit is resolved cuz a lethal bolt in the middle of it would make the player die twice
                player.server.tell(new TickTask(player.server.getTickCount(), () -> BracersOfZeusItem.tryActivateAbility(target, player, event.getSource(), event.getAmount())));
            }

        }

        @SubscribeEvent
        public static void onEnchantedEntityLoot(final LootingLevelEvent event) {
            if (OlympusConfig.ARTEMIS_BOW_MOONLIT_HUNT_ENABLED && event.getDamageSource() != null && event.getDamageSource().getDirectEntity() instanceof ArtemisArrow artemisArrow && artemisArrow.olympus$isArtemisArrow()) {
                event.setLootingLevel(event.getLootingLevel() + OlympusConfig.ARTEMIS_BOW_LOOTING_BONUS);
            }

        }

    }

}
