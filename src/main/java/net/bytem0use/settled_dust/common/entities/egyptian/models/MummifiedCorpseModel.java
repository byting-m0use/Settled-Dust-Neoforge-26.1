package net.bytem0use.settled_dust.common.entities.egyptian.models;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.client.renderers.MummifiedCorpseRenderState;
import net.bytem0use.settled_dust.common.entities.egyptian.anims.MummifiedCorpseAnimations;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class MummifiedCorpseModel<M extends LivingEntityRenderState> extends EntityModel<MummifiedCorpseRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(SettledDust.MOD_ID, "mummified_corpse"), "main");

	private final ModelPart entity;
	private final ModelPart head;
	private final ModelPart chest;
	private final ModelPart armL;
	private final ModelPart armR;
	private final ModelPart cloth;
	private final ModelPart ribcage;
	private final ModelPart ribBone1;
	private final ModelPart ribBone2;
	private final ModelPart ribBone3;
	private final ModelPart shoulderbone;
	private final ModelPart legR;
	private final ModelPart legL;

    private final KeyframeAnimation walkingAnimation;
    private final KeyframeAnimation idlingAnimation;

	public MummifiedCorpseModel(ModelPart root) {
        super(root);
        this.entity = root.getChild("entity");
		this.head = this.entity.getChild("head");
		this.chest = this.entity.getChild("chest");
		this.armL = this.chest.getChild("armL");
		this.armR = this.chest.getChild("armR");
		this.cloth = this.chest.getChild("cloth");
		this.ribcage = this.chest.getChild("ribcage");
		this.ribBone1 = this.ribcage.getChild("ribBone1");
		this.ribBone2 = this.ribcage.getChild("ribBone2");
		this.ribBone3 = this.ribcage.getChild("ribBone3");
		this.shoulderbone = this.chest.getChild("shoulderbone");
		this.legR = this.entity.getChild("legR");
		this.legL = this.entity.getChild("legL");

        this.walkingAnimation = MummifiedCorpseAnimations.walk.bake(root);
        this.idlingAnimation = MummifiedCorpseAnimations.idle.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition entity = partdefinition.addOrReplaceChild("entity", CubeListBuilder.create(), PartPose.offset(2.7F, -0.4F, -1.1F));

		PartDefinition head = entity.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.05F, -8.05F, -3.75F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.7F, -2.45F, 1.375F));

		PartDefinition chest = entity.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(46, 0).addBox(-1.0F, -13.5F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(45, 48).addBox(-0.05F, -13.5F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 17).addBox(-4.05F, -1.5F, -2.5F, 8.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.7F, 10.75F, 1.375F));

		PartDefinition armL = chest.addOrReplaceChild("armL", CubeListBuilder.create().texOffs(35, 1).addBox(-1.75F, -0.25F, -1.05F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.3F, -13.0F, 0.0F));

		PartDefinition armR = chest.addOrReplaceChild("armR", CubeListBuilder.create().texOffs(14, 34).addBox(0.25F, -0.25F, -1.05F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.7F, -13.0F, 0.0F));

		PartDefinition cloth = chest.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(45, 27).addBox(-3.75F, -0.25F, -2.625F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(45, 38).addBox(-3.75F, -0.5F, 2.625F, 8.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.3F, -13.0F, 0.0F));

		PartDefinition ribcage = chest.addOrReplaceChild("ribcage", CubeListBuilder.create(), PartPose.offset(2.7F, 13.0F, 0.0F));

		PartDefinition ribBone1 = ribcage.addOrReplaceChild("ribBone1", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -1.0F, -3.75F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(13, 50).addBox(-8.0F, -1.0F, -3.75F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(1.25F, -22.5F, 1.25F));

		PartDefinition cube_r1 = ribBone1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 57).addBox(-1.1F, -1.0F, 1.249F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.85F, 0.0F, -2.6F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r2 = ribBone1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 55).addBox(-1.0F, -1.0F, 1.25F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.25F, 0.0F, -2.7F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r3 = ribBone1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(26, 34).addBox(-1.0F, -1.0F, -3.75F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.75F, 0.0F, 1.25F, 0.0F, -1.5708F, 0.0F));

		PartDefinition ribBone2 = ribcage.addOrReplaceChild("ribBone2", CubeListBuilder.create().texOffs(50, 48).addBox(-6.75F, -21.0F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(51, 0).addBox(0.25F, -21.0F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r4 = ribBone2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(40, 17).addBox(-1.0F, -1.0F, -3.75F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -20.0F, 2.5F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r5 = ribBone2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(59, 14).addBox(-1.0F, -1.0F, 1.25F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -20.0F, -1.45F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r6 = ribBone2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(9, 57).addBox(-1.0F, -1.0F, 1.25F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -20.0F, -1.45F, 0.0F, -1.5708F, 0.0F));

		PartDefinition ribBone3 = ribcage.addOrReplaceChild("ribBone3", CubeListBuilder.create().texOffs(51, 7).addBox(-6.75F, -21.0F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(26, 54).addBox(0.25F, -21.0F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.5F, 0.0F));

		PartDefinition cube_r7 = ribBone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(26, 44).addBox(-1.0F, -1.0F, -3.75F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -20.0F, 2.5F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r8 = ribBone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(59, 55).addBox(-1.0F, -1.0F, 1.25F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1F, -20.0F, -1.45F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r9 = ribBone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(59, 19).addBox(-1.0F, -1.0F, 1.25F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -20.0F, -1.45F, 0.0F, -1.5708F, 0.0F));

		PartDefinition shoulderbone = chest.addOrReplaceChild("shoulderbone", CubeListBuilder.create().texOffs(0, 26).addBox(-6.75F, -26.3F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.7F, 13.0F, 0.0F));

		PartDefinition legR = entity.addOrReplaceChild("legR", CubeListBuilder.create().texOffs(28, 18).addBox(-1.45F, 0.5F, -1.25F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.2F, 10.75F, 1.375F));

		PartDefinition legL = entity.addOrReplaceChild("legL", CubeListBuilder.create().texOffs(2, 34).addBox(-0.45F, 0.51F, -1.25F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.2F, 10.75F, 1.375F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

    @Override
    public void setupAnim(MummifiedCorpseRenderState renderState) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(renderState.yRot, renderState.xRot);

        this.walkingAnimation.applyWalk(renderState.walkAnimationPos, renderState.walkAnimationSpeed, 2f, 2.5f);
        this.idlingAnimation.apply(renderState.idleAnimationState, renderState.ageInTicks, 1f);
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.head.yRot = headYaw * ((float) Math.PI / 180f);
        this.head.xRot = headPitch * ((float) Math.PI / 180f);
    }
}