package com.eldonred.spiritine;

import com.eldonred.spiritine.registry.SpiritineItems;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.quiltmc.loader.api.ModContainer;
import org.quiltmc.qsl.base.api.entrypoint.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.amymialee.mialib.MRegistry;
import xyz.amymialee.mialib.templates.MToolMaterial;

public class Spiritine implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("Spiritine");
	public static final String MOD_ID = "spiritine";
	public static final MToolMaterial SPIRITINE_MATERIAL = new MToolMaterial();
	public static  MRegistry REGISTRY = new MRegistry(MOD_ID);

	public static @NotNull Identifier spiritineID(String name) {
		return new Identifier("spiritine", name);
	}

    @Override
    public void onInitialize(ModContainer mod) {
		REGISTRY = new MRegistry(MOD_ID);


    }
}
