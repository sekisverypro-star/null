package com.v0id.vomod.client;

import com.v0id.vomod.entity.NullOriginShockwave;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class NullOriginShockwaveRenderer extends EntityRenderer<Entity> {
    private final NullOriginShockwaveModel model;
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/originshockwave.png");

    public NullOriginShockwaveRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new NullOriginShockwaveModel(context.bakeLayer(NullOriginShockwaveModel.LAYER_LOCATION));
    }

    @Override
    public void render(Entity entity, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        if (entity instanceof NullOriginShockwave shockwave) {
            float scale = shockwave.radius;
            poseStack.scale(scale, 1.0f, scale);
        }
        VertexConsumer vc = buffer.getBuffer(RenderType.entityTranslucent(TEXTURE));
        this.model.renderToBuffer(poseStack, vc, packedLight, OverlayTexture.NO_OVERLAY, -1);
        poseStack.popPose();
        super.render(entity, yaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        return TEXTURE;
    }
}
