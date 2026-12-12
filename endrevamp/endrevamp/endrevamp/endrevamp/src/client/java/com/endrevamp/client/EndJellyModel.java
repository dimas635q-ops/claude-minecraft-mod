package com.endrevamp.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;

import com.endrevamp.EndRevampMod;

/**
 * End Jelly: a big translucent pink bell, a purple core inside it, and
 * six two-part tentacles that sway. Texture is 64x64.
 *
 * Units are pixels (16 pixels = 1 block). y = 24 is the bottom of the hitbox,
 * and smaller y is higher up.
 */
public class EndJellyModel extends EntityModel<EndJellyRenderState> {
	public static final ModelLayerLocation LAYER = new ModelLayerLocation(EndRevampMod.id("end_jelly"), "main");

	private static final int TENTACLES = 6;
	// x, z position of each tentacle under the bell
	private static final float[][] POS = {
		{-3.0F, -2.5F}, {2.5F, -3.0F}, {-0.5F, 0.0F}, {3.0F, 1.5F}, {-3.5F, 2.5F}, {0.5F, 3.5F}
	};

	private final ModelPart core;
	private final ModelPart[] upper = new ModelPart[TENTACLES];
	private final ModelPart[] lower = new ModelPart[TENTACLES];

	public EndJellyModel(ModelPart root) {
		super(root, RenderTypes::entityTranslucent);
		this.core = root.getChild("core");
		for (int i = 0; i < TENTACLES; i++) {
			this.upper[i] = root.getChild("t" + i);
			this.lower[i] = this.upper[i].getChild("t" + i + "b");
		}
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		// Outer bell (translucent), bottom edge at y = 12
		root.addOrReplaceChild("bell",
			CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -9.0F, -7.0F, 14.0F, 9.0F, 14.0F),
			PartPose.offset(0.0F, 12.0F, 0.0F));

		// Inner core with spots
		root.addOrReplaceChild("core",
			CubeListBuilder.create().texOffs(0, 24).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 6.0F, 8.0F),
			PartPose.offset(0.0F, 12.0F, 0.0F));

		// Tentacles hang from the bell. Upper part is 4 px long, lower part 4, 6 or 8 px.
		for (int i = 0; i < TENTACLES; i++) {
			int lowerLength = 4 + (i % 3) * 2;
			PartDefinition upperPart = root.addOrReplaceChild("t" + i,
				CubeListBuilder.create().texOffs(i * 4, 40).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F),
				PartPose.offset(POS[i][0], 12.0F, POS[i][1]));

			// the small extra cube makes the tentacle look jagged, like in the reference picture
			upperPart.addOrReplaceChild("t" + i + "b",
				CubeListBuilder.create().texOffs(i * 4, 48)
					.addBox(-0.5F, 0.0F, -0.5F, 1.0F, (float) lowerLength, 1.0F)
					.texOffs(i * 4, 58)
					.addBox(0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
				PartPose.offset(0.0F, 4.0F, 0.0F));
		}

		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public void setupAnim(EndJellyRenderState state) {
		float t = state.ageInTicks;

		// the core gently pulses up and down inside the bell
		this.core.y = 12.0F + Mth.sin(t * 0.12F) * 0.7F;

		for (int i = 0; i < TENTACLES; i++) {
			this.upper[i].xRot = Mth.sin(t * 0.10F + i * 1.3F) * 0.18F;
			this.upper[i].zRot = Mth.cos(t * 0.08F + i * 0.9F) * 0.18F;
			this.lower[i].xRot = Mth.sin(t * 0.10F + i * 1.3F - 0.8F) * 0.35F;
			this.lower[i].zRot = Mth.cos(t * 0.08F + i * 0.9F - 0.6F) * 0.35F;
		}
	}
}
