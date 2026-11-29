package com.mzmiyazxakii.contr;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public class MerchantScreen extends AbstractContainerScreen<MerchantMenu> {
    public MerchantScreen(MerchantMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 220;
        imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        for (int i = 0; i < menu.getOffers().size() && i < 5; i++) {
            final int tradeId = i;
            int y = topPos + 34 + i * 25;
            addRenderableWidget(Button.builder(Component.literal("Купить"), button -> {
                if (minecraft != null && minecraft.gameMode != null)
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, tradeId);
            }).bounds(leftPos + 154, y, 56, 20).build());
        }
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        int x = leftPos, y = topPos;
        g.fill(x, y, x + imageWidth, y + imageHeight, 0xFF201A16);
        g.fill(x + 2, y + 2, x + imageWidth - 2, y + imageHeight - 2, 0xFF403329);
        g.fill(x + 5, y + 5, x + imageWidth - 5, y + 27, 0xFF191512);
        g.fill(x + 5, y + 29, x + imageWidth - 5, y + imageHeight - 5, 0xFF302820);
        g.fill(x + 5, y + 28, x + imageWidth - 5, y + 29, 0xFF80684B);

        if (menu.getOffers().isEmpty()) {
            g.drawCenteredString(font, "Ассортимент пока пуст", x + imageWidth / 2, y + 78, 0xFFB7A58D);
            return;
        }
        for (int i = 0; i < menu.getOffers().size() && i < 5; i++) {
            MerchantTrade trade = menu.getOffers().get(i);
            int rowY = y + 34 + i * 25;
            if ((i & 1) == 0) g.fill(x + 7, rowY - 2, x + imageWidth - 7, rowY + 21, 0x553F3329);
            ItemStack stack = trade.getResult();
            g.renderItem(stack, x + 12, rowY);
            g.renderItemDecorations(font, stack, x + 12, rowY);
            g.drawString(font, stack.getHoverName(), x + 35, rowY + 5, 0xFFE9DDC9, false);
            g.drawString(font, trade.getPrice() + " $", x + 112, rowY + 5, 0xFFFFD36A, false);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        g.drawString(font, "Торговец", 8, 10, 0xFFF4E7D2, false);
        g.drawString(font, "Баланс: " + ClientMoneyData.get() + " $", 112, 10, 0xFFFFD36A, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
    }
}
