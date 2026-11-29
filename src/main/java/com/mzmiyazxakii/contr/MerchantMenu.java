package com.mzmiyazxakii.contr;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class MerchantMenu extends AbstractContainerMenu {
    private final int merchantId;

    public MerchantMenu(int containerId, Inventory inventory, FriendlyByteBuf buffer) {
        this(containerId, inventory, buffer.readInt());
    }

    public MerchantMenu(int containerId, Inventory inventory, int merchantId) {
        super(ModRegistries.MERCHANT_MENU.get(), containerId);
        this.merchantId = merchantId;
    }

    public java.util.List<MerchantTrade> getOffers() {
        return MerchantTradeRegistry.getTrades();
    }

    @Override
    public boolean clickMenuButton(Player player, int buttonId) {
        if (player.level().isClientSide) return true;
        MerchantTrade trade = MerchantTradeRegistry.get(buttonId);
        if (trade == null || !(player.level() instanceof net.minecraft.server.level.ServerLevel serverLevel)) {
            return false;
        }

        SharedMoneyData money = SharedMoneyData.get(serverLevel.getServer());
        if (!money.trySpend(trade.getPrice())) {
            return false;
        }

        ItemStack purchased = trade.getResult();
        if (!player.getInventory().add(purchased)) {
            player.drop(purchased, false);
        }
        player.getInventory().setChanged();
        ContrNetwork.broadcastMoney(serverLevel.getServer(), money.getBalance());
        return true;
    }

    @Override
    public boolean stillValid(Player player) {
        Entity entity = player.level().getEntity(merchantId);
        if (player.level().isClientSide && entity == null) return true;
        return entity instanceof MerchantNpc && player.distanceToSqr(entity) <= 64.0D;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }
}
