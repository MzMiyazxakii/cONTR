package com.mzmiyazxakii.contr;

import com.mojang.brigadier.arguments.LongArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ContrMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ContrServerEvents {
    private ContrServerEvents() {}

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ContrNetwork.sendMoney(player, SharedMoneyData.get(player.serverLevel().getServer()).getBalance());
        }
    }

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("contr").then(Commands.literal("money")
            .then(Commands.literal("get").executes(c -> {
                long value = SharedMoneyData.get(c.getSource().getServer()).getBalance();
                c.getSource().sendSuccess(() -> Component.literal("Общий счёт: " + value + " $"), false);
                return 1;
            }))
            .then(Commands.literal("add").requires(s -> s.hasPermission(2))
                .then(Commands.argument("amount", LongArgumentType.longArg(1)).executes(c -> {
                    long amount = LongArgumentType.getLong(c, "amount");
                    SharedMoneyData data = SharedMoneyData.get(c.getSource().getServer());
                    data.add(amount);
                    ContrNetwork.broadcastMoney(c.getSource().getServer(), data.getBalance());
                    c.getSource().sendSuccess(() -> Component.literal("На общий счёт добавлено: " + amount + " $"), true);
                    return 1;
                })))
            .then(Commands.literal("set").requires(s -> s.hasPermission(2))
                .then(Commands.argument("amount", LongArgumentType.longArg(0)).executes(c -> {
                    long amount = LongArgumentType.getLong(c, "amount");
                    SharedMoneyData data = SharedMoneyData.get(c.getSource().getServer());
                    data.setBalance(amount);
                    ContrNetwork.broadcastMoney(c.getSource().getServer(), data.getBalance());
                    c.getSource().sendSuccess(() -> Component.literal("Общий счёт установлен: " + amount + " $"), true);
                    return 1;
                })))));
    }
}
