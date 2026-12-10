package com.example.dotaitems.item;

import com.example.dotaitems.DotaItemsMod;
import com.example.dotaitems.entity.IllusionEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributes;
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

public class MantaStyleItem extends Item {
    public MantaStyleItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            user.getStatusEffects().removeIf(e -> !e.getEffectType().isBeneficial());

            for (int i = 0; i < 2; i++) {
                IllusionEntity illusion = new IllusionEntity(DotaItemsMod.ILLUSION, world);
                double offset = (i == 0) ? 1.2 : -1.2;
                illusion.refreshPositionAndAngles(user.getX() + offset, user.getY(), user.getZ(),
                        user.getYaw(), user.getPitch());
                illusion.setOwner(user.getUuid());
                illusion.setCustomName(Text.literal(user.getName().getString()));

                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    illusion.equipStack(slot, user.getEquippedStack(slot).copy());
                }
                illusion.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(10.0);
                illusion.setHealth(10.0f);
                illusion.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE).setBaseValue(2.0);

                serverWorld.spawnEntity(illusion);
            }

            user.getItemCooldownManager().set(this, 900);
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_ILLUSIONER_MIRROR_MOVE, SoundCategory.PLAYERS, 1.0f, 1.0f);
            serverWorld.spawnParticles(ParticleTypes.WITCH,
                    user.getX(), user.getY() + 1, user.getZ(), 40, 0.6, 1.0, 0.6, 0.1);
        }
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.dotaitems.manta_style.tooltip").formatted(Formatting.GRAY));
    }
}
