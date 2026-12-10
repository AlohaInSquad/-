package com.example.dotaitems.item;

import net.minecraft.client.item.TooltipContext;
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
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ForceStaffItem extends Item {
    public ForceStaffItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            Vec3d look = user.getRotationVector();
            Vec3d push = new Vec3d(look.x, 0, look.z);
            if (push.lengthSquared() > 0.0001) {
                push = push.normalize().multiply(1.6);
                user.addVelocity(push.x, 0.3, push.z);
                user.velocityModified = true;
                user.fallDistance = 0;
            }
            user.getItemCooldownManager().set(this, 200);
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0f, 1.5f);
            ((ServerWorld) world).spawnParticles(ParticleTypes.CLOUD,
                    user.getX(), user.getY() + 1, user.getZ(), 20, 0.3, 0.5, 0.3, 0.05);
        }
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.dotaitems.force_staff.tooltip").formatted(Formatting.GRAY));
    }
}
