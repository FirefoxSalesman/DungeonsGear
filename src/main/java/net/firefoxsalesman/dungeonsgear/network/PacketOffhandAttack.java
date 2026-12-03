package net.firefoxsalesman.dungeonsgear.network;

import dev.obscuria.fragmentum.api.network.PacketPayload;
import net.firefoxsalesman.dungeonsgear.items.interfaces.IDualWieldWeapon;
import net.firefoxsalesman.dungeonsgear.registry.AttributeInit;
import net.firefoxsalesman.dungeonsgear.utilities.PlayerAttackHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class PacketOffhandAttack implements PacketPayload {
	private final int entityID;

	public static final PacketPayload.Info<PacketOffhandAttack> INFO = new PacketPayload.Info<>(
			PacketOffhandAttack.class,
			PacketOffhandAttack::encode,
			PacketOffhandAttack::decode,
			PacketOffhandAttack::handle);

	public PacketOffhandAttack(int entityID) {
		this.entityID = entityID;
	}

	private static void encode(PacketOffhandAttack packet, FriendlyByteBuf buf) {
		buf.writeInt(packet.entityID);
	}

	private static PacketOffhandAttack decode(FriendlyByteBuf buf) {
		return new PacketOffhandAttack(buf.readInt());
	}

	private static void handle(Player player, PacketOffhandAttack packet) {
		if (!(player instanceof ServerPlayer serverPlayer))
			return;

		Entity target = serverPlayer.level().getEntity(packet.entityID);
		if (target == null)
			return;

		ItemStack offhand = serverPlayer.getOffhandItem();
		if (offhand.isEmpty() || !(offhand.getItem() instanceof IDualWieldWeapon))
			return;

		float reach = (float) serverPlayer
				.getAttributeBaseValue(AttributeInit.ATTACK_REACH.get());
		if (serverPlayer.isCreative())
			reach *= 2.0D;

		// This is done to mitigate the difference between the render view entity's
		// position that is checked in the client to the server player entity's
		// position
		float renderViewEntityOffsetFromPlayerMitigator = 0.2F;
		reach += renderViewEntityOffsetFromPlayerMitigator;

		double distanceSquared = serverPlayer.distanceToSqr(target);
		double reachSquared = reach * reach;

		if (reachSquared >= distanceSquared) {
			PlayerAttackHelper.attackTargetEntityWithCurrentOffhandItem(serverPlayer,
					target);
		}

		PlayerAttackHelper.swingArm(serverPlayer, InteractionHand.OFF_HAND);
	}

	@Override
	public Info<?> info() {
		return INFO;
	}
}
