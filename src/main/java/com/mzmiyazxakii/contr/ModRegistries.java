package com.mzmiyazxakii.contr;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModRegistries {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ContrMod.MOD_ID);
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, ContrMod.MOD_ID);

    public static final RegistryObject<EntityType<MerchantNpc>> MERCHANT =
            ENTITY_TYPES.register("merchant", () -> EntityType.Builder
                    .of(MerchantNpc::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build("merchant"));

    public static final RegistryObject<MenuType<MerchantMenu>> MERCHANT_MENU =
            MENU_TYPES.register("merchant", () -> IForgeMenuType.create(MerchantMenu::new));

    private ModRegistries() {}
}
