package com.mzmiyazxakii.contr;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RestrictedInventoryEvents {
    @SubscribeEvent
    public static void restrictServerHotbar(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) {
            return;
        }

        if (event.player.getInventory().selected > 3) {
            event.player.getInventory().selected = 0;
        }
    }
}
