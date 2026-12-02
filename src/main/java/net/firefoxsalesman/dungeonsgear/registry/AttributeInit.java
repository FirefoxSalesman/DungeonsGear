package net.firefoxsalesman.dungeonsgear.registry;

import static net.firefoxsalesman.dungeonsgear.DungeonsGear.MOD_ID;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class AttributeInit {
	public static final Deferred<Attribute> ATTACK_REACH = mkAttribute("attack_reach", 3.0D);

	public static final Deferred<Attribute> ROLL_COOLDOWN = mkAttribute("roll_cooldown", 180.0D);

	public static final Deferred<Attribute> ROLL_LIMIT = mkAttribute("roll_limit", 1.0D);

	/**
	 * Registers a new attribute with the given name & default value.
	 */
	private static Deferred<Attribute> mkAttribute(String name, double defaultValue) {
		StringBuffer sb = new StringBuffer();
		sb.append("attribute.name.generic.");
		sb.append(MOD_ID);
		sb.append(".");
		sb.append(name);
		Attribute attribute = new RangedAttribute(sb.toString(), defaultValue, 0.0D, 1024.0D).setSyncable(true);
		return DungeonsGear.REGISTRAR.register(Registries.ATTRIBUTE, GeneralHelper.modLoc(name),
				() -> attribute);
	}

	public static void init() {
	}
}
