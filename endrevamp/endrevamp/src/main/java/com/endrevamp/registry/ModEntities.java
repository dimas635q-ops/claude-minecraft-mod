package com.endrevamp.registry;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import com.endrevamp.EndRevampMod;
import com.endrevamp.entity.EndJelly;

public final class ModEntities {
	public static final ResourceKey<EntityType<?>> END_JELLY_KEY =
		ResourceKey.create(Registries.ENTITY_TYPE, EndRevampMod.id("end_jelly"));

	public static final EntityType<EndJelly> END_JELLY = Registry.register(
		BuiltInRegistries.ENTITY_TYPE, END_JELLY_KEY,
		EntityType.Builder.of(EndJelly::new, MobCategory.WATER_CREATURE)
			.sized(0.8F, 0.8F)
			.clientTrackingRange(8)
			.build(END_JELLY_KEY));

	public static final ResourceKey<PlacedFeature> WARPED_LAKE_KEY =
		ResourceKey.create(Registries.PLACED_FEATURE, EndRevampMod.id("warped_lake"));

	public static void init() {
		FabricDefaultAttributeRegistry.register(END_JELLY, EndJelly.createJellyAttributes());

		SpawnPlacements.register(END_JELLY, SpawnPlacementTypes.IN_WATER,
			Heightmap.Types.OCEAN_FLOOR, EndJelly::checkJellySpawn);

		// Outer End islands only (not the main dragon island).
		var outerIslands = BiomeSelectors.includeByKey(
			Biomes.END_MIDLANDS, Biomes.END_HIGHLANDS, Biomes.END_BARRENS, Biomes.SMALL_END_ISLANDS);

		BiomeModifications.addSpawn(outerIslands, MobCategory.WATER_CREATURE, END_JELLY, 10, 1, 2);
		BiomeModifications.addFeature(outerIslands, GenerationStep.Decoration.LAKES, WARPED_LAKE_KEY);
	}

	private ModEntities() {
	}
}
