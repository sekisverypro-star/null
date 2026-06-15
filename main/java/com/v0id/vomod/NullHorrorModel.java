/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.model.HierarchicalModel
 *  net.minecraft.client.model.geom.ModelLayerLocation
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.model.geom.PartPose
 *  net.minecraft.client.model.geom.builders.CubeDeformation
 *  net.minecraft.client.model.geom.builders.CubeListBuilder
 *  net.minecraft.client.model.geom.builders.LayerDefinition
 *  net.minecraft.client.model.geom.builders.MeshDefinition
 *  net.minecraft.client.model.geom.builders.PartDefinition
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 */
package com.v0id.vomod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.v0id.vomod.entity.NullHorrorEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class NullHorrorModel<T extends Entity>
extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_horror"), "main");
    private static final float ANIM_LENGTH = 9.6667f;
    private final ModelPart root;
    private final ModelPart plate;

    public NullHorrorModel(ModelPart root) {
        this.root = root;
        this.plate = root.getChild("plate");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition plate = partdefinition.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0f, -6.0f, 0.0f, 11.0f, 16.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)13.0f, (float)-1.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)13, (int)17);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof NullHorrorEntity) {
            float zs;
            float ys;
            float xs;
            float rz;
            float ry;
            float rx;
            float pz;
            float py;
            float px;
            float t = ageInTicks % 9.6667f;
            if (t < 0.2917f) {
                px = 0.0f;
                py = 0.0f;
                pz = 0.0f;
            } else if (t < 0.5417f) {
                px = 5.0f;
                py = 3.0f;
                pz = 0.0f;
            } else if (t < 0.75f) {
                px = -1.0f;
                py = -1.0f;
                pz = 0.0f;
            } else {
                px = 3.0f;
                py = -1.0f;
                pz = -3.0f;
            }
            if (t < 0.125f) {
                rx = 20.0f;
                ry = 17.5f;
                rz = 0.0f;
            } else if (t < 0.2083f) {
                rx = 178.0955f;
                ry = -15.8731f;
                rz = -168.1922f;
            } else if (t < 0.2917f) {
                rx = -14.7188f;
                ry = 5.5009f;
                rz = 28.2249f;
            } else if (t < 0.4167f) {
                rx = -149.9639f;
                ry = -37.7809f;
                rz = 185.3727f;
            } else if (t < 0.5f) {
                rx = -23.1509f;
                ry = -1.1463f;
                rz = 4.0933f;
            } else if (t < 0.5833f) {
                rx = 350.6909f;
                ry = 7.4117f;
                rz = 0.1635f;
            } else if (t < 0.625f) {
                rx = 504.2017f;
                ry = 71.6694f;
                rz = 144.3735f;
            } else if (t < 0.6667f) {
                rx = 464.8557f;
                ry = -5.7696f;
                rz = 90.071f;
            } else if (t < 0.75f) {
                rx = 468.2211f;
                ry = 3.4574f;
                rz = 277.2296f;
            } else {
                rx = 534.5716f;
                ry = -13.6633f;
                rz = 195.8137f;
            }
            if (t < 0.125f) {
                xs = 0.8f;
                ys = 1.8f;
                zs = 1.0f;
            } else if (t < 0.2083f) {
                xs = 1.3f;
                ys = 0.4f;
                zs = 1.0f;
            } else if (t < 0.4167f) {
                xs = 0.8f;
                ys = 0.7f;
                zs = 1.0f;
            } else {
                xs = 0.6f;
                ys = 0.7f;
                zs = 1.0f;
            }
            this.plate.x = px * 0.0625f;
            this.plate.y = py * 0.0625f;
            this.plate.z = pz * 0.0625f;
            this.plate.xRot = rx * ((float)Math.PI / 180);
            this.plate.yRot = ry * ((float)Math.PI / 180);
            this.plate.zRot = rz * ((float)Math.PI / 180);
            this.plate.xScale = xs;
            this.plate.yScale = ys;
            this.plate.zScale = zs;
        }
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.plate.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    public ModelPart root() {
        return this.root;
    }
}

