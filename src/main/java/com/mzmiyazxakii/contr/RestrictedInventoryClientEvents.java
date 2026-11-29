package com.mzmiyazxakii.contr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.client.event.RegisterMenuScreensEvent;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
class RestrictedInventoryClientModEvents {
    @SubscribeEvent
    public static void registerScreens(FMLClientSetupEvent event) {
        event.enqueueWork(() -> net.minecraft.client.gui.screens.MenuScreens.register(
                ContrMod.RESTRICTED_INVENTORY.get(), RestrictedInventoryScreen::new));
    }
}

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
class RestrictedInventoryClientForgeEvents {
    @SubscribeEvent
    public static void onInventoryScreen(ScreenEvent.Opening event) {
        if (event.getScreen() instanceof InventoryScreen) {
            event.setCanceled(true);
            ContrMod.CHANNEL.sendToServer(new OpenRestrictedInventoryPacket());
        }
    }

    @SubscribeEvent
    public static void restrictSelectedHotbarSlot(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && minecraft.player.getInventory().selected > 3) {
            minecraft.player.getInventory().selected = 0;
        }
    }

    @SubscribeEvent
    public static void renderRestrictedHotbar(RenderGuiOverlayEvent.Pre event) {
        if (!VanillaGuiOverlay.HOTBAR.id().equals(event.getOverlay().id())) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        event.setCanceled(true);
        GuiGraphics graphics = event.getGuiGraphics();
        Inventory inventory = minecraft.player.getInventory();
        int slotSize = 22;
        int startX = (event.getWindow().getGuiScaledWidth() - slotSize * 4) / 2;
        int y = event.getWindow().getGuiScaledHeight() - 23;

        for (int i = 0; i < 4; i++) {
            int x = startX + i * slotSize;
            int background = inventory.selected == i ? 0xFFE0B34C : 0xFF777777;
            graphics.fill(x, y, x + 22, y + 22, background);
            graphics.fill(x + 1, y + 1, x + 21, y + 21, 0xFF292929);
            ItemStack stack = inventory.getItem(i);
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, x + 3, y + 3);
                graphics.renderItemDecorations(minecraft.font, stack, x + 3, y + 3);
            }
        }
    }
}
