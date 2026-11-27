package ru.mzmiyazaki.contr;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Contr.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Contr.MODID);
    public static final RegistryObject<Block> SMUGGLER_BARREL = BLOCKS.register("smuggler_barrel",
        () -> new BarrelBlock(BlockBehaviour.Properties.copy(Blocks.BARREL).mapColor(MapColor.COLOR_BROWN).strength(3.0f)));
    public static final RegistryObject<Item> SMUGGLER_BARREL_ITEM = ModItems.ITEMS.register("smuggler_barrel",
        () -> new BlockItem(SMUGGLER_BARREL.get(), new Item.Properties()));
}
