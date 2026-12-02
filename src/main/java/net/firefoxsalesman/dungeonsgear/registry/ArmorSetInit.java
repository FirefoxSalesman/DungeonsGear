package net.firefoxsalesman.dungeonsgear.registry;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.minecraft.world.item.Item;

public class ArmorSetInit {
	private final String armorSetId;
	private final Deferred<Item> head;
	private final Deferred<Item> chest;
	private final Deferred<Item> legs;
	private final Deferred<Item> feet;

	public ArmorSetInit(String armorSetId, Deferred<Item> head, Deferred<Item> chest,
			Deferred<Item> legs, Deferred<Item> feet) {
		this.armorSetId = armorSetId;
		this.head = head;
		this.chest = chest;
		this.legs = legs;
		this.feet = feet;
	}

	public String getArmorSetId() {
		return armorSetId;
	}

	public Deferred<Item> getHead() {
		return head;
	}

	public Deferred<Item> getChest() {
		return chest;
	}

	public Deferred<Item> getLegs() {
		return legs;
	}

	public Deferred<Item> getFeet() {
		return feet;
	}
}
