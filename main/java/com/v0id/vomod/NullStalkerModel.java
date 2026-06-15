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
import com.v0id.vomod.entity.NullStalkerEntity;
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

public class NullStalkerModel<T extends Entity>
extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_stalker"), "main");
    private final ModelPart root;
    private final ModelPart NullStalker;
    private final ModelPart bone20;
    private final ModelPart bone19;
    private final ModelPart bone18;
    private final ModelPart bone17;
    private final ModelPart bone16;
    private final ModelPart bone12;
    private final ModelPart bone11;
    private final ModelPart bone6;

    public NullStalkerModel(ModelPart root) {
        this.root = root;
        this.NullStalker = root.getChild("NullStalker");
        this.bone20 = this.NullStalker.getChild("bone20");
        this.bone19 = this.bone20.getChild("bone19");
        this.bone18 = this.bone20.getChild("bone18");
        this.bone17 = this.bone18.getChild("bone17");
        this.bone16 = this.bone20.getChild("bone16");
        this.bone12 = this.bone20.getChild("bone12");
        this.bone11 = this.bone12.getChild("bone11");
        this.bone6 = this.NullStalker.getChild("bone6");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition NullStalker = partdefinition.addOrReplaceChild("NullStalker", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition bone20 = NullStalker.addOrReplaceChild("bone20", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)-13.0f, (float)0.0f));
        PartDefinition cube_r1 = bone20.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.3562f));
        PartDefinition cube_r2 = bone20.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.7453f));
        PartDefinition cube_r3 = bone20.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.2689f));
        PartDefinition cube_r4 = bone20.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.9234f));
        PartDefinition cube_r5 = bone20.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.8326f));
        PartDefinition cube_r6 = bone20.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)3.098f));
        PartDefinition cube_r7 = bone20.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.8362f));
        PartDefinition cube_r8 = bone20.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.829f));
        PartDefinition cube_r9 = bone20.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.3526f));
        PartDefinition cube_r10 = bone20.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.829f));
        PartDefinition cube_r11 = bone20.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.9f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition cube_r12 = bone20.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.3526f));
        PartDefinition cube_r13 = bone20.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(2, 1).addBox(-0.1f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition bone19 = bone20.addOrReplaceChild("bone19", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r14 = bone19.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.3562f));
        PartDefinition cube_r15 = bone19.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.7453f));
        PartDefinition cube_r16 = bone19.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.2689f));
        PartDefinition cube_r17 = bone19.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.9234f));
        PartDefinition cube_r18 = bone19.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.8326f));
        PartDefinition cube_r19 = bone19.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-3.098f));
        PartDefinition cube_r20 = bone19.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.8362f));
        PartDefinition cube_r21 = bone19.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.3562f));
        PartDefinition cube_r22 = bone19.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.7453f));
        PartDefinition cube_r23 = bone19.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.2689f));
        PartDefinition cube_r24 = bone19.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.9234f));
        PartDefinition cube_r25 = bone19.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.8326f));
        PartDefinition cube_r26 = bone19.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)3.098f));
        PartDefinition cube_r27 = bone19.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.8362f));
        PartDefinition cube_r28 = bone19.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.829f));
        PartDefinition cube_r29 = bone19.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.3526f));
        PartDefinition cube_r30 = bone19.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.829f));
        PartDefinition cube_r31 = bone19.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.9f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition cube_r32 = bone19.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.3526f));
        PartDefinition cube_r33 = bone19.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(2, 1).addBox(-0.1f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition bone18 = bone20.addOrReplaceChild("bone18", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.5708f, (float)0.0f));
        PartDefinition cube_r34 = bone18.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.3562f));
        PartDefinition cube_r35 = bone18.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.7453f));
        PartDefinition cube_r36 = bone18.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.2689f));
        PartDefinition cube_r37 = bone18.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.9234f));
        PartDefinition cube_r38 = bone18.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.8326f));
        PartDefinition cube_r39 = bone18.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)3.098f));
        PartDefinition cube_r40 = bone18.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.8362f));
        PartDefinition cube_r41 = bone18.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.829f));
        PartDefinition cube_r42 = bone18.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.3526f));
        PartDefinition cube_r43 = bone18.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.829f));
        PartDefinition cube_r44 = bone18.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.9f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition cube_r45 = bone18.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.3526f));
        PartDefinition cube_r46 = bone18.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(2, 1).addBox(-0.1f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition bone17 = bone18.addOrReplaceChild("bone17", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r47 = bone17.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.3562f));
        PartDefinition cube_r48 = bone17.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.7453f));
        PartDefinition cube_r49 = bone17.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.2689f));
        PartDefinition cube_r50 = bone17.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.9234f));
        PartDefinition cube_r51 = bone17.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.8326f));
        PartDefinition cube_r52 = bone17.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)3.098f));
        PartDefinition cube_r53 = bone17.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.8362f));
        PartDefinition cube_r54 = bone17.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.829f));
        PartDefinition cube_r55 = bone17.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.3526f));
        PartDefinition cube_r56 = bone17.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.829f));
        PartDefinition cube_r57 = bone17.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.9f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition cube_r58 = bone17.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.3526f));
        PartDefinition cube_r59 = bone17.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(2, 1).addBox(-0.1f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition bone16 = bone20.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, -2.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r60 = bone16.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(5, 3).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.3562f));
        PartDefinition cube_r61 = bone16.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.7453f));
        PartDefinition cube_r62 = bone16.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.2689f));
        PartDefinition cube_r63 = bone16.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.9234f));
        PartDefinition cube_r64 = bone16.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.8326f));
        PartDefinition cube_r65 = bone16.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-3.098f));
        PartDefinition cube_r66 = bone16.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.8362f));
        PartDefinition cube_r67 = bone16.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.3562f));
        PartDefinition cube_r68 = bone16.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.7453f));
        PartDefinition cube_r69 = bone16.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.2689f));
        PartDefinition cube_r70 = bone16.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.9234f));
        PartDefinition cube_r71 = bone16.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.8326f));
        PartDefinition cube_r72 = bone16.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)3.098f));
        PartDefinition cube_r73 = bone16.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.8362f));
        PartDefinition cube_r74 = bone16.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.829f));
        PartDefinition cube_r75 = bone16.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.3526f));
        PartDefinition cube_r76 = bone16.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(-0.3f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.829f));
        PartDefinition cube_r77 = bone16.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.9f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition cube_r78 = bone16.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.7f, -2.3f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-2.0f, (float)-4.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.3526f));
        PartDefinition cube_r79 = bone16.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(2, 1).addBox(-0.1f, -1.5f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition bone12 = bone20.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.5708f, (float)0.0f));
        PartDefinition bone11 = bone12.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r80 = bone11.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.3562f));
        PartDefinition cube_r81 = bone11.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.7453f));
        PartDefinition cube_r82 = bone11.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(2, 1).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.2689f));
        PartDefinition cube_r83 = bone11.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(2, 1).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.9234f));
        PartDefinition cube_r84 = bone11.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(2, 1).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.8326f));
        PartDefinition cube_r85 = bone11.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(2, 1).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(2, 1).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-3.098f));
        PartDefinition cube_r86 = bone11.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.8362f));
        PartDefinition bone6 = NullStalker.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(8, 12).mirror().addBox(-1.0f, -2.0f, -1.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(8, 12).addBox(-1.0f, -2.0f, -1.0f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-13.0f, (float)0.0f));
        PartDefinition cube_r87 = bone6.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(0, 0).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(4, 8).addBox(2.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.3562f));
        PartDefinition cube_r88 = bone6.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(4, 8).mirror().addBox(-3.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.7453f));
        PartDefinition cube_r89 = bone6.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(4, 8).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(4, 8).mirror().addBox(-3.464f, -0.7638f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.2689f));
        PartDefinition cube_r90 = bone6.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(4, 8).addBox(2.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.9234f));
        PartDefinition cube_r91 = bone6.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(4, 8).addBox(2.0855f, -0.7803f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.8326f));
        PartDefinition cube_r92 = bone6.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(4, 8).addBox(3.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).texOffs(4, 8).mirror().addBox(-4.0f, 0.0f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-3.098f));
        PartDefinition cube_r93 = bone6.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(4, 8).mirror().addBox(-3.7978f, -0.7235f, -1.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.8362f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)16, (int)16);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof NullStalkerEntity) {
            float pz;
            float py;
            float px;
            float idleTime = ageInTicks * 3.425f;
            float t = idleTime % 1.0f;
            if (t < 0.0823f) {
                px = 0.0f;
                py = -2.0f;
                pz = 5.0f;
            } else if (t < 0.0833f) {
                px = -2.0f;
                py = 2.0f;
                pz = 0.0f;
            } else if (t < 0.1657f) {
                px = -2.0f;
                py = 2.0f;
                pz = 0.0f;
            } else if (t < 0.1667f) {
                px = 5.0f;
                py = -1.0f;
                pz = -1.0f;
            } else if (t < 0.249f) {
                px = 5.0f;
                py = -1.0f;
                pz = -1.0f;
            } else if (t < 0.25f) {
                px = 2.0f;
                py = -2.0f;
                pz = 4.0f;
            } else {
                px = 0.0f;
                py = -2.0f;
                pz = 5.0f;
            }
            this.NullStalker.x = px;
            this.NullStalker.y = py;
            this.NullStalker.z = pz;
        }
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.NullStalker.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    public ModelPart root() {
        return this.root;
    }
}

