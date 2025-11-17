package com.eldonred.spiritine.registry;

import com.eldonred.spiritine.Spiritine;
import com.eldonred.spiritine.item.SpiritineSickleItem;
import net.minecraft.item.Item;
import net.minecraft.util.Rarity;
import xyz.amymialee.mialib.MRegistry;

public class SpiritineItems {
 public static MRegistry REGISTRY;


	Item SPIRITINE_SHARD = (Item) SpiritineItems.REGISTRY.register("spiritine_shard",
		new Item(new Item.Settings().rarity(Rarity.UNCOMMON)));
	Item SPIRITINE_SICKLE = (Item) SpiritineItems.REGISTRY.register("spiritine_sickle",
		new SpiritineSickleItem(Spiritine.SPIRITINE_MATERIAL, 6, 1.4F, new Item.Settings().rarity(Rarity.RARE)));












}
