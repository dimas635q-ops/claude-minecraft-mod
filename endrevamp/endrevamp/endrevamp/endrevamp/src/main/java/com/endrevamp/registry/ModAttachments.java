package com.endrevamp.registry;

import com.mojang.serialization.Codec;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

import com.endrevamp.EndRevampMod;

public final class ModAttachments {
	/** True once a player has eaten an Ender Dinner. Saved with the player and kept after death. */
	public static final AttachmentType<Boolean> ENDER_DINNER = AttachmentRegistry.<Boolean>create(
		EndRevampMod.id("ender_dinner"),
		builder -> builder.initializer(() -> false).persistent(Codec.BOOL).copyOnDeath());

	public static void init() {
	}

	private ModAttachments() {
	}
}
