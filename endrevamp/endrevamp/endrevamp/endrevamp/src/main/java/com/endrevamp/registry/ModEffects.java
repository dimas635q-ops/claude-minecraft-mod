package com.endrevamp.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

import com.endrevamp.EndRevampMod;
import com.endrevamp.effect.ElectrocutedEffect;

public final class ModEffects {
	public static final Holder<MobEffect> ELECTROCUTED = Registry.registerForHolder(
		BuiltInRegistries.MOB_EFFECT, EndRevampMod.id("electrocuted"), new ElectrocutedEffect());

	public static void init() {
	}

	private ModEffects() {
	}
}
