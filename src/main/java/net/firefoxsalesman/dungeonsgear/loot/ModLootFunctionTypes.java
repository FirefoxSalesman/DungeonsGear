package net.firefoxsalesman.dungeonsgear.loot;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.Serializer;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

public class ModLootFunctionTypes {
	public static final Deferred<LootItemFunctionType> ADD_POTION = register("add_potion",
			new AddPotionLootFunction.Serializer());

	public static void init() {
	}

	private static Deferred<LootItemFunctionType> register(final String name,
			final Serializer<? extends LootItemFunction> serializer) {
		return DungeonsGear.REGISTRAR.register(Registries.LOOT_FUNCTION_TYPE, GeneralHelper.modLoc(name),
				() -> new LootItemFunctionType(serializer));
	}
}
