package net.firefoxsalesman.dungeonsgear.registry;

import dev.obscuria.fragmentum.api.client.ClientRegistrar;
import dev.obscuria.fragmentum.api.client.FragmentumClientRegistry;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.client.renderer.BeamEntityRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.ghosts.SoulWizardRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.projectiles.SoulWizardOrbRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.totem.BuzzyNestRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.totem.FireworksDisplayRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.totem.TotemOfRegenerationRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.totem.TotemOfShieldingRenderer;
import net.firefoxsalesman.dungeonsgear.client.renderer.totem.TotemOfSoulProtectionRenderer;

public class ClientInit {
	public static void init() {
		ClientRegistrar registrar = FragmentumClientRegistry.INSTANCE.registrar(DungeonsGear.MOD_ID);
		registrar.registerEntityRenderer(EntityTypeInit.BUZZY_NEST, BuzzyNestRenderer::new);
		registrar.registerEntityRenderer(EntityTypeInit.FIREWORKS_DISPLAY, FireworksDisplayRenderer::new);

		registrar.registerEntityRenderer(EntityTypeInit.TOTEM_OF_SHIELDING,
				TotemOfShieldingRenderer::new);
		registrar.registerEntityRenderer(EntityTypeInit.TOTEM_OF_REGENERATION,
				TotemOfRegenerationRenderer::new);
		registrar.registerEntityRenderer(EntityTypeInit.TOTEM_OF_SOUL_PROTECTION,
				TotemOfSoulProtectionRenderer::new);
		registrar.registerEntityRenderer(EntityTypeInit.BEAM_ENTITY, BeamEntityRenderer::new);
		registrar.registerEntityRenderer(EntityTypeInit.SOUL_WIZARD, SoulWizardRenderer::new);
		registrar.registerEntityRenderer(EntityTypeInit.SOUL_WIZARD_ORB, SoulWizardOrbRenderer::new);
	}
}
