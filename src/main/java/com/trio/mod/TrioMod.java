package com.trio.mod;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TrioMod.MODID)
public class TrioMod {
    public static final String MODID = "trio";

    public TrioMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        bus.addListener(this::onAttributes);
        bus.addListener(this::onCreativeTab);
    }

    // ---- Stats: health, damage, speed, knockback resistance ----
    private void onAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.LONG_BEAR.get(), TrioMonster.attributes(300.0D, 50.0D, 0.30D, 0.5D).build());
        event.put(ModEntities.SMILE_PANDA.get(), TrioMonster.attributes(300.0D, 50.0D, 0.34D, 0.3D).build());
        event.put(ModEntities.EYE_ELEPHANT.get(), TrioMonster.attributes(300.0D, 50.0D, 0.24D, 0.8D).build());
    }

    private void onCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.LONG_BEAR_EGG.get());
            event.accept(ModItems.SMILE_PANDA_EGG.get());
            event.accept(ModItems.EYE_ELEPHANT_EGG.get());
        }
    }
}
