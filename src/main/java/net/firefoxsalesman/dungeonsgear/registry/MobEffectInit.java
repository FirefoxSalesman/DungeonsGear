package net.firefoxsalesman.dungeonsgear.registry;

import dev.obscuria.fragmentum.api.registry.Deferred;
import kotlin.jvm.functions.Function0;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.effects.CustomEffect;
import net.firefoxsalesman.dungeonsgear.effects.PartyStarterEffect;
import net.firefoxsalesman.dungeonsgear.effects.ShieldingEffect;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.firefoxsalesman.dungeonslibs.attribute.AttributeRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class MobEffectInit {
	public static Deferred<MobEffect> SHIELDING = registerMobEffects("shielding",
			() -> new ShieldingEffect(MobEffectCategory.BENEFICIAL, 10044730));
	public static Deferred<MobEffect> SOUL_PROTECTION = registerMobEffects("soul_protection",
			() -> new CustomEffect(MobEffectCategory.BENEFICIAL, 2445989));
	public static Deferred<MobEffect> STUNNED = registerMobEffects("stunned",
			() -> new CustomEffect(MobEffectCategory.HARMFUL, 4738376));
	public static Deferred<MobEffect> PARTY_STARTER = registerMobEffects("party_starter",
			() -> new PartyStarterEffect(MobEffectCategory.BENEFICIAL, 0xE25822));
	public static Deferred<MobEffect> VOID_STRIKE = registerMobEffects("void_strike",
			() -> new CustomEffect(MobEffectCategory.HARMFUL, 0X272736));
	public static Deferred<MobEffect> VOID_SHOT = registerMobEffects("void_shot",
			() -> new CustomEffect(MobEffectCategory.HARMFUL, 0X272736));
	public static Deferred<MobEffect> DYNAMO = registerMobEffects("dynamo",
			() -> new CustomEffect(MobEffectCategory.BENEFICIAL, 0xFFBB2E));
	public static Deferred<MobEffect> LIFE_STEAL = registerMobEffects("life_steal",
			() -> new CustomEffect(MobEffectCategory.BENEFICIAL, 0x660901).addAttributeModifier(
					AttributeRegistry.LIFE_STEAL.get(), "ba815a35-c0d4-4bbd-b932-76a916d44eb9",
					0.05F, AttributeModifier.Operation.ADDITION));
	public static Deferred<MobEffect> BOW_CHARGE = registerMobEffects("bow_charge",
			() -> new CustomEffect(MobEffectCategory.BENEFICIAL, 0x3571D4));

	private static Deferred<MobEffect> registerMobEffects(String name, Function0<? extends MobEffect> fn) {
		return DungeonsGear.REGISTRAR.register(Registries.MOB_EFFECT, GeneralHelper.modLoc(name), fn);
	}

	public static void init() {

	}
}
