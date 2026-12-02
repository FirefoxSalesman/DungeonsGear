package net.firefoxsalesman.dungeonsgear.registry;

import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.utilities.GeneralHelper;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;

public class ParticleInit {
	public static final Deferred<SimpleParticleType> SOUL_DUST = registerParticle("soul_dust");

	private static Deferred<SimpleParticleType> registerParticle(String name) {
		return DungeonsGear.REGISTRAR.register(Registries.PARTICLE_TYPE, GeneralHelper.modLoc(name),
				() -> new SimpleParticleType(true)).as();
	}

	public static void init() {

	}
}
