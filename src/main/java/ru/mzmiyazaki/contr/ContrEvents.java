package ru.mzmiyazaki.contr;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.CauldronBlock;
import java.util.*;

public class ContrEvents {
    private static final Random RANDOM = new Random();
    public static void register() { MinecraftForge.EVENT_BUS.register(ContrEvents.class); }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player p=event.getEntity();
        if(p.level().isClientSide || p.getPersistentData().getBoolean("contr_started")) return;
        p.getPersistentData().putBoolean("contr_started",true);
        p.getInventory().placeItemBackInInventory(new ItemStack(ModItems.CASH.get(),250));
        p.sendSystemMessage(Component.literal("Связной оставил тебе 250 наличных. Начни с /contrab shop и бери первый заказ: /contrab contract.").withStyle(ChatFormatting.GOLD));
    }

    @SubscribeEvent
    public static void playerTick(TickEvent.PlayerTickEvent event) {
        if(event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
        Player p=event.player;
        if(p.tickCount % 1200 == 0) { int heat=p.getPersistentData().getInt("contr_heat"); if(heat>0) p.getPersistentData().putInt("contr_heat",heat-1); }
    }

    @SubscribeEvent
    public static void applyAdditive(PlayerInteractEvent.RightClickItem event) {
        Player player=event.getEntity();
        if(player.level().isClientSide || event.getHand()!=InteractionHand.MAIN_HAND) return;
        ItemStack additive=player.getMainHandItem();
        ItemStack product=player.getOffhandItem();
        if(additive.is(ModItems.FLAVOR_ADDITIVE.get()) && product.getItem() instanceof ContrabandItem && !product.getOrCreateTag().getBoolean("contr_additive")) {
            product.getOrCreateTag().putBoolean("contr_additive",true);
            if(!player.getAbilities().instabuild) additive.shrink(1);
            player.sendSystemMessage(Component.literal("Добавка улучшила товар: цена продажи +25%, но жара выше").withStyle(ChatFormatting.LIGHT_PURPLE));
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void interact(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (player.level().isClientSide) return;
        BlockPos pos = event.getPos();
        BlockState state = player.level().getBlockState(pos);
        ItemStack held = event.getItemStack();

        // Котёл: быстрые рецепты варки прямо в заполненном водой ванильном котле.
        if (state.is(Blocks.WATER_CAULDRON) && event.getHand() == InteractionHand.MAIN_HAND) {
            ItemStack result = brew(player, held);
            if (result != null) {
                if (!player.getAbilities().instabuild) held.shrink(1);
                player.getInventory().placeItemBackInInventory(result);
                player.level().setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 3);
                player.sendSystemMessage(Component.literal("Смесь готова").withStyle(ChatFormatting.GOLD));
                event.setCanceled(true);
            }
            return;
        }

        // Скупщик: присесть и нажать по бочке с товаром в руке.
        if (event.getHand() == InteractionHand.MAIN_HAND && (state.getBlock() instanceof BarrelBlock || state.is(Blocks.BARREL) || state.is(ModBlocks.SMUGGLER_BARREL.get())) && player.isShiftKeyDown()
                && held.getItem() instanceof ContrabandItem item) {
            int amount = held.getCount();
            int price = item.value(held) * amount;
            int heat = item.heat(held) * amount;
            if (!player.getAbilities().instabuild) held.shrink(amount);
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.CASH.get(), price));
            progressContract(player, held.getItem(), amount);
            int current = player.getPersistentData().getInt("contr_heat");
            current = Math.min(100, current + heat);
            player.getPersistentData().putInt("contr_heat", current);
            player.sendSystemMessage(Component.literal("Сделка закрыта: +" + price + " наличных").withStyle(ChatFormatting.GREEN));
            if (current >= 70 && RANDOM.nextFloat() < .28f) {
                player.sendSystemMessage(Component.literal("Слишком шумно. Патруль вышел на твой след!").withStyle(ChatFormatting.RED));
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 100, 0));
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DARKNESS, 50, 0));
                player.getPersistentData().putInt("contr_heat", Math.max(25, current - 20));
            }
            player.level().playSound(null, pos, ModSounds.DEAL.get(), net.minecraft.sounds.SoundSource.PLAYERS, .8f, 1f);
            event.setCanceled(true);
        }
    }

    private static ItemStack brew(Player p, ItemStack held) {
        if (held.is(ModItems.CHERRY.get()) && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.EMPTY_BOTTLE.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.SUGAR.get(), 1); take(p, ModItems.EMPTY_BOTTLE.get(), 1); return new ItemStack(ModItems.JUICE.get(), 1);
        }
        if (held.is(ModItems.ORANGE.get()) && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.EMPTY_BOTTLE.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.SUGAR.get(), 1); take(p, ModItems.EMPTY_BOTTLE.get(), 1); return new ItemStack(ModItems.FRESH_JUICE.get(), 1);
        }
        if (held.is(ModItems.COFFEE_BEANS.get()) && count(p, ModItems.MILK_BOTTLE.get()) >= 1 && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.MILK_BOTTLE.get(), 1); take(p, ModItems.SUGAR.get(), 1); return new ItemStack(ModItems.COFFEE.get(), 1);
        }
        if (held.is(ModItems.FLOUR.get()) && count(p, ModItems.SAUSAGE.get()) >= 1 && count(p, ModItems.MILK_BOTTLE.get()) >= 1 && count(p, ModItems.COOKING_POT.get()) >= 1) {
            take(p, ModItems.SAUSAGE.get(), 1); take(p, ModItems.MILK_BOTTLE.get(), 1); return new ItemStack(ModItems.BURGER.get(), 1);
        }
        if (held.is(ModItems.JUICE.get()) && count(p, ModItems.COFFEE.get()) >= 1 && count(p, ModItems.SUGAR.get()) >= 1 && count(p, ModItems.KETTLE.get()) >= 1) {
            take(p, ModItems.COFFEE.get(), 1); take(p, ModItems.SUGAR.get(), 1); return new ItemStack(ModItems.ENERGY_DRINK.get(), 1);
        }
        if (held.is(ModItems.MARSHMALLOW.get()) && count(p, ModItems.CHOCOLATE.get()) >= 1 && count(p, ModItems.COOKING_POT.get()) >= 1) {
            take(p, ModItems.CHOCOLATE.get(), 1); return new ItemStack(ModItems.COCKTAIL.get(), 1);
        }
        return null;
    }
    private static void progressContract(Player p, net.minecraft.world.item.Item sold, int amount) {
        int id=p.getPersistentData().getInt("contr_contract");
        if(id==0) return;
        net.minecraft.world.item.Item target=switch(id) {
            case 1 -> ModItems.BURGER.get(); case 2 -> ModItems.JUICE.get();
            case 3 -> ModItems.ENERGY_DRINK.get(); case 4 -> ModItems.CHIPS.get();
            default -> ModItems.COCKTAIL.get();
        };
        if(sold!=target) return;
        int need=p.getPersistentData().getInt("contr_contract_need");
        int left=Math.max(0,need-amount);
        p.getPersistentData().putInt("contr_contract_need",left);
        if(left==0) {
            int rep=p.getPersistentData().getInt("contr_rep")+10;
            p.getPersistentData().putInt("contr_rep",rep);
            int reward=180+id*55+rep*3;
            p.getInventory().placeItemBackInInventory(new ItemStack(ModItems.CASH.get(),reward));
            p.getPersistentData().putInt("contr_contract",0);
            p.sendSystemMessage(net.minecraft.network.chat.Component.literal("Заказ выполнен. Бонус: "+reward+" наличных | Репутация: "+rep).withStyle(net.minecraft.ChatFormatting.GOLD));
        } else p.sendSystemMessage(net.minecraft.network.chat.Component.literal("Заказ: осталось сдать "+left).withStyle(net.minecraft.ChatFormatting.YELLOW));
    }
    private static int count(Player p, net.minecraft.world.item.Item item) { return p.getInventory().countItem(item); }
    private static void take(Player p, net.minecraft.world.item.Item item, int n) {
        for (int i=0;i<p.getInventory().items.size() && n>0;i++) {
            ItemStack s=p.getInventory().items.get(i);
            if (s.is(item)) { int d=Math.min(n,s.getCount()); s.shrink(d); n-=d; }
        }
    }
}
