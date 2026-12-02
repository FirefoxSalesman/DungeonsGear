package net.firefoxsalesman.dungeonsgear.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import static net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper.modLoc;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.entities.ArtifactBeamEntity;
import net.firefoxsalesman.dungeonsgear.entities.BuzzyNestEntity;
import net.firefoxsalesman.dungeonsgear.entities.FireworksDisplayEntity;
import net.firefoxsalesman.dungeonsgear.entities.SoulWizardEntity;
import net.firefoxsalesman.dungeonsgear.entities.SoulWizardOrbEntity;
import net.firefoxsalesman.dungeonsgear.entities.TotemOfRegenerationEntity;
import net.firefoxsalesman.dungeonsgear.entities.TotemOfShieldingEntity;
import net.firefoxsalesman.dungeonsgear.entities.TotemOfSoulProtectionEntity;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;

public final class EntityTypeInit {

	public static final Deferred<EntityType<BuzzyNestEntity>> BUZZY_NEST = registerTotem("buzzy_nest",
			BuzzyNestEntity::new);

	public static final Deferred<EntityType<TotemOfRegenerationEntity>> TOTEM_OF_REGENERATION = registerTotem(
			"totem_of_regeneration", TotemOfRegenerationEntity::new);

	public static final Deferred<EntityType<TotemOfShieldingEntity>> TOTEM_OF_SHIELDING = registerTotem(
			"totem_of_shielding", TotemOfShieldingEntity::new);

	public static final Deferred<EntityType<TotemOfSoulProtectionEntity>> TOTEM_OF_SOUL_PROTECTION = registerTotem(
			"totem_of_soul_protection", TotemOfSoulProtectionEntity::new);

	public static final Deferred<EntityType<ArtifactBeamEntity>> BEAM_ENTITY = registerTotem("beam_entity",
			ArtifactBeamEntity::new);

	public static final Deferred<EntityType<FireworksDisplayEntity>> FIREWORKS_DISPLAY = registerTotem(
			"fireworks_display", FireworksDisplayEntity::new);

	public static final Deferred<EntityType<SoulWizardEntity>> SOUL_WIZARD = registerEntity("soul_wizard",
			EntityType.Builder.of(SoulWizardEntity::new, MobCategory.MONSTER).sized(0.25F, 1.0F)
					.clientTrackingRange(8));

	public static final Deferred<EntityType<SoulWizardOrbEntity>> SOUL_WIZARD_ORB = registerEntity(
			"soul_wizard_orb",
			EntityType.Builder.<SoulWizardOrbEntity>of(SoulWizardOrbEntity::new, MobCategory.MISC)
					.fireImmune().sized(0.3F, 0.3F).updateInterval(1));

	private static <P extends Entity> Deferred<EntityType<P>> registerTotem(String name,
			EntityType.EntityFactory<P> factory) {
		return registerEntity(name,
				EntityType.Builder.<P>of(factory, MobCategory.MISC).fireImmune()
						.setShouldReceiveVelocityUpdates(false).sized(2.0F, 1.0F)
						.clientTrackingRange(6).updateInterval(2));
	}

	public static void init() {
	}

	private static <T extends Entity> Deferred<EntityType<T>> registerEntity(String key,
			EntityType.Builder<T> builder) {
		return DungeonsGear.REGISTRAR.register(Registries.ENTITY_TYPE,
				GeneralHelper.modLoc(key), () -> builder.build(modLoc(key).toString())).as();

	}
}
