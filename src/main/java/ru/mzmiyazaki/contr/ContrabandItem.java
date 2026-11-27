package ru.mzmiyazaki.contr;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
public class ContrabandItem extends Item {
 private final int value, heat;
 public ContrabandItem(Properties properties,int value,int heat){super(properties);this.value=value;this.heat=heat;}
 public int value(){return value;}
 public int heat(){return heat;}
 public int value(ItemStack stack){return value+(stack.hasTag() && stack.getTag().getBoolean("contr_additive")?Math.max(5,value/4):0);}
 public int heat(ItemStack stack){return heat+(stack.hasTag() && stack.getTag().getBoolean("contr_additive")?1:0);}
}
