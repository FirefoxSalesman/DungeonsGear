package net.firefoxsalesman.dungeonsgear.items.ranged;

import java.util.List;
import java.util.stream.Collectors;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsgear.registry.ItemInit;
import net.firefoxsalesman.dungeonslibs.items.interfaces.IRangedWeapon;
import net.minecraft.world.item.Item;

public class RangedWeaponHelper {
	public static List<Item> getRangedWeaponList(boolean unique) {
		return ItemInit.RANGED_WEAPONS.values().stream().map(Deferred::get).filter(
				entry -> entry instanceof IRangedWeapon && ((IRangedWeapon) entry).isUnique() == unique)
				.collect(Collectors.toList());
	}
}
