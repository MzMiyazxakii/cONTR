package ru.mzmiyazaki.contr;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.SharedSuggestionProvider;
import java.util.List;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.common.MinecraftForge;

public class ModCommands {
    public static void register() { MinecraftForge.EVENT_BUS.addListener(ModCommands::onCommands); }
    private static void onCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> d=event.getDispatcher();
        d.register(Commands.literal("contrab")
          .then(Commands.literal("shop").executes(c -> {
              c.getSource().sendSuccess(() -> Component.literal("Лавка снабжения: flour 8 | sugar 6 | milk 12 | cherry 10 | orange 12 | sausage 14 | bottle 4 | coffee_beans 18 | marshmallow 7 | beer 32 | cigarettes 44 | canned_goods 19 | doshirak 30 | additive 25 | kettle 180 | cooking_pot 280 | cutting_board 90 | rolling_pin 70 | lockpick 120. Покупка: /contrab buy <товар>").withStyle(ChatFormatting.GOLD), false);
              return 1;
          }))
          .then(Commands.literal("buy").then(Commands.argument("item", StringArgumentType.word())
              .suggests((ctx,builder) -> SharedSuggestionProvider.suggest(List.of("flour","sugar","milk","cherry","orange","sausage","bottle","coffee_beans","marshmallow","beer","marlboro","canned_goods","doshirak","additive","kettle","cooking_pot","cutting_board","rolling_pin","lockpick"),builder))
              .executes(c -> buy(c.getSource().getPlayerOrException(), StringArgumentType.getString(c,"item")))))
          .then(Commands.literal("status").executes(c -> {
              ServerPlayer p=c.getSource().getPlayerOrException();
              int heat=p.getPersistentData().getInt("contr_heat");
              int rep=p.getPersistentData().getInt("contr_rep");
              p.sendSystemMessage(Component.literal("Репутация: "+rep+" | Жара: "+heat+"/100").withStyle(heat>65?ChatFormatting.RED:ChatFormatting.YELLOW));
              p.sendSystemMessage(Component.literal("Сбросить жару можно, переждав без сделок.").withStyle(ChatFormatting.GRAY));
              return 1;
          }))
          .then(Commands.literal("cool").executes(c -> {
              ServerPlayer p=c.getSource().getPlayerOrException();
              if (p.getInventory().countItem(ModItems.CASH.get()) < 80) {
                  p.sendSystemMessage(Component.literal("Нужно 80 наличных.").withStyle(ChatFormatting.RED)); return 0;
              }
              remove(p,80); p.getPersistentData().putInt("contr_heat",Math.max(0,p.getPersistentData().getInt("contr_heat")-35));
              p.sendSystemMessage(Component.literal("Связи уладили вопрос. Жара снижена.").withStyle(ChatFormatting.GREEN)); return 1;
          }))
          .then(Commands.literal("contract").executes(c -> {
              ServerPlayer p=c.getSource().getPlayerOrException();
              int id=p.getPersistentData().getInt("contr_contract");
              if(id==0) {
                  int rep=p.getPersistentData().getInt("contr_rep");
                  int unlocked=rep<20?3:(rep<40?4:5);
                  id=1+p.getRandom().nextInt(unlocked); p.getPersistentData().putInt("contr_contract",id);
                  p.getPersistentData().putInt("contr_contract_done",0);
                  String[] names={"Бургеры","Сок","Энергетики","Чипсы","Коктейли"};
                  int[] amounts={8,12,6,16,5};
                  int need=amounts[id-1]*(1+rep/30);
                  p.getPersistentData().putInt("contr_contract_need",need);
                  p.sendSystemMessage(Component.literal("Заказ: "+names[id-1]+" × "+need+". Сдавай товар скупщику через бочку.").withStyle(ChatFormatting.GOLD));
              } else p.sendSystemMessage(Component.literal("Активный заказ: "+p.getPersistentData().getInt("contr_contract_need")+" шт. Не закрыт.").withStyle(ChatFormatting.YELLOW));
              return 1;
          })));
    }
    private static int buy(ServerPlayer p,String id) {
        net.minecraft.world.item.Item item;
        int price;
        switch(id) {
            case "flour" -> { item=ModItems.FLOUR.get(); price=8; }
            case "sugar" -> { item=ModItems.SUGAR.get(); price=6; }
            case "milk" -> { item=ModItems.MILK_BOTTLE.get(); price=12; }
            case "cherry" -> { item=ModItems.CHERRY.get(); price=10; }
            case "orange" -> { item=ModItems.ORANGE.get(); price=12; }
            case "sausage" -> { item=ModItems.SAUSAGE.get(); price=14; }
            case "bottle" -> { item=ModItems.EMPTY_BOTTLE.get(); price=4; }
            case "coffee_beans" -> { item=ModItems.COFFEE_BEANS.get(); price=18; }
            case "marshmallow" -> { item=ModItems.MARSHMALLOW.get(); price=7; }
            case "beer" -> { item=ModItems.BEER.get(); price=32; }
            case "marlboro" -> { item=ModItems.MARLBORO.get(); price=44; }
            case "canned_goods" -> { item=ModItems.CANNED_GOODS.get(); price=19; }
            case "doshirak" -> { item=ModItems.DOSHIRAK.get(); price=30; }
            case "additive" -> { item=ModItems.FLAVOR_ADDITIVE.get(); price=25; }
            case "kettle" -> { item=ModItems.KETTLE.get(); price=180; }
            case "cooking_pot" -> { item=ModItems.COOKING_POT.get(); price=280; }
            case "cutting_board" -> { item=ModItems.CUTTING_BOARD.get(); price=90; }
            case "rolling_pin" -> { item=ModItems.ROLLING_PIN.get(); price=70; }
            case "lockpick" -> { item=ModItems.LOCKPICK.get(); price=120; }
            default -> { p.sendSystemMessage(Component.literal("Такого товара нет. Используй /contrab shop").withStyle(ChatFormatting.RED)); return 0; }
        }
        int rep=p.getPersistentData().getInt("contr_rep");
        if(id.equals("cooking_pot") && rep<10 || id.equals("lockpick") && rep<25) { p.sendSystemMessage(Component.literal("Этот товар откроется с ростом репутации.").withStyle(ChatFormatting.RED)); return 0; }
        if(p.getInventory().countItem(ModItems.CASH.get())<price) {
            p.sendSystemMessage(Component.literal("Не хватает наличных: нужно "+price).withStyle(ChatFormatting.RED)); return 0;
        }
        remove(p,price); p.getInventory().placeItemBackInInventory(new net.minecraft.world.item.ItemStack(item));
        p.sendSystemMessage(Component.literal("Куплено: "+id+" (-"+price+")").withStyle(ChatFormatting.GREEN)); return 1;
    }
    private static void remove(ServerPlayer p,int n) {
        for(int i=0;i<p.getInventory().items.size()&&n>0;i++){var s=p.getInventory().items.get(i);if(s.is(ModItems.CASH.get())){int x=Math.min(n,s.getCount());s.shrink(x);n-=x;}}
    }
}
