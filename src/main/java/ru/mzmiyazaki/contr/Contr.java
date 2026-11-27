package ru.mzmiyazaki.contr;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;

@Mod(Contr.MODID)
public class Contr {
    public static final String MODID = "contr";
    public Contr() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        ModBlocks.BLOCK_ENTITIES.register(bus);
        ModSounds.SOUNDS.register(bus);
        ModCommands.register();
        ContrEvents.register();
    }
}
