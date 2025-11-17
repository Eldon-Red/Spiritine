package com.eldonred.spiritine;

import org.quiltmc.loader.api.ModContainer;
import org.quiltmc.qsl.base.api.entrypoint.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.amymialee.mialib.templates.MToolMaterial;

public class Spiritine implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("Spiritine");
	public static final String MOD_ID = "spiritine";
	public static final MToolMaterial SPIRITINE_MATERIAL = new MToolMaterial();

    @Override
    public void onInitialize(ModContainer mod) {

    }
}
