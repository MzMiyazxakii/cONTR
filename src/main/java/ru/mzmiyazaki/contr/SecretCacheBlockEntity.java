package ru.mzmiyazaki.contr;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SecretCacheBlockEntity extends BlockEntity implements Container, net.minecraft.world.MenuProvider {
 private NonNullList<ItemStack> items=NonNullList.withSize(27,ItemStack.EMPTY);
 public SecretCacheBlockEntity(BlockPos pos,BlockState state){super(ModBlocks.SECRET_CACHE_ENTITY.get(),pos,state);}
 @Override public Component getDisplayName(){return Component.literal("Секретный тайник");}
 @Override public AbstractContainerMenu createMenu(int id,Inventory inventory,Player player){return ChestMenu.threeRows(id,inventory,this);}
 @Override public void load(CompoundTag tag){super.load(tag);items=NonNullList.withSize(27,ItemStack.EMPTY);ContainerHelper.loadAllItems(tag,items);}
 @Override protected void saveAdditional(CompoundTag tag){super.saveAdditional(tag);ContainerHelper.saveAllItems(tag,items);}
 @Override public int getContainerSize(){return 27;}
 @Override public boolean isEmpty(){for(ItemStack s:items)if(!s.isEmpty())return false;return true;}
 @Override public ItemStack getItem(int slot){return slot>=0&&slot<items.size()?items.get(slot):ItemStack.EMPTY;}
 @Override public ItemStack removeItem(int slot,int amount){ItemStack stack=ContainerHelper.removeItem(items,slot,amount);if(!stack.isEmpty())setChanged();return stack;}
 @Override public ItemStack removeItemNoUpdate(int slot){return ContainerHelper.takeItem(items,slot);}
 @Override public void setItem(int slot,ItemStack stack){if(slot<0||slot>=items.size())return;if(stack.getCount()>getMaxStackSize())stack.setCount(getMaxStackSize());items.set(slot,stack);setChanged();}
 @Override public boolean stillValid(Player player){return level!=null&&level.getBlockEntity(worldPosition)==this&&player.distanceToSqr(worldPosition.getX()+.5,worldPosition.getY()+.5,worldPosition.getZ()+.5)<=64.0;}
 @Override public void clearContent(){for(int i=0;i<items.size();i++)items.set(i,ItemStack.EMPTY);setChanged();}
}
