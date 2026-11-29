package com.mzmiyazxakii.contr;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ContrMod.MOD_ID)
public class ContrMod {
    public static final String MOD_ID = "contr";

    public ContrMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModRegistries.ENTITY_TYPES.register(bus);
        ModRegistries.MENU_TYPES.register(bus);
        ContrNetwork.register();
    }
}
