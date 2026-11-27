package ru.mzmiyazaki.contr;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraft.world.entity.player.Player;

public class ContrEvents {
    public static void register() { MinecraftForge.EVENT_BUS.register(ContrEvents.class); }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player p = event.getEntity();
        if (p.level().isClientSide) return;
        ModNPCs.ensure((net.minecraft.server.level.ServerLevel) p.level());
        if (p.getPersistentData().getBoolean("contr_started")) return;
        p.getPersistentData().putBoolean("contr_started", true);
        p.getInventory().placeItemBackInInventory(new ItemStack(ModItems.CASH.get(), 250));
        p.sendSystemMessage(Component.literal("Тебе оставили 250 наличных. Найди у точки появления Лавочника, Скупщика, Дельца и Решалу.").withStyle(ChatFormatting.GOLD));
    }

    @SubscribeEvent
    public static void playerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
        Player p = event.player;
        if (p.tickCount % 1200 == 0) {
            int heat = p.getPersistentData().getInt("contr_heat");
            if (heat > 0) p.getPersistentData().putInt("contr_heat", heat - 1);
        }
    }

    @SubscribeEvent
    public static void applyAdditive(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        if (player.level().isClientSide || event.getHand() != InteractionHand.MAIN_HAND) return;
        ItemStack additive = player.getMainHandItem();
        ItemStack product = player.getOffhandItem();
        if (additive.is(ModItems.FLAVOR_ADDITIVE.get()) && product.getItem() instanceof ContrabandItem && !product.getOrCreateTag().getBoolean("contr_additive")) {
            product.getOrCreateTag().putBoolean("contr_additive", true);
            if (!player.getAbilities().instabuild) additive.shrink(1);
            player.sendSystemMessage(Component.literal("Добавка улучшила товар: цена продажи +25%, но жара выше").withStyle(ChatFormatting.LIGHT_PURPLE));
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void brewAtCauldron(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (player.level().isClientSide || event.getHand() != InteractionHand.MAIN_HAND) return;
        BlockPos pos = event.getPos();
        if (!player.level().getBlockState(pos).is(Blocks.WATER_CAULDRON)) return;
        ItemStack held = event.getItemStack();
        ItemStack result = brew(player, held);
        if (result != null) {
            if (!player.getAbilities().instabuild) held.shrink(1);
            player.getInventory().placeItemBackInInventory(result);
            player.level().setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 3);
            player.sendSystemMessage(Component.literal("Смесь готова").withStyle(ChatFormatting.GOLD));
            event.setCanceled(true);
        }
    }

    private static ItemStack brew(Player p, ItemStack held) {
        if (held.is(ModItems.CHERRY.get()) && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.EMPTY_BOTTLE.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.SUGAR.get(), 1); take(p, ModItems.EMPTY_BOTTLE.get(), 1); return new ItemStack(ModItems.JUICE.get());
        }
        if (held.is(ModItems.ORANGE.get()) && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.EMPTY_BOTTLE.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.SUGAR.get(), 1); take(p, ModItems.EMPTY_BOTTLE.get(), 1); return new ItemStack(ModItems.FRESH_JUICE.get());
        }
        if (held.is(ModItems.COFFEE_BEANS.get()) && count(p, ModItems.MILK_BOTTLE.get()) >= 1 && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.MILK_BOTTLE.get(), 1); take(p, ModItems.SUGAR.get(), 1); return new ItemStack(ModItems.COFFEE.get());
        }
        if (held.is(ModItems.FLOUR.get()) && count(p, ModItems.SAUSAGE.get()) >= 1 && count(p, ModItems.MILK_BOTTLE.get()) >= 1 && count(p, ModItems.COOKING_POT.get()) >= 1) {
            take(p, ModItems.SAUSAGE.get(), 1); take(p, ModItems.MILK_BOTTLE.get(), 1); return new ItemStack(ModItems.BURGER.get());
        }
        if (held.is(ModItems.JUICE.get()) && count(p, ModItems.COFFEE.get()) >= 1 && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.COFFEE.get(), 1); take(p, ModItems.SUGAR.get(), 1); return new ItemStack(ModItems.ENERGY_DRINK.get());
        }
        if (held.is(ModItems.MARSHMALLOW.get()) && count(p, ModItems.CHOCOLATE.get()) >= 1 && count(p, ModItems.COOKING_POT.get()) >= 1) {
            take(p, ModItems.CHOCOLATE.get(), 1); return new ItemStack(ModItems.COCKTAIL.get());
        }
        if (held.is(ModItems.DRAGON_FRUIT.get()) && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.EMPTY_BOTTLE.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.SUGAR.get(), 1); take(p, ModItems.EMPTY_BOTTLE.get(), 1); return new ItemStack(ModItems.DRAGON_JUICE.get());
        }
        if (held.is(ModItems.CUCUMBERS.get()) && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.COOKING_POT.get()) >= 1) {
            take(p, ModItems.SUGAR.get(), 1); return new ItemStack(ModItems.PICKLES.get());
        }
        if (held.is(ModItems.DRAGON_JUICE.get()) && count(p, ModItems.ENERGY_DRINK.get()) >= 1 && count(p, ModItems.COFFEE_BEANS.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.ENERGY_DRINK.get(), 1); take(p, ModItems.COFFEE_BEANS.get(), 1); return new ItemStack(ModItems.DRAGON_DRINK.get());
        }
        return null;
    }

    private static int count(Player p, net.minecraft.world.item.Item item) { return p.getInventory().countItem(item); }
    private static void take(Player p, net.minecraft.world.item.Item item, int n) {
        for (int i = 0; i < p.getInventory().items.size() && n > 0; i++) {
            ItemStack s = p.getInventory().items.get(i);
            if (s.is(item)) { int d = Math.min(n, s.getCount()); s.shrink(d); n -= d; }
        }
    }
}
