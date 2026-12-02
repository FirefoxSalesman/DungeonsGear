package net.firefoxsalesman.dungeonsgear;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import dev.obscuria.fragmentum.api.registry.Deferred;
import dev.obscuria.fragmentum.api.registry.FragmentumRegistry;
import dev.obscuria.fragmentum.api.registry.Registrar;
import net.firefoxsalesman.dungeonsgear.capabilities.GearCapabilities;
import net.firefoxsalesman.dungeonsgear.combat.ParcoolEvents;
import net.firefoxsalesman.dungeonsgear.config.DungeonsGearConfig;
import net.firefoxsalesman.dungeonsgear.items.DualWieldItemProperties;
import net.firefoxsalesman.dungeonsgear.items.GearRangedItemModelProperties;
import net.firefoxsalesman.dungeonsgear.loot.ModLootFunctionTypes;
import net.firefoxsalesman.dungeonsgear.network.NetworkHandler;
import net.firefoxsalesman.dungeonsgear.registry.AttributeInit;
import net.firefoxsalesman.dungeonsgear.registry.EnchantmentInit;
import net.firefoxsalesman.dungeonsgear.registry.EntityTypeInit;
import net.firefoxsalesman.dungeonsgear.registry.ItemInit;
import net.firefoxsalesman.dungeonsgear.registry.MobEffectInit;
import net.firefoxsalesman.dungeonsgear.registry.ParticleInit;
import net.firefoxsalesman.dungeonsgear.registry.SoundEventInit;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.firefoxsalesman.dungeonslibs.client.ClientProxy;
import net.firefoxsalesman.dungeonsgear.entities.SoulWizardEntity;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.firefoxsalesman.dungeonslibs.network.CommonProxy;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(DungeonsGear.MOD_ID)
public class DungeonsGear {
	// Define mod id in a common place for everything to reference
	public static final String MOD_ID = "dungeonsgear";
	// Directly reference a slf4j logger
	public static final Logger LOGGER = LogUtils.getLogger();

	public static CommonProxy PROXY;
	public static Registrar REGISTRAR = FragmentumRegistry.INSTANCE.registrar(MOD_ID);

	public DungeonsGear() {
		FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
		FMLJavaModLoadingContext.get().getModEventBus().addListener(this::doClientStuff);

		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		modEventBus.addListener(this::commonSetup);

		MinecraftForge.EVENT_BUS.register(this);
		modEventBus.addListener(this::addCreative);

		new DungeonsGearConfig();
		PROXY = DistExecutor.safeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
		ParticleInit.register(modEventBus);
		GearCapabilities.setupCapabilities();
		AttributeInit.register(modEventBus);
		SoundEventInit.register(modEventBus);
		EntityTypeInit.register(modEventBus);
		FMLJavaModLoadingContext.get().getModEventBus().addListener(this::initEntityTypeAttributes);
		ItemInit.init();
		MobEffectInit.register(modEventBus);
		EnchantmentInit.register(modEventBus);
		ModLootFunctionTypes.register(modEventBus);

		GeneralHelper.PARCOOL.runIfLoaded(() -> () -> new ParcoolEvents().register());
	}

	private void commonSetup(final FMLCommonSetupEvent event) {
	}

	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.COMBAT)
			ItemInit.getEntries().forEach((Deferred<Item> item) -> event.accept(item));
	}

	private void setup(final FMLCommonSetupEvent event) {
		event.enqueueWork(NetworkHandler::init);
		GlobalEvents.registerCombatRoll();
	}

	// You can use SubscribeEvent and let the Event Bus discover methods to call
	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
	}

	private void doClientStuff(final FMLClientSetupEvent event) {
		GearRangedItemModelProperties.init();
		new DualWieldItemProperties();
	}

	// You can use EventBusSubscriber to automatically register all static methods
	// in the class annotated with @SubscribeEvent
	@Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
		}
	}

	public void initEntityTypeAttributes(EntityAttributeCreationEvent event) {
		event.put(EntityTypeInit.SOUL_WIZARD.get(), SoulWizardEntity.setCustomAttributes().build());
	}
}
