package com.endrevamp.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/**
 * Electrocuted: 1 damage every second. The mob effect is applied for 5 seconds (100 ticks).
 */
public class ElectrocutedEffect extends MobEffect {
	/** Damage dealt each second. Change this number to make it stronger. */
	private static final float DAMAGE_PER_SECOND = 1.0F;
	/** If true, the effect can never kill you by itself (it stops at half a heart). */
	private static final boolean CANNOT_KILL = true;

	public ElectrocutedEffect() {
		super(MobEffectCategory.HARMFUL, 0x66E0FF);
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		if (!CANNOT_KILL || entity.getHealth() > DAMAGE_PER_SECOND) {
			// "magic" damage ignores armor
			entity.hurtServer(level, level.damageSources().magic(), DAMAGE_PER_SECOND);
		}
		return true;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return duration % 20 == 0; // once per second
	}
}
