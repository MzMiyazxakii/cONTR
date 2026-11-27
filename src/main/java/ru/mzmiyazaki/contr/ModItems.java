package ru.mzmiyazaki.contr;

import net.minecraft.world.item.*;
import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Contr.MODID);
    private static Item.Properties stack() { return new Item.Properties(); }
    private static Item.Properties food(int nutrition, float saturation) {
        return new Item.Properties().food(new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).alwaysEat().build());
    }
    public static final RegistryObject<Item> CASH = ITEMS.register("cash", () -> new Item(stack()));
    public static final RegistryObject<Item> FLOUR = ITEMS.register("flour", () -> new Item(stack()));
    public static final RegistryObject<Item> SUGAR = ITEMS.register("sugar", () -> new Item(stack()));
    public static final RegistryObject<Item> MILK_BOTTLE = ITEMS.register("milk_bottle", () -> new Item(stack()));
    public static final RegistryObject<Item> CHERRY = ITEMS.register("cherry", () -> new Item(food(2, .2f)));
    public static final RegistryObject<Item> ORANGE = ITEMS.register("orange", () -> new Item(food(3, .3f)));
    public static final RegistryObject<Item> SAUSAGE = ITEMS.register("sausage", () -> new Item(food(3, .3f)));
    public static final RegistryObject<Item> BURGER = ITEMS.register("burger", () -> new ContrabandItem(food(9, .8f), 38, 1));
    public static final RegistryObject<Item> FRIES = ITEMS.register("fries", () -> new ContrabandItem(food(5, .5f), 20, 1));
    public static final RegistryObject<Item> CHIPS = ITEMS.register("chips", () -> new ContrabandItem(food(3, .2f), 14, 1));
    public static final RegistryObject<Item> JUICE = ITEMS.register("juice", () -> new ContrabandItem(food(3, .3f), 22, 1));
    public static final RegistryObject<Item> FRESH_JUICE = ITEMS.register("fresh_juice", () -> new ContrabandItem(food(5, .5f), 34, 1));
    public static final RegistryObject<Item> COCKTAIL = ITEMS.register("cocktail", () -> new ContrabandItem(food(4, .4f), 48, 2));
    public static final RegistryObject<Item> ENERGY_DRINK = ITEMS.register("energy_drink", () -> new ContrabandItem(food(2, .2f), 55, 3));
    public static final RegistryObject<Item> ICE_TEA = ITEMS.register("ice_tea", () -> new ContrabandItem(food(3, .3f), 26, 1));
    public static final RegistryObject<Item> DOSHIRAK = ITEMS.register("doshirak", () -> new ContrabandItem(food(6, .6f), 42, 2));
    public static final RegistryObject<Item> CHOCOLATE = ITEMS.register("chocolate", () -> new ContrabandItem(food(4, .4f), 25, 1));
    public static final RegistryObject<Item> COOKIE = ITEMS.register("cookie", () -> new ContrabandItem(food(3, .3f), 18, 1));
    public static final RegistryObject<Item> ICE_CREAM = ITEMS.register("ice_cream", () -> new ContrabandItem(food(4, .4f), 31, 1));
    public static final RegistryObject<Item> CANNED_GOODS = ITEMS.register("canned_goods", () -> new ContrabandItem(food(5, .5f), 28, 1));
    public static final RegistryObject<Item> BEER = ITEMS.register("beer", () -> new ContrabandItem(food(1, .1f), 45, 3));
    public static final RegistryObject<Item> MARLBORO = ITEMS.register("marlboro", () -> new ContrabandItem(stack(), 62, 4));
    public static final RegistryObject<Item> OLD_CIGARETTES = ITEMS.register("old_cigarettes", () -> new ContrabandItem(stack(), 35, 2));
    public static final RegistryObject<Item> SECRET_KEY = ITEMS.register("secret_key", () -> new Item(stack()));
    public static final RegistryObject<Item> LOCKPICK = ITEMS.register("lockpick", () -> new Item(stack().durability(96)));
    public static final RegistryObject<Item> EMPTY_BOTTLE = ITEMS.register("empty_bottle", () -> new Item(stack()));
    public static final RegistryObject<Item> POTION_BASE = ITEMS.register("potion_base", () -> new Item(stack()));
    public static final RegistryObject<Item> JAM = ITEMS.register("jam", () -> new ContrabandItem(food(4, .4f), 24, 1));
    public static final RegistryObject<Item> MARSHMALLOW = ITEMS.register("marshmallow", () -> new Item(food(2,.2f)));
    public static final RegistryObject<Item> COFFEE_BEANS = ITEMS.register("coffee_beans", () -> new Item(stack()));
    public static final RegistryObject<Item> COFFEE = ITEMS.register("coffee", () -> new ContrabandItem(food(3,.3f), 30, 1));
    public static final RegistryObject<Item> KETTLE = ITEMS.register("kettle", () -> new Item(stack().durability(180)));
    public static final RegistryObject<Item> CUTTING_BOARD = ITEMS.register("cutting_board", () -> new Item(stack().durability(160)));
    public static final RegistryObject<Item> ROLLING_PIN = ITEMS.register("rolling_pin", () -> new Item(stack().durability(160)));
    public static final RegistryObject<Item> COOKING_POT = ITEMS.register("cooking_pot", () -> new Item(stack().durability(240)));
    public static final RegistryObject<Item> FLAVOR_ADDITIVE = ITEMS.register("flavor_additive", () -> new Item(stack()));

    public static final RegistryObject<Item> KIRIYESHKI = ITEMS.register("kiriyeshki", () -> new ContrabandItem(food(4,.3f), 21, 1));
    public static final RegistryObject<Item> CUCUMBERS = ITEMS.register("cucumbers", () -> new Item(food(2,.2f)));
    public static final RegistryObject<Item> PICKLES = ITEMS.register("pickles", () -> new ContrabandItem(food(3,.3f), 29, 1));
    public static final RegistryObject<Item> DRAGON_FRUIT = ITEMS.register("dragon_fruit", () -> new Item(food(4,.4f)));
    public static final RegistryObject<Item> DRAGON_JUICE = ITEMS.register("dragon_juice", () -> new ContrabandItem(food(5,.5f), 52, 2));
    public static final RegistryObject<Item> DRAGON_DRINK = ITEMS.register("dragon_drink", () -> new ContrabandItem(food(3,.3f), 58, 3));
    public static final RegistryObject<Item> HONEY = ITEMS.register("honey", () -> new Item(food(3,.3f)));
    public static final RegistryObject<Item> LIGHTER = ITEMS.register("lighter", () -> new ContrabandItem(stack().durability(64), 18, 1));
    public static final RegistryObject<Item> MATCHES = ITEMS.register("matches", () -> new ContrabandItem(stack(), 6, 1));
    public static final RegistryObject<Item> KNIFE = ITEMS.register("knife", () -> new ContrabandItem(stack().durability(180), 32, 2));
    public static final RegistryObject<Item> KEY = ITEMS.register("key", () -> new ContrabandItem(stack(), 22, 1));
    public static final RegistryObject<Item> AIR_FRESHENER = ITEMS.register("air_freshener", () -> new ContrabandItem(stack(), 16, 1));
    public static final RegistryObject<Item> PHONE = ITEMS.register("phone", () -> new ContrabandItem(stack().durability(256), 60, 3));
    public static final RegistryObject<Item> WATCH = ITEMS.register("watch", () -> new ContrabandItem(stack(), 55, 3));
    public static final RegistryObject<Item> MUSIC_RECORD = ITEMS.register("music_record", () -> new ContrabandItem(stack(), 40, 2));
    public static final RegistryObject<Item> METRO_BOOK = ITEMS.register("metro_book", () -> new ContrabandItem(stack(), 48, 2));
    public static final RegistryObject<Item> BOOMBOX = ITEMS.register("boombox", () -> new ContrabandItem(stack().durability(256), 64, 4));
    public static final RegistryObject<Item> RING = ITEMS.register("ring", () -> new ContrabandItem(stack(), 64, 4));
    public static final RegistryObject<Item> FIREWORKS = ITEMS.register("fireworks", () -> new ContrabandItem(stack(), 30, 2));
}
