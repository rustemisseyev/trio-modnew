package com.trio.mod;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TrioMod.MODID);

    public static final RegistryObject<EntityType<TrioMonster>> LONG_BEAR = ENTITIES.register("long_bear",
            () -> EntityType.Builder.<TrioMonster>of((t, l) -> new TrioMonster(t, l,
                            SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH),
                    MobCategory.MONSTER).sized(1.6F, 1.9F).clientTrackingRange(10)
                    .build(new ResourceLocation(TrioMod.MODID, "long_bear").toString()));

    public static final RegistryObject<EntityType<TrioMonster>> SMILE_PANDA = ENTITIES.register("smile_panda",
            () -> EntityType.Builder.<TrioMonster>of((t, l) -> new TrioMonster(t, l,
                            SoundEvents.PANDA_AMBIENT, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH),
                    MobCategory.MONSTER).sized(1.5F, 2.3F).clientTrackingRange(10)
                    .build(new ResourceLocation(TrioMod.MODID, "smile_panda").toString()));

    public static final RegistryObject<EntityType<TrioMonster>> EYE_ELEPHANT = ENTITIES.register("eye_elephant",
            () -> EntityType.Builder.<TrioMonster>of((t, l) -> new TrioMonster(t, l,
                            SoundEvents.RAVAGER_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH),
                    MobCategory.MONSTER).sized(2.8F, 3.0F).clientTrackingRange(12)
                    .build(new ResourceLocation(TrioMod.MODID, "eye_elephant").toString()));
}
