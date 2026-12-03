package net.firefoxsalesman.dungeonsgear.items.artifacts;

import net.firefoxsalesman.dungeonsgear.capabilities.combo.Combo;
import net.firefoxsalesman.dungeonsgear.capabilities.combo.ComboHelper;
import net.firefoxsalesman.dungeonslibs.items.artifacts.ArtifactItem;
import net.firefoxsalesman.dungeonslibs.items.artifacts.ArtifactUseContext;
import net.firefoxsalesman.dungeonslibs.network.BreakItemMessage;
import net.firefoxsalesman.dungeonsgear.network.NetworkHandler;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class HarpoonQuiverItem extends ArtifactItem {
	public static final String HARPOON_QUIVER = "HarpoonQuiver";

	public HarpoonQuiverItem(Properties properties) {
		super(properties);
	}

	public InteractionResultHolder<ItemStack> procArtifact(ArtifactUseContext c) {
		Player playerIn = c.getPlayer();
		ItemStack itemstack = c.getItemStack();

		Combo comboCap = ComboHelper.getComboCapability(playerIn);
		comboCap.setHarpoonCount(5);

		itemstack.hurtAndBreak(1, playerIn,
				(entity) -> NetworkHandler.sendToAllTrackingAndSelf(entity,
						new BreakItemMessage(entity.getId(), itemstack)));
		ArtifactItem.putArtifactOnCooldown(playerIn, itemstack.getItem());
		return new InteractionResultHolder<>(InteractionResult.SUCCESS, itemstack);
	}

	@Override
	public int getCooldownInSeconds() {
		return 30;
	}

	@Override
	public int getDurationInSeconds() {
		return 0;
	}
}
