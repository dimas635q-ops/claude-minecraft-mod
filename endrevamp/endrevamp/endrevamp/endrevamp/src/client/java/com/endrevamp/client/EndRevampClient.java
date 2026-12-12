package com.endrevamp.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

import com.endrevamp.registry.ModEntities;
import com.endrevamp.registry.ModFluids;

public class EndRevampClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Vanilla water textures, tinted violet.
		FluidRenderHandlerRegistry.INSTANCE.register(
			ModFluids.WARPED_WATER, ModFluids.FLOWING_WARPED_WATER,
			new SimpleFluidRenderHandler(
				SimpleFluidRenderHandler.WATER_STILL,
				SimpleFluidRenderHandler.WATER_FLOWING,
				SimpleFluidRenderHandler.WATER_OVERLAY,
				0x8A6BFF));

		BlockRenderLayerMap.putFluids(ChunkSectionLayer.TRANSLUCENT,
			ModFluids.WARPED_WATER, ModFluids.FLOWING_WARPED_WATER);

		EntityModelLayerRegistry.registerModelLayer(EndJellyModel.LAYER, EndJellyModel::createBodyLayer);
		EntityRendererRegistry.register(ModEntities.END_JELLY, EndJellyRenderer::new);
	}
}
