package ru.mzmiyazaki.contr;

import net.minecraft.world.item.Item;

public class ContrabandItem extends Item {
    private final int value;
    private final int heat;
    public ContrabandItem(Properties properties, int value, int heat) {
        super(properties);
        this.value = value;
        this.heat = heat;
    }
    public int value() { return value; }
    public int heat() { return heat; }
}
