package com.mzmiyazxakii.contr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RestrictedInventoryClientEvents {
    @SubscribeEvent
    public static void renderVanillaInventory(ScreenEvent.Render.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen screen)) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        Inventory playerInventory = minecraft.player.getInventory();
        GuiGraphics graphics = event.getGuiGraphics();
        int left = screen.getGuiLeft();
        int top = screen.getGuiTop();

        for (Slot slot : screen.getMenu().slots) {
            boolean playerSlot = slot.container == playerInventory;
            int inventoryIndex = slot.getSlotIndex();
            boolean normal = playerSlot && inventoryIndex >= 0 && inventoryIndex <= 3;
            boolean secret = playerSlot && (inventoryIndex == 4 || inventoryIndex == 5);

            if (normal) {
                continue;
            }

            int color = secret ? 0xFFFF0000 : 0xFF777777;
            int x = left + slot.x;
            int y = top + slot.y;
            graphics.fill(x - 1, y - 1, x + 17, y + 17, color);

            ItemStack stack = slot.getItem();
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, x, y);
                graphics.renderItemDecorations(minecraft.font, stack, x, y);
            }
        }
    }

    @SubscribeEvent
    public static void blockUnavailableInventorySlots(ScreenEvent.MouseButtonPressed.Pre event) {
        if (!(event.getScreen() instanceof InventoryScreen screen)) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        Inventory playerInventory = minecraft.player.getInventory();
        double mouseX = event.getMouseX() - screen.getGuiLeft();
        double mouseY = event.getMouseY() - screen.getGuiTop();

        for (Slot slot : screen.getMenu().slots) {
            if (mouseX < slot.x - 1 || mouseX >= slot.x + 17
                    || mouseY < slot.y - 1 || mouseY >= slot.y + 17) {
                continue;
            }

            boolean available = slot.container == playerInventory && slot.getSlotIndex() >= 0
                    && slot.getSlotIndex() <= 5;
            if (!available) {
                event.setCanceled(true);
            }
            return;
        }
    }
}
