package com.enderdev.wwebelt;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class BeltCombatHandler {
    private static final float ROCK_BOTTOM_CHANCE = 0.25F;
    private static final float ROCK_BOTTOM_POWER = 2.0F;
    private static final int EFFECT_DURATION_TICKS = 200; // 10 seconds

    private BeltCombatHandler() {
    }

    public static void register() {
        AttackEntityCallback.EVENT.register(BeltCombatHandler::onAttack);
    }

    private static InteractionResult onAttack(Player player, Level level,
                                              InteractionHand hand, Entity target,
                                              net.minecraft.world.phys.EntityHitResult hitResult) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(stack.getItem() instanceof ChampionshipBeltItem)) {
            return InteractionResult.PASS;
        }
        if (!(target instanceof LivingEntity living)) {
            return InteractionResult.PASS;
        }

        if (level instanceof ServerLevel serverLevel) {
            // Champion aura: Strength II and Resistance II on the wielder.
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, EFFECT_DURATION_TICKS, 1));
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, EFFECT_DURATION_TICKS, 1));

            // Rock Bottom: a chance to slam the victim down with an explosion.
            if (player.getRandom().nextFloat() < ROCK_BOTTOM_CHANCE) {
                serverLevel.explode(player, living.getX(), living.getY(), living.getZ(),
                        ROCK_BOTTOM_POWER, Level.ExplosionInteraction.NONE);
                serverLevel.playSound(null, living.blockPosition(),
                        SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
            }
        }

        stack.hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND
                ? net.minecraft.world.entity.EquipmentSlot.MAINHAND
                : net.minecraft.world.entity.EquipmentSlot.OFFHAND);
        return InteractionResult.PASS;
    }
}
