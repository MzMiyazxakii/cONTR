package com.mzmiyazxakii.contr;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.SimpleContainer;
import net.minecraft.world.item.ItemStack;

public class SecretPocketContainer extends SimpleContainer {
    private static final String DATA_KEY = "contr_secret_pockets";
    private final Player owner;
    private boolean ready;

    public SecretPocketContainer(Player owner) {
        super(2);
        this.owner = owner;

        ListTag saved = owner.getPersistentData().getList(DATA_KEY, Tag.TAG_COMPOUND);
        for (int i = 0; i < saved.size(); i++) {
            CompoundTag entry = saved.getCompound(i);
            int slot = entry.getByte("Slot") & 255;
            if (slot >= 0 && slot < getContainerSize()) {
                setItem(slot, ItemStack.of(entry));
            }
        }
        ready = true;
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (!ready || owner.level().isClientSide) {
            return;
        }

        ListTag saved = new ListTag();
        for (int slot = 0; slot < getContainerSize(); slot++) {
            ItemStack stack = getItem(slot);
            if (!stack.isEmpty()) {
                CompoundTag entry = stack.save(new CompoundTag());
                entry.putByte("Slot", (byte) slot);
                saved.add(entry);
            }
        }
        owner.getPersistentData().put(DATA_KEY, saved);
    }
}
