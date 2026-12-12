package com.endrevamp;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.endrevamp.registry.ModAttachments;
import com.endrevamp.registry.ModEffects;
import com.endrevamp.registry.ModEntities;
import com.endrevamp.registry.ModEvents;
import com.endrevamp.registry.ModFluids;
import com.endrevamp.registry.ModItems;

public class EndRevampMod implements ModInitializer {
	public static final String MOD_ID = "endrevamp";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		// Order matters a little: fluids and entities first, because items refer to them.
		ModEffects.init();
		ModAttachments.init();
		ModFluids.init();
		ModEntities.init();
		ModItems.init();
		ModEvents.init();
		LOGGER.info("End Revamp loaded.");
	}
}
