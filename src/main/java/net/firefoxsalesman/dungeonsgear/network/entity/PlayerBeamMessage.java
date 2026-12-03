package net.firefoxsalesman.dungeonsgear.network.entity;

import dev.obscuria.fragmentum.api.network.PacketPayload;
import net.firefoxsalesman.dungeonsgear.entities.ArtifactBeamEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class PlayerBeamMessage implements PacketPayload {

	private final int beamEntityID;
	private final double positionX;
	private final double positionY;
	private final double positionZ;
	private final float xRot;
	private final float yRot;
	private final float xRotO;
	private final float yRotO;

	public static final PacketPayload.Info<PlayerBeamMessage> INFO = new PacketPayload.Info<>(
			PlayerBeamMessage.class,
			PlayerBeamMessage::encode,
			PlayerBeamMessage::decode,
			PlayerBeamMessage::handle);

	public PlayerBeamMessage(ArtifactBeamEntity artifactBeamEntity) {
		this.beamEntityID = artifactBeamEntity.getId();
		this.positionX = artifactBeamEntity.position().x;
		this.positionY = artifactBeamEntity.position().y;
		this.positionZ = artifactBeamEntity.position().z;
		this.xRot = artifactBeamEntity.getXRot();
		this.yRot = artifactBeamEntity.getYRot();
		this.xRotO = artifactBeamEntity.xRotO;
		this.yRotO = artifactBeamEntity.yRotO;
	}

	public PlayerBeamMessage(int beamEntityID, double positionX, double positionY, double positionZ, float xRot,
			float yRot, float xRotO, float yRotO) {
		this.beamEntityID = beamEntityID;
		this.positionX = positionX;
		this.positionY = positionY;
		this.positionZ = positionZ;
		this.xRot = xRot;
		this.yRot = yRot;
		this.xRotO = xRotO;
		this.yRotO = yRotO;
	}

	private static void encode(PlayerBeamMessage packet, FriendlyByteBuf buf) {
		buf.writeInt(packet.beamEntityID);
		buf.writeDouble(packet.positionX);
		buf.writeDouble(packet.positionY);
		buf.writeDouble(packet.positionZ);
		buf.writeFloat(packet.xRot);
		buf.writeFloat(packet.yRot);
		buf.writeFloat(packet.xRotO);
		buf.writeFloat(packet.yRotO);
	}

	private static PlayerBeamMessage decode(FriendlyByteBuf buf) {
		return new PlayerBeamMessage(
				buf.readInt(),
				buf.readDouble(),
				buf.readDouble(),
				buf.readDouble(),
				buf.readFloat(),
				buf.readFloat(),
				buf.readFloat(),
				buf.readFloat());
	}

	private static void handle(Player player, PlayerBeamMessage packet) {
		if (!(player instanceof ServerPlayer serverPlayer))
			return;

		Entity entity = serverPlayer.level().getEntity(packet.beamEntityID);
		if (!(entity instanceof ArtifactBeamEntity artifactBeamEntity))
			return;

		if (artifactBeamEntity.getOwner() != serverPlayer)
			return;

		artifactBeamEntity.setPos(packet.positionX, packet.positionY, packet.positionZ);
		artifactBeamEntity.setXRot(packet.xRot);
		artifactBeamEntity.setYRot(packet.yRot);
		artifactBeamEntity.xRotO = packet.xRotO;
		artifactBeamEntity.yRotO = packet.yRotO;
	}

	@Override
	public Info<?> info() {
		return INFO;
	}
}
