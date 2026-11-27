package ru.mzmiyazaki.contr;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
public class ModTabs {
 public static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Contr.MODID);
 public static final RegistryObject<CreativeModeTab> MAIN=TABS.register("main",()->CreativeModeTab.builder()
  .title(Component.translatable("itemGroup.contr.main"))
  .icon(()->new ItemStack(ModItems.BURGER.get()))
  .displayItems((params,output)->ModItems.ITEMS.getEntries().forEach(e->output.accept(e.get())))
  .build());
}
