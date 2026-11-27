package ru.mzmiyazaki.contr;

import com.mojang.brigadier.CommandDispatcher;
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
          .then(Commands.literal("status").executes(c -> {
              ServerPlayer p=c.getSource().getPlayerOrException();
              int heat=p.getPersistentData().getInt("contr_heat");
              p.sendSystemMessage(Component.literal("Жара: "+heat+"/100").withStyle(heat>65?ChatFormatting.RED:ChatFormatting.YELLOW));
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
                  id=1+p.getRandom().nextInt(5); p.getPersistentData().putInt("contr_contract",id);
                  p.getPersistentData().putInt("contr_contract_done",0);
                  String[] names={"Бургеры","Сок","Энергетики","Чипсы","Коктейли"};
                  int[] amounts={8,12,6,16,5};
                  p.getPersistentData().putInt("contr_contract_need",amounts[id-1]);
                  p.sendSystemMessage(Component.literal("Заказ: "+names[id-1]+" × "+amounts[id-1]+". Сдавай товар скупщику через бочку.").withStyle(ChatFormatting.GOLD));
              } else p.sendSystemMessage(Component.literal("Активный заказ: "+p.getPersistentData().getInt("contr_contract_need")+" шт. Не закрыт.").withStyle(ChatFormatting.YELLOW));
              return 1;
          })));
    }
    private static void remove(ServerPlayer p,int n) {
        for(int i=0;i<p.getInventory().items.size()&&n>0;i++){var s=p.getInventory().items.get(i);if(s.is(ModItems.CASH.get())){int x=Math.min(n,s.getCount());s.shrink(x);n-=x;}}
    }
}
