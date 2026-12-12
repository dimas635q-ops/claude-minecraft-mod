package com.endrevamp.registry;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;

import com.endrevamp.EndRevampMod;
import com.endrevamp.item.EnderDinnerItem;

public final class ModItems {
	public static final Item ENDER_JELLY = register("ender_jelly", Item::new, new Item.Properties());

	public static final Item ENDER_DINNER = register("ender_dinner", EnderDinnerItem::new,
		new Item.Properties().food(new FoodProperties.Builder()
			.nutrition(8)
			.saturationModifier(1.2F)
			.alwaysEdible()
			.build()));

	public static final Item WARPED_WATER_BUCKET = register("warped_water_bucket",
		props -> new BucketItem(ModFluids.WARPED_WATER, props),
		new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1));

	public static final Item END_JELLY_SPAWN_EGG = register("end_jelly_spawn_egg", SpawnEggItem::new,
		new Item.Properties().spawnEgg(ModEntities.END_JELLY));

	private static <T extends Item> T register(String name, Function<Item.Properties, T> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, EndRevampMod.id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
	}

	public static void init() {
	}

	private ModItems() {
	}
}
