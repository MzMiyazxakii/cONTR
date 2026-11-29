package com.mzmiyazxakii.contr;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RestrictedInventoryEvents {
    @SubscribeEvent
    public static void restrictServerHotbar(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) {
            return;
        }

        // Первые четыре слота обычные, следующие два секретные.
        // Оба типа доступны для выбора и использования предметов.
        if (event.player.getInventory().selected > 5) {
            event.player.getInventory().selected = 0;
        }
    }

    @SubscribeEvent
    public static void restrictItemPickup(EntityItemPickupEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide) {
            return;
        }

        ItemEntity itemEntity = event.getItem();
        ItemStack remaining = itemEntity.getItem().copy();
        int inserted = insertIntoAvailableSlots(player.getInventory(), remaining);

        // Отменяем ванильный подбор: он ищет свободное место во всём инвентаре.
        event.setCanceled(true);

        if (inserted <= 0) {
            return;
        }

        if (remaining.isEmpty()) {
            itemEntity.discard();
        } else {
            itemEntity.setItem(remaining);
        }

        player.take(itemEntity, inserted);
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.2F,
                (player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 0.7F + 1.0F);
        player.getInventory().setChanged();
    }

    private static int insertIntoAvailableSlots(Inventory inventory, ItemStack incoming) {
        int inserted = 0;

        for (int slot = 0; slot < 6 && !incoming.isEmpty(); slot++) {
            ItemStack current = inventory.getItem(slot);

            if (current.isEmpty()) {
                int amount = Math.min(incoming.getCount(), incoming.getMaxStackSize());
                inventory.setItem(slot, incoming.copyWithCount(amount));
                incoming.shrink(amount);
                inserted += amount;
            } else if (ItemStack.isSameItemSameTags(current, incoming)) {
                int room = Math.min(current.getMaxStackSize(), inventory.getMaxStackSize()) - current.getCount();
                if (room > 0) {
                    int amount = Math.min(room, incoming.getCount());
                    current.grow(amount);
                    incoming.shrink(amount);
                    inserted += amount;
                }
            }
        }

        return inserted;
    }
}
