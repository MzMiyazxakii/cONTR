package com.mzmiyazxakii.contr;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ContrNetwork {
    private static final String VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder
            .named(new ResourceLocation(ContrMod.MOD_ID, "network"))
            .networkProtocolVersion(() -> VERSION)
            .clientAcceptedVersions(VERSION::equals)
            .serverAcceptedVersions(VERSION::equals)
            .simpleChannel();

    private ContrNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(MoneySyncPacket.class, 0)
                .encoder(MoneySyncPacket::encode)
                .decoder(MoneySyncPacket::decode)
                .consumerMainThread(MoneySyncPacket::handle)
                .add();
    }

    public static void sendMoney(ServerPlayer player, long balance) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new MoneySyncPacket(balance));
    }

    public static void broadcastMoney(net.minecraft.server.MinecraftServer server, long balance) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            sendMoney(player, balance);
        }
    }
}
