package net.firefoxsalesman.dungeonsgear.registry;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

public class SoundEventInit {

	public static final Deferred<SoundEvent> SOUL_WIZARD_APPEAR = registerSoundEvents(
			"entity.soul_wizard.appear");
	public static final Deferred<SoundEvent> SOUL_WIZARD_HURT = registerSoundEvents(
			"entity.soul_wizard.hurt");
	public static final Deferred<SoundEvent> SOUL_WIZARD_SHOOT = registerSoundEvents(
			"entity.soul_wizard.shoot");
	public static final Deferred<SoundEvent> SOUL_WIZARD_PROJECTILE_IMPACT = registerSoundEvents(
			"entity.soul_wizard.projectile_impact");
	public static final Deferred<SoundEvent> SOUL_WIZARD_FLY_LOOP = registerSoundEvents(
			"entity.soul_wizard.fly_loop");

	private static Deferred<SoundEvent> registerSoundEvents(String name) {
		return DungeonsGear.REGISTRAR.register(Registries.SOUND_EVENT, GeneralHelper.modLoc(name),
				() -> SoundEvent.createVariableRangeEvent(GeneralHelper.modLoc(name)));
	}

	public static void init() {
	}
}
