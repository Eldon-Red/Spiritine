package com.eldonred.spiritine.item;

import com.eldonred.spiritine.Spiritine;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.server.world.ServerWorld;
import xyz.amymialee.amarite.items.AmariteLongswordItem;
import xyz.amymialee.amarite.registry.AmariteItems;
import xyz.amymialee.mialib.templates.MToolMaterial;

public class SpiritineSickleItem extends SwordItem {

	public SpiritineSickleItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
		super(Spiritine.SPIRITINE_MATERIAL, 6, 1.0F, settings);
	}

	@Override
	public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		target.setVelocity(attacker.getRotationVector().multiply(-.3));
		attacker.heal(.7F);
		return super.postHit(stack, target, attacker);
	}
}

