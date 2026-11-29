package com.mzmiyazxakii.contr;

import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ContrModEvents {
    private ContrModEvents() {}

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModRegistries.MERCHANT.get(), MerchantNpc.createAttributes().build());
    }
}
