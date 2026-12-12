package com.endrevamp.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

import com.endrevamp.EndRevampMod;
import com.endrevamp.entity.EndJelly;

public class EndJellyRenderer extends MobRenderer<EndJelly, EndJellyRenderState, EndJellyModel> {
	private static final Identifier TEXTURE = EndRevampMod.id("textures/entity/end_jelly.png");

	public EndJellyRenderer(EntityRendererProvider.Context context) {
		super(context, new EndJellyModel(context.bakeLayer(EndJellyModel.LAYER)), 0.4F);
	}

	@Override
	public EndJellyRenderState createRenderState() {
		return new EndJellyRenderState();
	}

	@Override
	public Identifier getTextureLocation(EndJellyRenderState state) {
		return TEXTURE;
	}
}
