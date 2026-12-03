package net.firefoxsalesman.dungeonsgear.registry;

import dev.obscuria.fragmentum.api.registry.Deferred;
import kotlin.jvm.functions.Function0;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.ArrowHoarderEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.BagOfSoulsEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.BeastBossEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.BeehiveEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.CowardiceEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.DeathBarterEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.DeflectEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.FinalShoutEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.FortuneOfTheSeaEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.FrenziedEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.HealthSynergyEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.OpulentShieldEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.RecklessEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.chest.RecyclerEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.feet.DodgeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.feet.RushEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.feet.SpeedSynergyEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.feet.SwiftfootedEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.feet.VoidDodgeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.BeastBurstEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.BeastSurgeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.CooldownEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.FireFocusEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.LightningFocusEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.PoisonFocusEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.PotionBarrierEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.head.SoulFocusEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.AcrobatEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.AltruisticEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.BurningEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.ChillingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.ElectrifiedEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.FireTrailEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.GravityPulseEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.LifeStealAuraEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.MeleeAuraEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.MultiRollEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.PotionAuraEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.SnowballEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.SpeedAuraEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.armor.legs.TumblebeeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.ArtifactSynergyEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.BusyBeeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.ChainsEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.CommittedEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.CriticalHitEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.EchoEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.ExplodingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.FreezingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.GuardingStrikeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.IllagersBaneEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.LeechingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.PainCycleEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.ProspectorEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.RadianceEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.RampagingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.RushdownEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.ShockwaveEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.SoulSiphonEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.StunningEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.SwirlingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.ThunderingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.VoidStrikeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee.WeakeningEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.AnimaConduitEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.DynamoEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.EnigmaResonatorEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.GravityEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.MastersCallEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.PoisonCloudEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.RefreshmentEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.melee_ranged.UnchantingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.AccelerateEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.BonusShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.BurstBowstringEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.ChainReactionEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.CooldownShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.ExplodingShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.FreezingShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.FuseShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.GaleShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.GravityShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.GrowingEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.HarpoonShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.OverchargeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.RadianceShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.ReplenishEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.RicochetEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.RollChargeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.SuperchargeEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.TempoTheftEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.VelocityEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.VoidShotEnchantment;
import net.firefoxsalesman.dungeonsgear.enchantments.ranged.WildRageEnchantment;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;

