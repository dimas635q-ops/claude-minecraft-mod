package com.endrevamp.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import com.endrevamp.EndRevampMod;
import com.endrevamp.fluid.WarpedWaterFluid;

public final class ModFluids {
	public static final ResourceKey<Block> WARPED_WATER_KEY =
		ResourceKey.create(Registries.BLOCK, EndRevampMod.id("warped_water"));

	public static final WarpedWaterFluid WARPED_WATER = Registry.register(
		BuiltInRegistries.FLUID, EndRevampMod.id("warped_water"), new WarpedWaterFluid.Still());
	public static final WarpedWaterFluid FLOWING_WARPED_WATER = Registry.register(
		BuiltInRegistries.FLUID, EndRevampMod.id("flowing_warped_water"), new WarpedWaterFluid.Flowing());

	public static final LiquidBlock WARPED_WATER_BLOCK = Registry.register(
		BuiltInRegistries.BLOCK, WARPED_WATER_KEY,
		new LiquidBlock(WARPED_WATER, BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
			.lightLevel(state -> 7)
			.setId(WARPED_WATER_KEY)) {
		});

	public static void init() {
	}

	private ModFluids() {
	}
}
