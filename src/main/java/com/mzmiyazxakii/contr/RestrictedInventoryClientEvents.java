package com.mzmiyazxakii.contr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RestrictedInventoryClientEvents {
    private static final int SECRET_FILL = 0xB8E00000;
    private static final int SECRET_BORDER_DARK = 0xFF650000;
    private static final int SECRET_BORDER_LIGHT = 0xFFFF4545;

    @SubscribeEvent
    public static void renderHotbarSecrets(RenderGuiOverlayEvent.Post event) {
        if (event.getOverlay() != VanillaGuiOverlay.HOTBAR.type()) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        GuiGraphics graphics = event.getGuiGraphics();
        int left = event.getWindow().getGuiScaledWidth() / 2 - 91;
        int top = event.getWindow().getGuiScaledHeight() - 22;

        // Секретные карманы занимают 5-й и 6-й слоты стандартного хотбара.
        for (int slot = 4; slot <= 5; slot++) {
            int x = left + slot * 20 + 1;
            int y = top + 1;

            // Сдвигаем только красную подложку и её края, не сам предмет.
            drawSecretSlot(graphics, x + 2, y + 2, 18, 18);

            ItemStack stack = minecraft.player.getInventory().getItem(slot);
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, x + 2, y + 2);
                graphics.renderItemDecorations(minecraft.font, stack, x + 2, y + 2);
            }
        }
    }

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
            if (slot.container != playerInventory) {
                continue;
            }

            int inventoryIndex = slot.getSlotIndex();
            boolean normal = inventoryIndex >= 0 && inventoryIndex <= 3;
            boolean secret = inventoryIndex == 4 || inventoryIndex == 5;
            if (normal) {
                continue;
            }

            int x = left + slot.x;
            int y = top + slot.y;
            if (secret) {
                drawSecretSlot(graphics, x - 1, y - 1, 18, 18);
            } else {
                graphics.fill(x - 1, y - 1, x + 17, y + 17, 0xFF777777);
            }

            ItemStack stack = slot.getItem();
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, x, y);
                graphics.renderItemDecorations(minecraft.font, stack, x, y);
            }
        }
    }

    private static void drawSecretSlot(GuiGraphics graphics, int x, int y, int width, int height) {
        graphics.fill(x - 1, y - 1, x + width + 1, y + height + 1, SECRET_BORDER_DARK);
        graphics.fill(x, y, x + width, y + height, SECRET_FILL);
        graphics.fill(x, y, x + width, y + 1, SECRET_BORDER_LIGHT);
        graphics.fill(x, y, x + 1, y + height, SECRET_BORDER_LIGHT);
        graphics.fill(x, y + height - 1, x + width, y + height, SECRET_BORDER_DARK);
        graphics.fill(x + width - 1, y, x + width, y + height, SECRET_BORDER_DARK);
    }

    @SubscribeEvent
    public static void blockUnavailableInventorySlots(ScreenEvent.MouseButtonPressed.Pre event) {
        if (isBlockedInventorySlot(event.getScreen(), event.getMouseX(), event.getMouseY())) {
            event.setCanceled(true);
        }
    }

    // Не даём завершить перенос предмета отпусканием кнопки над серым слотом.
    @SubscribeEvent
    public static void blockDropIntoUnavailableSlot(ScreenEvent.MouseButtonReleased.Pre event) {
        if (isBlockedInventorySlot(event.getScreen(), event.getMouseX(), event.getMouseY())) {
            event.setCanceled(true);
        }
    }

    // Перехватываем перетаскивание через заблокированные слоты (включая quick-craft).
    @SubscribeEvent
    public static void blockDragAcrossUnavailableSlots(ScreenEvent.MouseDragged.Pre event) {
        if (isBlockedInventorySlot(event.getScreen(), event.getMouseX(), event.getMouseY())) {
            event.setCanceled(true);
        }
    }

    private static boolean isBlockedInventorySlot(net.minecraft.client.gui.screens.Screen currentScreen,
                                                   double screenMouseX, double screenMouseY) {
        if (!(currentScreen instanceof InventoryScreen screen)) {
            return false;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return false;
        }

        Inventory playerInventory = minecraft.player.getInventory();
        double mouseX = screenMouseX - screen.getGuiLeft();
        double mouseY = screenMouseY - screen.getGuiTop();

        for (Slot slot : screen.getMenu().slots) {
            if (mouseX < slot.x - 1 || mouseX >= slot.x + 17
                    || mouseY < slot.y - 1 || mouseY >= slot.y + 17) {
                continue;
            }

            return slot.container != playerInventory || slot.getSlotIndex() < 0
                    || slot.getSlotIndex() > 5;
        }
        return false;
    }
}