public class EnchantmentInit {
	public static Deferred<AnimaConduitEnchantment> ANIMA_CONDUIT = mkEnchantment("anima_conduit",
			AnimaConduitEnchantment::new);
	public static Deferred<EnigmaResonatorEnchantment> ENIGMA_RESONATOR = mkEnchantment("enigma_resonator",
			EnigmaResonatorEnchantment::new);
	public static Deferred<FuseShotEnchantment> FUSE_SHOT = mkEnchantment("fuse_shot",
			FuseShotEnchantment::new);
	public static Deferred<GravityEnchantment> GRAVITY = mkEnchantment("gravity",
			GravityEnchantment::new);
	public static Deferred<MastersCallEnchantment> MASTERS_CALL = mkEnchantment("masters_call",
			MastersCallEnchantment::new);
	public static Deferred<PoisonCloudEnchantment> POISON_CLOUD = mkEnchantment("poison_cloud",
			PoisonCloudEnchantment::new);
	public static Deferred<DynamoEnchantment> DYNAMO = mkEnchantment("dynamo",
			() -> new DynamoEnchantment());
	public static Deferred<RefreshmentEnchantment> REFRESHMENT = mkEnchantment("refreshment",
			RefreshmentEnchantment::new);
	public static Deferred<ArtifactSynergyEnchantment> ARTIFACT_SYNERGY = mkEnchantment("artifact_synergy",
			() -> new ArtifactSynergyEnchantment());
	public static Deferred<ExplodingShotEnchantment> EXPLODING_SHOT = mkEnchantment("exploding_shot",
			ExplodingShotEnchantment::new);
	public static Deferred<HarpoonShotEnchantment> HARPOON_SHOT = mkEnchantment("harpoon_shot",
			() -> new HarpoonShotEnchantment());
	public static Deferred<FreezingEnchantment> FREEZING = mkEnchantment("freezing",
			FreezingEnchantment::new);
	public static Deferred<BusyBeeEnchantment> BUSY_BEE = mkEnchantment("busy_bee",
			BusyBeeEnchantment::new);
	public static Deferred<ChainsEnchantment> CHAINS = mkEnchantment("chains",
			ChainsEnchantment::new);
	public static Deferred<CommittedEnchantment> COMMITTED = mkEnchantment("committed",
			CommittedEnchantment::new);
	public static Deferred<CriticalHitEnchantment> CRITICAL_HIT = mkEnchantment("critical_hit",
			CriticalHitEnchantment::new);
	public static Deferred<EchoEnchantment> ECHO = mkEnchantment("echo", EchoEnchantment::new);
	public static Deferred<ExplodingEnchantment> EXPLODING = mkEnchantment("exploding",
			ExplodingEnchantment::new);
	public static Deferred<GuardingStrikeEnchantment> GUARDING_STRIKE = mkEnchantment("guarding_strike",
			GuardingStrikeEnchantment::new);
	public static Deferred<IllagersBaneEnchantment> ILLAGERS_BANE = mkEnchantment("illagers_bane",
			IllagersBaneEnchantment::new);
	public static Deferred<LeechingEnchantment> LEECHING = mkEnchantment("leeching",
			LeechingEnchantment::new);
	public static Deferred<PainCycleEnchantment> PAIN_CYCLE = mkEnchantment("pain_cycle",
			PainCycleEnchantment::new);
	public static Deferred<ProspectorEnchantment> PROSPECTOR = mkEnchantment("prospector",
			ProspectorEnchantment::new);
	public static Deferred<RadianceEnchantment> RADIANCE = mkEnchantment("radiance",
			RadianceEnchantment::new);
	public static Deferred<RampagingEnchantment> RAMPAGING = mkEnchantment("rampaging",
			RampagingEnchantment::new);
	public static Deferred<RushdownEnchantment> RUSHDOWN = mkEnchantment("rushdown",
			RushdownEnchantment::new);
	public static Deferred<ShockwaveEnchantment> SHOCKWAVE = mkEnchantment("shockwave",
			ShockwaveEnchantment::new);
	public static Deferred<SoulSiphonEnchantment> SOUL_SIPHON = mkEnchantment("soul_siphon",
			SoulSiphonEnchantment::new);
	public static Deferred<StunningEnchantment> STUNNING = mkEnchantment("stunning",
			StunningEnchantment::new);
	public static Deferred<SwirlingEnchantment> SWIRLING = mkEnchantment("swirling",
			SwirlingEnchantment::new);
	public static Deferred<ThunderingEnchantment> THUNDERING = mkEnchantment("thundering",
			ThunderingEnchantment::new);
	public static Deferred<UnchantingEnchantment> UNCHANTING = mkEnchantment("unchanting",
			UnchantingEnchantment::new);
	public static Deferred<VoidStrikeEnchantment> VOID_STRIKE = mkEnchantment("void_strike",
			VoidStrikeEnchantment::new);
	public static Deferred<WeakeningEnchantment> WEAKENING = mkEnchantment("weakening",
			WeakeningEnchantment::new);
	public static Deferred<AccelerateEnchantment> ACCELERATE = mkEnchantment("accelerate",
			AccelerateEnchantment::new);
	public static Deferred<BonusShotEnchantment> BONUS_SHOT = mkEnchantment("bonus_shot",
			BonusShotEnchantment::new);
	public static Deferred<BurstBowstringEnchantment> BURST_BOWSTRING = mkEnchantment("burst_bowstring",
			() -> new BurstBowstringEnchantment());

