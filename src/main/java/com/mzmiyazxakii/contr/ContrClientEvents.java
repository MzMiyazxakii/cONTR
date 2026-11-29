package com.mzmiyazxakii.contr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ContrClientEvents {
    private ContrClientEvents() {}

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(ModRegistries.MERCHANT_MENU.get(), MerchantScreen::new));
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModRegistries.MERCHANT.get(), MerchantRenderer::new);
    }

    public static class MerchantRenderer extends MobRenderer<MerchantNpc, PlayerModel<MerchantNpc>> {
        private static final ResourceLocation TEXTURE =
                new ResourceLocation(ContrMod.MOD_ID, "textures/entity/merchant.png");

        public MerchantRenderer(EntityRendererProvider.Context context) {
            super(context, new PlayerModel<MerchantNpc>(context.bakeLayer(ModelLayers.PLAYER), false) {
                @Override
                public void setupAnim(MerchantNpc entity, float limbSwing, float limbSwingAmount,
                                      float ageInTicks, float netHeadYaw, float headPitch) {
                    super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

                    // Направление рассчитывается отдельно на каждом клиенте:
                    // торговец смотрит именно на локального игрока, даже в мультиплеере.
                    Minecraft minecraft = Minecraft.getInstance();
                    if (minecraft.player == null || minecraft.player.isSpectator()) return;

                    var player = minecraft.player;
                    double dx = player.getX() - entity.getX();
                    double dy = player.getEyeY() - entity.getEyeY();
                    double dz = player.getZ() - entity.getZ();
                    double horizontalDistance = Math.sqrt(dx * dx + dz * dz);

                    float targetYaw = (float) (Math.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F;
                    float relativeYaw = Mth.clamp(Mth.wrapDegrees(targetYaw - entity.getYRot()), -80.0F, 80.0F);
                    float targetPitch = (float) -(Math.atan2(dy, horizontalDistance) * (180.0D / Math.PI));

                    head.yRot = (float) Math.toRadians(relativeYaw);
                    head.xRot = Mth.clamp((float) Math.toRadians(targetPitch),
                            (float) Math.toRadians(-35.0F), (float) Math.toRadians(35.0F));
                }
            }, 0.5F);
        }

        @Override
        public ResourceLocation getTextureLocation(MerchantNpc entity) { return TEXTURE; }
    }
}
