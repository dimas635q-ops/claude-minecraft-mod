package com.endrevamp.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import com.endrevamp.registry.ModAttachments;

/** Eating this once gives Speed 3 and Haste 2 permanently (see ModEvents). */
public class EnderDinnerItem extends Item {
	public EnderDinnerItem(Properties properties) {
		super(properties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		ItemStack result = super.finishUsingItem(stack, level, entity);
		if (entity instanceof ServerPlayer player) {
			player.setAttached(ModAttachments.ENDER_DINNER, true);
		}
		return result;
	}
}
