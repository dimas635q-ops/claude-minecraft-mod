package com.endrevamp.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.squid.Squid;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

import com.endrevamp.registry.ModEffects;
import com.endrevamp.registry.ModFluids;

/**
 * The End Jelly swims around in Warped Water (it behaves like a squid) and
 * shocks anything that touches it with the Electrocuted effect.
 */
public class EndJelly extends Squid {
	public EndJelly(EntityType<? extends Squid> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createJellyAttributes() {
		return Squid.createAttributes();
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel && this.isAlive() && this.tickCount % 10 == 0) {
			for (Player player : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(0.15D))) {
				if (!player.isCreative() && !player.isSpectator() && !player.hasEffect(ModEffects.ELECTROCUTED)) {
					// 100 ticks = 5 seconds
					player.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED, 100, 0), this);
				}
			}
		}
	}

	/** Natural spawning: only inside Warped Water. */
	public static boolean checkJellySpawn(EntityType<EndJelly> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		return level.getFluidState(pos).is(ModFluids.WARPED_WATER)
			&& level.getFluidState(pos.above()).is(ModFluids.WARPED_WATER);
	}
}
