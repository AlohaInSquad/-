package com.example.dotaitems;

import com.example.dotaitems.entity.IllusionEntity;
import com.example.dotaitems.item.BlackKingBarItem;
import com.example.dotaitems.item.ForceStaffItem;
import com.example.dotaitems.item.MantaStyleItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class DotaItemsMod implements ModInitializer {
    public static final String MOD_ID = "dotaitems";

    public static final Item FORCE_STAFF = registerItem("force_staff",
            new ForceStaffItem(new Item.Settings().maxCount(1)));
    public static final Item BLACK_KING_BAR = registerItem("black_king_bar",
            new BlackKingBarItem(new Item.Settings().maxCount(1)));
    public static final Item MANTA_STYLE = registerItem("manta_style",
            new MantaStyleItem(new Item.Settings().maxCount(1)));

    public static final EntityType<IllusionEntity> ILLUSION = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "illusion"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, IllusionEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6f, 1.95f))
                    .build());

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(ILLUSION, ZombieEntity.createZombieAttributes());
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(FORCE_STAFF);
            entries.add(BLACK_KING_BAR);
            entries.add(MANTA_STYLE);
        });
    }
}