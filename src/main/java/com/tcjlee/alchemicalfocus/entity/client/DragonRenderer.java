package com.tcjlee.alchemicalfocus.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.entity.custom.DragonEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DragonRenderer extends MobRenderer<DragonEntity, DragonModel<DragonEntity>> {


    public DragonRenderer(EntityRendererProvider.Context context) {
        super(context, new DragonModel<>(context.bakeLayer(DragonModel.LAYER_LOCATION)), 0.7f);
    }

    @Override
    public ResourceLocation getTextureLocation(DragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(AlchemicalFocusMod.MODID, "textures/entity/dragon/dragon.png");
    }

    @Override
    public void render(DragonEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.scale(3.0f, 3.0f, 3.0f);

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
