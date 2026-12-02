package com.trio.mod;

import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TrioMod.MODID);

    public static final RegistryObject<Item> LONG_BEAR_EGG = ITEMS.register("long_bear_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LONG_BEAR, 0xEDE6D2, 0xD9C27A, new Item.Properties()));
    public static final RegistryObject<Item> SMILE_PANDA_EGG = ITEMS.register("smile_panda_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SMILE_PANDA, 0x18181B, 0xCC2B2B, new Item.Properties()));
    public static final RegistryObject<Item> EYE_ELEPHANT_EGG = ITEMS.register("eye_elephant_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EYE_ELEPHANT, 0x77705F, 0xE0A020, new Item.Properties()));
}
