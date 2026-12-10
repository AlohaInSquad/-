package com.example.dotaitems.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BlackKingBarItem extends Item {
    public BlackKingBarItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            user.getStatusEffects().removeIf(e -> !e.getEffectType().isBeneficial());

            int duration = 160;
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, duration, 2));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, duration, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, duration, 1));

            user.getItemCooldownManager().set(this, 1200);
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.BLOCK_BEACON_ACTIVATE, SoundCategory.PLAYERS, 1.0f, 1.2f);
            ((ServerWorld) world).spawnParticles(ParticleTypes.TOTEM_OF_UNDYING,
                    user.getX(), user.getY() + 1, user.getZ(), 30, 0.4, 0.8, 0.4, 0.1);
        }
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.dotaitems.black_king_bar.tooltip").formatted(Formatting.GRAY));
    }
}
