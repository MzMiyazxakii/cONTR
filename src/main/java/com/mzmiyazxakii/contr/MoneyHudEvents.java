package com.mzmiyazxakii.contr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MoneyHudEvents {
    private MoneyHudEvents() {}

    @SubscribeEvent
    public static void renderMoney(RenderGuiOverlayEvent.Post event) {
        if (event.getOverlay() != VanillaGuiOverlay.HOTBAR.type()) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return;

        GuiGraphics graphics = event.getGuiGraphics();
        String text = "Деньги: " + ClientMoneyData.get() + " $";
        int x = event.getWindow().getGuiScaledWidth() - minecraft.font.width(text) - 8;
        graphics.fill(x - 5, 6, x + minecraft.font.width(text) + 5, 21, 0x88000000);
        graphics.drawString(minecraft.font, text, x, 10, 0xFFFFD36A, false);
    }
}