	public static Deferred<ChainReactionEnchantment> CHAIN_REACTION = mkEnchantment("chain_reaction",
			ChainReactionEnchantment::new);
	public static Deferred<CooldownShotEnchantment> COOLDOWN_SHOT = mkEnchantment("cooldown_shot",
			CooldownShotEnchantment::new);
	public static Deferred<FreezingShotEnchantment> FREEZING_SHOT = mkEnchantment("freezing_shot",
			FreezingShotEnchantment::new);
	public static Deferred<GaleShotEnchantment> GALE_SHOT = mkEnchantment("gale_shot",
			GaleShotEnchantment::new);
	public static Deferred<GravityShotEnchantment> GRAVITY_SHOT = mkEnchantment("gravity_shot",
			GravityShotEnchantment::new);
	public static Deferred<GrowingEnchantment> GROWING = mkEnchantment("growing",
			GrowingEnchantment::new);
	public static Deferred<OverchargeEnchantment> OVERCHARGE = mkEnchantment("overcharge",
			OverchargeEnchantment::new);
	public static Deferred<RadianceShotEnchantment> RADIANCE_SHOT = mkEnchantment("radiance_shot",
			RadianceShotEnchantment::new);
	public static Deferred<ReplenishEnchantment> REPLENISH = mkEnchantment("replenish",
			ReplenishEnchantment::new);
	public static Deferred<RicochetEnchantment> RICOCHET = mkEnchantment("ricochet",
			RicochetEnchantment::new);
	public static Deferred<RollChargeEnchantment> ROLL_CHARGE = mkEnchantment("roll_charge",
			() -> new RollChargeEnchantment());

	public static Deferred<SuperchargeEnchantment> SUPERCHARGE = mkEnchantment("supercharge",
			SuperchargeEnchantment::new);
	public static Deferred<TempoTheftEnchantment> TEMPO_THEFT = mkEnchantment("tempo_theft",
			TempoTheftEnchantment::new);
	public static Deferred<VelocityEnchantment> VELOCITY = mkEnchantment("velocity",
			VelocityEnchantment::new);
	public static Deferred<VoidShotEnchantment> VOID_SHOT = mkEnchantment("void_shot",
			VoidShotEnchantment::new);
	public static Deferred<WildRageEnchantment> WILD_RAGE = mkEnchantment("wild_rage", WildRageEnchantment::new);

