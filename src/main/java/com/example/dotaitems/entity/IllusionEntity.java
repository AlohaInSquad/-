package com.example.dotaitems.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

import java.util.UUID;

public class IllusionEntity extends ZombieEntity {
    private UUID ownerUuid;
    private int lifetime = 600;

    public IllusionEntity(EntityType<? extends ZombieEntity> type, World world) {
        super(type, world);
        setCanPickUpLoot(false);
    }

    public void setOwner(UUID uuid) { this.ownerUuid = uuid; }

    @Override
    public boolean canTarget(LivingEntity target) {
        if (target instanceof PlayerEntity || target instanceof IllusionEntity) return false;
        return super.canTarget(target);
    }

    @Override
    public void tick() {
        super.tick();
        if (getWorld().isClient) return;

        if (--lifetime <= 0 || ownerUuid == null) { discard(); return; }
        if (getWorld() instanceof ServerWorld sw) {
            PlayerEntity owner = sw.getServer().getPlayerManager().getPlayer(ownerUuid);
            if (owner == null) { discard(); return; }

            LivingEntity target = owner.getAttacking();
            if (target == null) target = owner.getAttacker();
            if (target != null && target.isAlive()
                    && !(target instanceof PlayerEntity) && !(target instanceof IllusionEntity)) {
                setTarget(target);
            }
        }
    }

    @Override
    protected void dropEquipment(DamageSource source, int lootingMultiplier, boolean allowDrops) {
    }
}
