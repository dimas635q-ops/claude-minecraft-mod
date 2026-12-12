package com.endrevamp.client;

import net.minecraft.client.model.animal.squid.SquidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SquidRenderer;
import net.minecraft.client.renderer.entity.state.SquidRenderState;
import net.minecraft.resources.Identifier;

import com.endrevamp.EndRevampMod;
import com.endrevamp.entity.EndJelly;

/**
 * First version: reuses the vanilla squid model with our own glowing jelly texture.
 * A fully custom jellyfish model comes later.
 */
public class EndJellyRenderer extends SquidRenderer<EndJelly> {
	private static final Identifier TEXTURE = EndRevampMod.id("textures/entity/end_jelly.png");

	public EndJellyRenderer(EntityRendererProvider.Context context) {
		super(context,
			new SquidModel(context.bakeLayer(ModelLayers.SQUID)),
			new SquidModel(context.bakeLayer(ModelLayers.SQUID_BABY)));
	}

	@Override
	public Identifier getTextureLocation(SquidRenderState state) {
		return TEXTURE;
	}
}
