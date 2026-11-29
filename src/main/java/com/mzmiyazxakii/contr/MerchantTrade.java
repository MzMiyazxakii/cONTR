package com.mzmiyazxakii.contr;

import net.minecraft.world.item.ItemStack;

public final class MerchantTrade {
    private final ItemStack result;
    private final long price;

    public MerchantTrade(ItemStack result, long price) {
        if (result.isEmpty() || price < 0) {
            throw new IllegalArgumentException("Invalid merchant trade");
        }
        this.result = result.copy();
        this.price = price;
    }

    public ItemStack getResult() {
        return result.copy();
    }

    public long getPrice() {
        return price;
    }
}
