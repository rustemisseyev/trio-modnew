package com.trio.mod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.trio.mod.TrioMod;
import com.trio.mod.TrioMonster;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TrioRenderer extends MobRenderer<TrioMonster, EntityModel<TrioMonster>> {
    private final ResourceLocation texture;
    private final float scale;

    public TrioRenderer(EntityRendererProvider.Context ctx, EntityModel<TrioMonster> model, float shadow, String id, float scale) {
        super(ctx, model, shadow);
        this.texture = new ResourceLocation(TrioMod.MODID, "textures/entity/" + id + ".png");
        this.scale = scale;
    }

    @Override
    public ResourceLocation getTextureLocation(TrioMonster entity) {
        return texture;
    }

    @Override
    protected void scale(TrioMonster entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(scale, scale, scale);
    }
}