	public static Deferred<AcrobatEnchantment> ACROBAT = mkEnchantment("acrobat", AcrobatEnchantment::new);
	public static Deferred<BagOfSoulsEnchantment> BAG_OF_SOULS = mkEnchantment("bag_of_souls",
			BagOfSoulsEnchantment::new);
	public static Deferred<BeastBossEnchantment> BEAST_BOSS = mkEnchantment("beast_boss",
			BeastBossEnchantment::new);
	public static Deferred<BeehiveEnchantment> BEEHIVE = mkEnchantment("beehive", BeehiveEnchantment::new);
	public static Deferred<CowardiceEnchantment> COWARDICE = mkEnchantment("cowardice", CowardiceEnchantment::new);
	public static Deferred<DeathBarterEnchantment> DEATH_BARTER = mkEnchantment("death_barter",
			DeathBarterEnchantment::new);
	public static Deferred<DeflectEnchantment> DEFLECT = mkEnchantment("deflect", DeflectEnchantment::new);
	public static Deferred<ElectrifiedEnchantment> ELECTRIFIED = mkEnchantment("electrified",
			ElectrifiedEnchantment::new);
	public static Deferred<FinalShoutEnchantment> FINAL_SHOUT = mkEnchantment("final_shout",
			FinalShoutEnchantment::new);
	public static Deferred<FortuneOfTheSeaEnchantment> FORTUNE_OF_THE_SEA = mkEnchantment("fortune_of_the_sea",
			FortuneOfTheSeaEnchantment::new);
	public static Deferred<FrenziedEnchantment> FRENZIED = mkEnchantment("frenzied", FrenziedEnchantment::new);
	public static Deferred<HealthSynergyEnchantment> HEALTH_SYNERGY = mkEnchantment("health_synergy",
			HealthSynergyEnchantment::new);
	public static Deferred<OpulentShieldEnchantment> OPULENT_SHIELD = mkEnchantment("opulent_shield",
			OpulentShieldEnchantment::new);
	public static Deferred<RecklessEnchantment> RECKLESS = mkEnchantment("reckless",
			RecklessEnchantment::new);
	public static Deferred<RecyclerEnchantment> RECYCLER = mkEnchantment("recycler",
			() -> new RecyclerEnchantment());
	public static Deferred<DodgeEnchantment> DODGE = mkEnchantment("dodge", DodgeEnchantment::new);
	public static Deferred<RushEnchantment> RUSH = mkEnchantment("rush", RushEnchantment::new);
	public static Deferred<SpeedSynergyEnchantment> SPEED_SYNERGY = mkEnchantment("speed_synergy",
			SpeedSynergyEnchantment::new);
	public static Deferred<VoidDodgeEnchantment> VOID_DODGE = mkEnchantment("void_dodge",
			VoidDodgeEnchantment::new);
	public static Deferred<ArrowHoarderEnchantment> ARROW_HOARDER = mkEnchantment("arrow_hoarder",
			() -> new ArrowHoarderEnchantment());
	public static Deferred<BeastBurstEnchantment> BEAST_BURST = mkEnchantment("beast_burst",
			BeastBurstEnchantment::new);
	public static Deferred<BeastSurgeEnchantment> BEAST_SURGE = mkEnchantment("beast_surge",
			BeastSurgeEnchantment::new);
	public static Deferred<CooldownEnchantment> COOLDOWN = mkEnchantment("cooldown",
			CooldownEnchantment::new);
	public static Deferred<FireFocusEnchantment> FIRE_FOCUS = mkEnchantment("fire_focus",
			FireFocusEnchantment::new);
	public static Deferred<FireTrailEnchantment> FIRE_TRAIL = mkEnchantment("fire_trail",
			() -> new FireTrailEnchantment());
	public static Deferred<LightningFocusEnchantment> LIGHTNING_FOCUS = mkEnchantment("lightning_focus",
			LightningFocusEnchantment::new);
	public static Deferred<MultiRollEnchantment> MULTI_ROLL = mkEnchantment("multi_roll",
			() -> new MultiRollEnchantment());
	public static Deferred<PoisonFocusEnchantment> POISON_FOCUS = mkEnchantment("poison_focus",
			PoisonFocusEnchantment::new);
	public static Deferred<PotionBarrierEnchantment> POTION_BARRIER = mkEnchantment("potion_barrier",
			PotionBarrierEnchantment::new);
	public static Deferred<SoulFocusEnchantment> SOUL_FOCUS = mkEnchantment("soul_focus",
			SoulFocusEnchantment::new);
	public static Deferred<AltruisticEnchantment> ALTRUISTIC = mkEnchantment("altruistic",
			AltruisticEnchantment::new);
	public static Deferred<BurningEnchantment> BURNING = mkEnchantment("burning",
			BurningEnchantment::new);
	public static Deferred<ChillingEnchantment> CHILLING = mkEnchantment("chilling",
			ChillingEnchantment::new);
	public static Deferred<GravityPulseEnchantment> GRAVITY_PULSE = mkEnchantment("gravity_pulse",
			GravityPulseEnchantment::new);
	public static Deferred<LifeStealAuraEnchantment> LIFE_STEAL_AURA = mkEnchantment("life_steal_aura",
			LifeStealAuraEnchantment::new);
	public static Deferred<MeleeAuraEnchantment> MELEE_AURA = mkEnchantment("melee_aura",
			MeleeAuraEnchantment::new);
	public static Deferred<PotionAuraEnchantment> POTION_AURA = mkEnchantment("potion_aura",
			PotionAuraEnchantment::new);
	public static Deferred<SnowballEnchantment> SNOWBALL = mkEnchantment("snowball",
			SnowballEnchantment::new);
	public static Deferred<SwiftfootedEnchantment> SWIFTFOOTED = mkEnchantment("swiftfooted",
			() -> new SwiftfootedEnchantment());
	public static Deferred<TumblebeeEnchantment> TUMBLEBEE = mkEnchantment("tumblebee",
			() -> new TumblebeeEnchantment());
	public static Deferred<SpeedAuraEnchantment> SPEED_AURA = mkEnchantment("speed_aura",
			SpeedAuraEnchantment::new);

	private static <T extends Enchantment> Deferred<T> mkEnchantment(String name, Function0<T> fn) {
		return DungeonsGear.REGISTRAR.register(Registries.ENCHANTMENT, GeneralHelper.modLoc(name), fn)
				.as();
	}

	public static void init() {
	}
}
