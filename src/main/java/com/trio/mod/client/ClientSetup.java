package com.trio.mod.client;

import com.trio.mod.ModEntities;
import com.trio.mod.TrioMod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TrioMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // last number = how far the legs swing when walking
        event.registerEntityRenderer(ModEntities.LONG_BEAR.get(), ctx -> new TrioRenderer(ctx,
                new MeshModel(ctx.getResourceManager(), "long_bear", 0.5F), 1.2F, "long_bear", 1.0F));
        event.registerEntityRenderer(ModEntities.SMILE_PANDA.get(), ctx -> new TrioRenderer(ctx,
                new MeshModel(ctx.getResourceManager(), "smile_panda", 1.1F), 0.9F, "smile_panda", 1.0F));
        event.registerEntityRenderer(ModEntities.EYE_ELEPHANT.get(), ctx -> new TrioRenderer(ctx,
                new MeshModel(ctx.getResourceManager(), "eye_elephant", 0.8F), 1.8F, "eye_elephant", 1.0F));
    }
}
