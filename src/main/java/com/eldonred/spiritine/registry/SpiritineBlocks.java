package com.eldonred.spiritine.registry;

import com.eldonred.spiritine.Spiritine;
import net.minecraft.block.*;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import org.quiltmc.qsl.block.extensions.api.QuiltBlockSettings;
import xyz.amymialee.amarite.blocks.AmariteBlock;
import xyz.amymialee.amarite.registry.AmariteBlocks;

import java.util.function.Consumer;

import static xyz.amymialee.amarite.registry.AmariteBlocks.AMARITE_BLOCK;

public class SpiritineBlocks {
	public static final Block SPIRITINE_BLOCK = Spiritine.REGISTRY.registerBlockWithItem("spiritine_block",
	new AmariteBlock((QuiltBlockSettings.copy(AMARITE_BLOCK))), new ItemGroup[]{SpiritineItems.SPIRITINE_GROUP});

}
