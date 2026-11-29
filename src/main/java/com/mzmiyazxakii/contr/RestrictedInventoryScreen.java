package com.mzmiyazxakii.contr;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class RestrictedInventoryScreen extends AbstractContainerScreen<RestrictedInventoryMenu> {
    public RestrictedInventoryScreen(RestrictedInventoryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 120;
        inventoryLabelY = 1000;
        titleLabelY = 1000;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int left = leftPos;
        int top = topPos;

        graphics.fill(left, top, left + imageWidth, top + imageHeight, 0xFF252525);
        graphics.fill(left, top, left + imageWidth, top + 2, 0xFF555555);
        graphics.fill(left, top + imageHeight - 2, left + imageWidth, top + imageHeight, 0xFF111111);
        graphics.fill(left, top, left + 2, top + imageHeight, 0xFF555555);
        graphics.fill(left + imageWidth - 2, top, left + imageWidth, top + imageHeight, 0xFF111111);

        // The two secret slots are deliberately solid red, including their full interiors.
        graphics.fill(left + 70, top + 81, left + 88, top + 99, 0xFFFF0000);
        graphics.fill(left + 88, top + 81, left + 106, top + 99, 0xFFFF0000);
    }

    @Override
    protected void renderSlot(GuiGraphics graphics, Slot slot) {
        if (slot.index < 4) {
            super.renderSlot(graphics, slot);
            return;
        }

        int x = leftPos + slot.x;
        int y = topPos + slot.y;
        graphics.fill(x, y, x + 16, y + 16, 0xFFFF0000);

        ItemStack stack = slot.getItem();
        if (!stack.isEmpty()) {
            graphics.renderItem(stack, x, y);
            graphics.renderItemDecorations(font, stack, x, y);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        // Intentionally no extra labels or decorative text.
    }
}
