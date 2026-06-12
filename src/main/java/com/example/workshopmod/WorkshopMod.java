package com.example.workshopmod;

import com.example.workshopmod.registy.WorkshopItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WorkshopMod implements ModInitializer {
	public static final String MOD_ID = "workshopmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		WorkshopItems.init();
	}
}
