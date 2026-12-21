package dev.verity.client.model;

import dev.verity.VerityMod;
import dev.verity.entity.VerityEntity;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Identifier;

public final class VerityModel extends EntityModel<VerityEntity> {
	public static final EntityModelLayer LAYER = new EntityModelLayer(
			Identifier.of(VerityMod.MOD_ID, "verity"),
			"main"
	);

	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart leftHorn;
	private final ModelPart rightHorn;
	private final ModelPart body;
	private final ModelPart rightArm;
	private final ModelPart leftArm;
	private final ModelPart rightLeg;
	private final ModelPart leftLeg;

	public VerityModel(ModelPart root) {
		super(root);
		this.root = root;
		this.head = root.getChild("head");
		this.leftHorn = this.head.getChild("left_horn");
		this.rightHorn = this.head.getChild("right_horn");
		this.body = root.getChild("body");
		this.rightArm = root.getChild("right_arm");
		this.leftArm = root.getChild("left_arm");
		this.rightLeg = root.getChild("right_leg");
		this.leftLeg = root.getChild("left_leg");
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData data = new ModelData();
		ModelPartData root = data.getRoot();
		ModelPartData head = root.addChild(
				"head",
				ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
				ModelTransform.pivot(0.0F, 0.0F, 0.0F)
		);
		head.addChild(
				"left_horn",
				ModelPartBuilder.create().uv(32, 0).cuboid(-3.5F, -12.0F, -1.0F, 2.0F, 5.0F, 2.0F),
				ModelTransform.NONE
		);
		head.addChild(
				"right_horn",
				ModelPartBuilder.create().uv(40, 0).cuboid(1.5F, -12.0F, -1.0F, 2.0F, 5.0F, 2.0F),
				ModelTransform.NONE
		);
		root.addChild(
				"body",
				ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F),
				ModelTransform.pivot(0.0F, 0.0F, 0.0F)
		);
		root.addChild(
				"right_arm",
				ModelPartBuilder.create().uv(40, 16).cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F),
				ModelTransform.pivot(-5.0F, 2.0F, 0.0F)
		);
		root.addChild(
				"left_arm",
				ModelPartBuilder.create().uv(32, 48).cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F),
				ModelTransform.pivot(5.0F, 2.0F, 0.0F)
		);
		root.addChild(
				"right_leg",
				ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
				ModelTransform.pivot(-1.9F, 12.0F, 0.0F)
		);
		root.addChild(
				"left_leg",
				ModelPartBuilder.create().uv(16, 48).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
				ModelTransform.pivot(1.9F, 12.0F, 0.0F)
		);
		return TexturedModelData.of(data, 64, 64);
	}

	@Override
	public void setAngles(VerityEntity entity, float limbAngle, float limbDistance, float animationProgress,
			float headYaw, float headPitch) {
		this.head.yaw = headYaw * (MathHelper.PI / 180.0F);
		this.head.pitch = headPitch * (MathHelper.PI / 180.0F);
		this.leftHorn.visible = entity.isTransformed();
		this.rightHorn.visible = entity.isTransformed();

		this.rightArm.pitch = MathHelper.cos(limbAngle * 0.6662F + MathHelper.PI) * 2.0F * limbDistance * 0.5F;
		this.leftArm.pitch = MathHelper.cos(limbAngle * 0.6662F) * 2.0F * limbDistance * 0.5F;
		this.rightLeg.pitch = MathHelper.cos(limbAngle * 0.6662F) * 1.4F * limbDistance;
		this.leftLeg.pitch = MathHelper.cos(limbAngle * 0.6662F + MathHelper.PI) * 1.4F * limbDistance;
		this.rightArm.yaw = 0.0F;
		this.leftArm.yaw = 0.0F;
		this.rightLeg.yaw = 0.0F;
		this.leftLeg.yaw = 0.0F;
		this.body.yaw = 0.0F;
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
		this.root.render(matrices, vertices, light, overlay, color);
	}
}
