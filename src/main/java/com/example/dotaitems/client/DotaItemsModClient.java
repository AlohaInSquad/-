package com.example.dotaitems.client;

import com.example.dotaitems.DotaItemsMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.ZombieEntityRenderer;

public class DotaItemsModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(DotaItemsMod.ILLUSION, ZombieEntityRenderer::new);
    }
}