package com.eldonred.spiritine.registry;

import com.eldonred.spiritine.Spiritine;
import com.eldonred.spiritine.item.SpiritineSickleItem;
import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Rarity;
import xyz.amymialee.amarite.Amarite;
import xyz.amymialee.amarite.registry.AmariteItems;
import xyz.amymialee.mialib.MRegistry;
import xyz.amymialee.mialib.interfaces.MItemGroup;

public class SpiritineItems {




	public static final Item SPIRITINE_SHARD = (Item) Spiritine.REGISTRY.register("spiritine_shard",
		new Item(new Item.Settings().rarity(Rarity.UNCOMMON)));
	public static final Item SPIRITINE_SICKLE = (Item) Spiritine.REGISTRY.register("spiritine_sickle",
		new SpiritineSickleItem(Spiritine.SPIRITINE_MATERIAL, 6, 1.4F, new Item.Settings().rarity(Rarity.RARE)));


	public static final ItemGroup SPIRITINE_GROUP = FabricItemGroupBuilder.create(Spiritine.spiritineID("spiritine_group")).icon(() -> new ItemStack(SPIRITINE_SHARD)).appendItems((list) -> {
		list.add(SPIRITINE_SHARD.getDefaultStack());
		list.add(SPIRITINE_SICKLE.getDefaultStack());


	}).build();







}
