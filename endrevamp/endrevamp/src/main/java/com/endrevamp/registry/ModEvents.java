package com.endrevamp.registry;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.material.FluidState;

public final class ModEvents {
	private static Holder<MobEffect> speed;
	private static Holder<MobEffect> haste;

	public static void init() {
		ServerTickEvents.END_SERVER_TICK.register(ModEvents::onServerTick);

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
			.register(entries -> entries.accept(ModItems.ENDER_JELLY));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS)
			.register(entries -> entries.accept(ModItems.ENDER_DINNER));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
			.register(entries -> entries.accept(ModItems.WARPED_WATER_BUCKET));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS)
			.register(entries -> entries.accept(ModItems.END_JELLY_SPAWN_EGG));
	}

	private static void onServerTick(MinecraftServer server) {
		if (server.getTickCount() % 20 != 0) {
			return; // once per second is plenty
		}
		if (speed == null) {
			speed = BuiltInRegistries.MOB_EFFECT.get(Identifier.withDefaultNamespace("speed")).orElseThrow();
			haste = BuiltInRegistries.MOB_EFFECT.get(Identifier.withDefaultNamespace("haste")).orElseThrow();
		}

		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			// Ender Dinner: Speed 3 (amplifier 2) + Haste 2 (amplifier 1), forever.
			// Re-applied automatically, so milk or death cannot remove it for long.
			if (player.getAttachedOrElse(ModAttachments.ENDER_DINNER, false)) {
				keep(player, speed, 2);
				keep(player, haste, 1);
			}

			// Warped Water: Regeneration 1 while swimming in it.
			if (inWarpedWater(player)) {
				MobEffectInstance current = player.getEffect(MobEffects.REGENERATION);
				if (current == null || current.getDuration() < 20) {
					player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0, true, false, true));
				}
			}
		}
	}

	private static void keep(ServerPlayer player, Holder<MobEffect> effect, int amplifier) {
		MobEffectInstance current = player.getEffect(effect);
		if (current == null || current.getAmplifier() < amplifier || current.getDuration() < 100) {
			player.addEffect(new MobEffectInstance(effect, 220, amplifier, true, false, true));
		}
	}

	private static boolean inWarpedWater(ServerPlayer player) {
		return isWarped(player.level().getFluidState(player.blockPosition()))
			|| isWarped(player.level().getFluidState(BlockPos.containing(player.getEyePosition())));
	}

	private static boolean isWarped(FluidState state) {
		return state.is(ModFluids.WARPED_WATER) || state.is(ModFluids.FLOWING_WARPED_WATER);
	}

	private ModEvents() {
	}
}
