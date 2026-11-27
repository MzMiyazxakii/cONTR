package ru.mzmiyazaki.contr;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.TradeWithVillagerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.List;

public final class ModNPCs {
    private ModNPCs() {}

    public static void register() {
        MinecraftForge.EVENT_BUS.register(ModNPCs.class);
    }

    public static void ensure(ServerLevel level) {
        BlockPos spawn = level.getSharedSpawnPos();
        AABB area = new AABB(spawn).inflate(96);
        if (!hasNpc(level, area, "contr_shop")) spawn(level, spawn.offset(2, 0, 2), "Лавочник", "contr_shop", VillagerProfession.FARMER);
        if (!hasNpc(level, area, "contr_buyer")) spawn(level, spawn.offset(5, 0, 2), "Скупщик", "contr_buyer", VillagerProfession.BUTCHER);
        if (!hasNpc(level, area, "contr_broker")) spawn(level, spawn.offset(8, 0, 2), "Делец", "contr_broker", VillagerProfession.CLERIC);
        if (!hasNpc(level, area, "contr_fixer")) spawn(level, spawn.offset(11, 0, 2), "Решала", "contr_fixer", VillagerProfession.TOOLSMITH);
    }

    private static boolean hasNpc(ServerLevel level, AABB area, String key) {
        return !level.getEntitiesOfClass(Villager.class, area, v -> v.getPersistentData().getBoolean(key)).isEmpty();
    }

