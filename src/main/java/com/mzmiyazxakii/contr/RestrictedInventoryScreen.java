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
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);

        graphics.fill(leftPos, topPos, leftPos + imageWidth, topPos + imageHeight, 0xFF252525);
        graphics.fill(leftPos, topPos, leftPos + imageWidth, topPos + 2, 0xFF555555);
        graphics.fill(leftPos, topPos + imageHeight - 2, leftPos + imageWidth, topPos + imageHeight, 0xFF111111);
        graphics.fill(leftPos, topPos, leftPos + 2, topPos + imageHeight, 0xFF555555);
        graphics.fill(leftPos + imageWidth - 2, topPos, leftPos + imageWidth, topPos + imageHeight, 0xFF111111);

        hoveredSlot = null;
        for (Slot slot : menu.slots) {
            int x = leftPos + slot.x;
            int y = topPos + slot.y;
            boolean secret = slot.index >= 4;

            // Ordinary slots are dark; secret pockets are solid red across the entire slot.
            int border = secret ? 0xFFFF0000 : 0xFF777777;
            int inside = secret ? 0xFFFF0000 : 0xFF292929;
            graphics.fill(x - 1, y - 1, x + 17, y + 17, border);
            graphics.fill(x, y, x + 16, y + 16, inside);

            if (!slot.getItem().isEmpty()) {
                graphics.renderItem(slot.getItem(), x, y);
                graphics.renderItemDecorations(font, slot.getItem(), x, y);
            }

            if (mouseX >= x - 1 && mouseX < x + 17 && mouseY >= y - 1 && mouseY < y + 17) {
                hoveredSlot = slot;
            }
        }

        ItemStack carried = menu.getCarried();
        if (!carried.isEmpty()) {
            graphics.renderItem(carried, mouseX - 8, mouseY - 8);
            graphics.renderItemDecorations(font, carried, mouseX - 8, mouseY - 8);
        }

        renderLabels(graphics, mouseX, mouseY);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        // Intentionally no extra labels or decorative text.
    }
}
