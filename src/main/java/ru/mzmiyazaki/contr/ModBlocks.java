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
 public static final DeferredRegister<Block> BLOCKS=DeferredRegister.create(ForgeRegistries.BLOCKS,Contr.MODID);
 public static final DeferredRegister<net.minecraft.world.level.block.entity.BlockEntityType<?>> BLOCK_ENTITIES=DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES,Contr.MODID);
 public static final RegistryObject<Block> SMUGGLER_BARREL=BLOCKS.register("smuggler_barrel",()->new Block(BlockBehaviour.Properties.copy(Blocks.BARREL).mapColor(MapColor.COLOR_BROWN).strength(3.0f)));
 public static final RegistryObject<Item> SMUGGLER_BARREL_ITEM=ModItems.ITEMS.register("smuggler_barrel",()->new BlockItem(SMUGGLER_BARREL.get(),new Item.Properties()));
 public static final RegistryObject<Block> SECRET_CACHE=BLOCKS.register("secret_cache",()->new SecretCacheBlock(BlockBehaviour.Properties.copy(Blocks.BARREL).mapColor(MapColor.COLOR_GRAY).strength(10.0f).noOcclusion()));
 public static final RegistryObject<BlockEntityType<SecretCacheBlockEntity>> SECRET_CACHE_ENTITY=BLOCK_ENTITIES.register("secret_cache",()->BlockEntityType.Builder.of(SecretCacheBlockEntity::new,SECRET_CACHE.get()).build(null));
 public static final RegistryObject<Item> SECRET_CACHE_ITEM=ModItems.ITEMS.register("secret_cache",()->new BlockItem(SECRET_CACHE.get(),new Item.Properties()));
}
