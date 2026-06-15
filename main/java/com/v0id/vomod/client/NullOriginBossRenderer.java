package com.v0id.vomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.v0id.vomod.entity.NullOriginBoss;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class NullOriginBossRenderer extends GeoEntityRenderer<NullOriginBoss> {

    public NullOriginBossRenderer(EntityRendererProvider.Context context) {
        super(context, new NullOriginBossGeoModel());
        this.shadowRadius = 2.0f;
    }

    @Override
    public ResourceLocation getTextureLocation(NullOriginBoss animatable) {
        return ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/origintexture.png");
    }

    @Override
    public void render(NullOriginBoss entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(1.5f, 1.5f, 1.5f);
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        poseStack.popPose();
    }
}
