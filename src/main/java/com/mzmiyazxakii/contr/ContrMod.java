package com.mzmiyazxakii.contr;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(ContrMod.MOD_ID)
public class ContrMod {
    public static final String MOD_ID = "contr";
    private static final String PROTOCOL_VERSION = "1";

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, MOD_ID);
    public static final RegistryObject<MenuType<RestrictedInventoryMenu>> RESTRICTED_INVENTORY =
            MENUS.register("restricted_inventory",
                    () -> IForgeMenuType.create(RestrictedInventoryMenu::new));

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MOD_ID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public ContrMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        MENUS.register(modBus);
        CHANNEL.registerMessage(0, OpenRestrictedInventoryPacket.class,
                OpenRestrictedInventoryPacket::encode,
                OpenRestrictedInventoryPacket::decode,
                OpenRestrictedInventoryPacket::handle);
    }
}
