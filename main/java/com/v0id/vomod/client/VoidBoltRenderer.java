package com.v0id.vomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class VoidBoltRenderer extends EntityRenderer<Entity> {
    private final VoidBoltModel model;
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/black.png");

    public VoidBoltRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new VoidBoltModel(context.bakeLayer(VoidBoltModel.LAYER_LOCATION));
    }

    @Override
    public void render(Entity entity, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.5f, 0.5f, 0.5f);
        VertexConsumer vc = buffer.getBuffer(RenderType.entitySolid(TEXTURE));
        this.model.renderToBuffer(poseStack, vc, packedLight, OverlayTexture.NO_OVERLAY, -1);
        poseStack.popPose();
        super.render(entity, yaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        return TEXTURE;
    }
}
