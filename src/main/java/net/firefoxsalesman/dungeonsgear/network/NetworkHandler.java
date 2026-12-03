package net.firefoxsalesman.dungeonsgear.network;

import dev.obscuria.fragmentum.api.network.FragmentumNetworking;
import dev.obscuria.fragmentum.api.network.PacketPayload;
import dev.obscuria.fragmentum.api.network.PayloadRegistrar;
import net.firefoxsalesman.dungeonsgear.DungeonsGear;
import net.firefoxsalesman.dungeonsgear.network.entity.PlayerBeamMessage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class NetworkHandler {

	public NetworkHandler() {
	}

	public static void init() {
		PayloadRegistrar registrar = FragmentumNetworking.INSTANCE.registrar(DungeonsGear.MOD_ID);
		registrar.registerServerbound(PacketOffhandAttack.INFO);
		registrar.registerServerbound(PlayerBeamMessage.INFO);
	}

	/**
	 * Fragmentum can only send to the players tracking an entity, but these
	 * messages also need to reach the entity itself when it is a player.
	 */
	public static void sendToAllTrackingAndSelf(Entity entity, PacketPayload packet) {
		FragmentumNetworking.INSTANCE.sendToAllTracking(entity, packet);
		if (entity instanceof ServerPlayer player)
			FragmentumNetworking.INSTANCE.sendTo(player, packet);
	}
}
