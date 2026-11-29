package com.mzmiyazxakii.contr;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.extensions.IForgeMenuType;

public class RestrictedInventoryMenu extends AbstractContainerMenu {
    private final SecretPocketContainer secretPockets;

    public RestrictedInventoryMenu(int containerId, Inventory inventory) {
        this(ContrMod.RESTRICTED_INVENTORY.get(), containerId, inventory);
    }

    public RestrictedInventoryMenu(int containerId, Inventory inventory, FriendlyByteBuf data) {
        this(containerId, inventory);
    }

    private RestrictedInventoryMenu(MenuType<?> type, int containerId, Inventory inventory) {
        super(type, containerId);
        this.secretPockets = new SecretPocketContainer(inventory.player);

        // Only the first four hotbar slots are exposed as ordinary inventory.
        addSlot(new Slot(inventory, 0, 53, 38));
        addSlot(new Slot(inventory, 1, 71, 38));
        addSlot(new Slot(inventory, 2, 89, 38));
        addSlot(new Slot(inventory, 3, 107, 38));

        // Two separate, persistent secret pockets.
        addSlot(new Slot(secretPockets, 0, 71, 82));
        addSlot(new Slot(secretPockets, 1, 89, 82));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        // No shift-click route into the hidden parts of the player's inventory.
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