    private static void spawn(ServerLevel level, BlockPos around, String name, String key, VillagerProfession profession) {
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, around.getX(), around.getZ());
        Villager villager = new Villager(EntityType.VILLAGER, level);
        villager.moveTo(around.getX() + 0.5, y, around.getZ() + 0.5, 0, 0);
        villager.setVillagerData(villager.getVillagerData().setProfession(profession));
        villager.setCustomName(Component.literal(name).withStyle(ChatFormatting.GOLD));
        villager.setCustomNameVisible(true);
        villager.setPersistenceRequired();
        villager.setNoAi(true);
        villager.setInvulnerable(true);
        villager.getPersistentData().putBoolean("contr_npc", true);
        villager.getPersistentData().putBoolean(key, true);
        level.addFreshEntity(villager);
    }

    @SubscribeEvent
    public static void interact(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof Villager villager)) return;
        var data = villager.getPersistentData();
        if (!data.getBoolean("contr_shop") && !data.getBoolean("contr_buyer")
                && !data.getBoolean("contr_broker") && !data.getBoolean("contr_fixer")) return;

        event.setCanceled(true);
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        MerchantOffers offers = new MerchantOffers();
        if (data.getBoolean("contr_shop")) fillShop(offers);
        else if (data.getBoolean("contr_buyer")) fillBuyer(offers);
        else if (data.getBoolean("contr_broker")) fillContracts(offers, player);
        else if (data.getBoolean("contr_fixer")) {
            offers.add(new MerchantOffer(new ItemStack(ModItems.CASH.get(), 40), new ItemStack(Items.PAPER), 9999, 0, 0.0F));
        }

        villager.overrideOffers(offers);
        villager.openTradingScreen(player, villager.getDisplayName(), 1);
    }

    private static void fillShop(MerchantOffers offers) {
        add(offers, ModItems.FLOUR.get(), 8);
        add(offers, ModItems.SUGAR.get(), 6);
        add(offers, ModItems.MILK_BOTTLE.get(), 12);
        add(offers, ModItems.CHERRY.get(), 10);
        add(offers, ModItems.ORANGE.get(), 12);
        add(offers, ModItems.SAUSAGE.get(), 14);
        add(offers, ModItems.EMPTY_BOTTLE.get(), 4);
        add(offers, ModItems.COFFEE_BEANS.get(), 18);
        add(offers, ModItems.CUCUMBERS.get(), 9);
        add(offers, ModItems.HONEY.get(), 15);
        add(offers, ModItems.DRAGON_FRUIT.get(), 24);
        add(offers, ModItems.JAM.get(), 16);
        add(offers, ModItems.HONEY.get(), 15);
        add(offers, ModItems.KIRIYESHKI.get(), 13);
        add(offers, ModItems.CHOCOLATE.get(), 18);
        add(offers, ModItems.COOKIE.get(), 9);
        add(offers, ModItems.MARSHMALLOW.get(), 7);
        add(offers, ModItems.CANNED_GOODS.get(), 19);
        add(offers, ModItems.DOSHIRAK.get(), 20);
        add(offers, ModItems.BEER.get(), 32);
        add(offers, ModItems.MARLBORO.get(), 44);
        add(offers, ModItems.OLD_CIGARETTES.get(), 28);
        add(offers, ModItems.FLAVOR_ADDITIVE.get(), 25);
        add(offers, ModItems.KETTLE.get(), 45);
        add(offers, ModItems.COOKING_POT.get(), 60);
        add(offers, ModItems.CUTTING_BOARD.get(), 35);
        add(offers, ModItems.ROLLING_PIN.get(), 25);
        add(offers, ModItems.LOCKPICK.get(), 50);
        add(offers, ModItems.LIGHTER.get(), 18);
        add(offers, ModItems.MATCHES.get(), 6);
        add(offers, ModItems.KNIFE.get(), 32);
        add(offers, ModItems.KEY.get(), 22);
        add(offers, ModItems.AIR_FRESHENER.get(), 16);
        add(offers, ModItems.PHONE.get(), 60);
        add(offers, ModItems.WATCH.get(), 55);
        add(offers, ModItems.MUSIC_RECORD.get(), 40);
        add(offers, ModItems.METRO_BOOK.get(), 48);
        add(offers, ModItems.BOOMBOX.get(), 64);
        add(offers, ModItems.RING.get(), 64);
        add(offers, ModItems.FIREWORKS.get(), 30);
    }

    private static void add(MerchantOffers offers, Item item, int price) {
        offers.add(new MerchantOffer(new ItemStack(ModItems.CASH.get(), price), new ItemStack(item), 9999, 0, 0.0F));
    }

    private static void fillBuyer(MerchantOffers offers) {
        List<Item> goods = List.of(
                ModItems.BURGER.get(), ModItems.FRIES.get(), ModItems.CHIPS.get(), ModItems.JUICE.get(),
                ModItems.FRESH_JUICE.get(), ModItems.COCKTAIL.get(), ModItems.ENERGY_DRINK.get(),
                ModItems.ICE_TEA.get(), ModItems.DOSHIRAK.get(), ModItems.CHOCOLATE.get(),
                ModItems.COOKIE.get(), ModItems.ICE_CREAM.get(), ModItems.CANNED_GOODS.get(),
                ModItems.BEER.get(), ModItems.MARLBORO.get(), ModItems.OLD_CIGARETTES.get(),
                ModItems.COFFEE.get(), ModItems.DRAGON_JUICE.get(), ModItems.DRAGON_DRINK.get(),
                ModItems.KIRIYESHKI.get(), ModItems.JAM.get(), ModItems.PICKLES.get(), ModItems.RING.get(), ModItems.FIREWORKS.get(),
                ModItems.AIR_FRESHENER.get(), ModItems.PHONE.get(), ModItems.WATCH.get(), ModItems.MUSIC_RECORD.get(),
                ModItems.METRO_BOOK.get(), ModItems.BOOMBOX.get(), ModItems.LIGHTER.get(), ModItems.MATCHES.get(),
                ModItems.KNIFE.get(), ModItems.KEY.get()
        );
        for (Item item : goods) {
            if (item instanceof ContrabandItem contraband) {
                ItemStack sample = new ItemStack(item);
                int price = Math.max(1, Math.min(64, contraband.value(sample)));
                offers.add(new MerchantOffer(sample, new ItemStack(ModItems.CASH.get(), price), 9999, 0, 0.0F));
                ItemStack improved = new ItemStack(item);
                improved.getOrCreateTag().putBoolean("contr_additive", true);
                int improvedPrice = Math.max(1, Math.min(64, contraband.value(improved)));
                offers.add(new MerchantOffer(improved, new ItemStack(ModItems.CASH.get(), improvedPrice), 9999, 0, 0.0F));
            }
        }
    }

    private static void fillContracts(MerchantOffers offers, ServerPlayer player) {
        int rep = player.getPersistentData().getInt("contr_rep");
        contract(offers, ModItems.BURGER.get(), 8, 42);
        contract(offers, ModItems.JUICE.get(), 10, 38);
        contract(offers, ModItems.CHIPS.get(), 12, 32);
        if (rep >= 10) {
            contract(offers, ModItems.DOSHIRAK.get(), 8, 48);
            contract(offers, ModItems.COFFEE.get(), 8, 46);
        }
        if (rep >= 20) {
            contract(offers, ModItems.ENERGY_DRINK.get(), 6, 60);
            contract(offers, ModItems.COCKTAIL.get(), 5, 64);
        }
        if (rep >= 40) {
            contract(offers, ModItems.DRAGON_JUICE.get(), 5, 64);
            contract(offers, ModItems.DRAGON_DRINK.get(), 5, 64);
        }
    }

    private static void contract(MerchantOffers offers, Item item, int count, int reward) {
        offers.add(new MerchantOffer(new ItemStack(item, count), new ItemStack(ModItems.CASH.get(), reward), 9999, 5, 0.0F));
    }

    @SubscribeEvent
    public static void onTrade(TradeWithVillagerEvent event) {
        if (!(event.getAbstractVillager() instanceof Villager villager)) return;
        var data = villager.getPersistentData();
        var player = event.getEntity();
        MerchantOffer offer = event.getMerchantOffer();

        if (data.getBoolean("contr_buyer") && offer.getCostA().getItem() instanceof ContrabandItem item) {
            int heat = player.getPersistentData().getInt("contr_heat");
            heat = Math.min(100, heat + item.heat(offer.getCostA()) * offer.getCostA().getCount());
            player.getPersistentData().putInt("contr_heat", heat);
            player.sendSystemMessage(Component.literal("Товар принят. Жара: " + heat + "/100").withStyle(heat >= 70 ? ChatFormatting.RED : ChatFormatting.YELLOW));
            if (heat >= 70 && player.getRandom().nextFloat() < 0.28F) {
                player.sendSystemMessage(Component.literal("Слишком много шума. Патруль вышел на твой след!").withStyle(ChatFormatting.RED));
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 100, 0));
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DARKNESS, 50, 0));
                player.getPersistentData().putInt("contr_heat", Math.max(25, heat - 20));
            }
        } else if (data.getBoolean("contr_broker")) {
            int rep = player.getPersistentData().getInt("contr_rep") + 5;
            player.getPersistentData().putInt("contr_rep", rep);
            player.sendSystemMessage(Component.literal("Заказ выполнен. Репутация: " + rep).withStyle(ChatFormatting.GOLD));
        } else if (data.getBoolean("contr_fixer")) {
            int heat = Math.max(0, player.getPersistentData().getInt("contr_heat") - 35);
            player.getPersistentData().putInt("contr_heat", heat);
            player.sendSystemMessage(Component.literal("Вопрос улажен. Жара снижена до " + heat + "/100").withStyle(ChatFormatting.GREEN));
        }
    }
}
