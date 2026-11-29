package com.mzmiyazxakii.contr;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MoneySyncPacket {
    private final long balance;

    public MoneySyncPacket(long balance) {
        this.balance = balance;
    }

    public static void encode(MoneySyncPacket packet, FriendlyByteBuf buffer) {
        buffer.writeLong(packet.balance);
    }

    public static MoneySyncPacket decode(FriendlyByteBuf buffer) {
        return new MoneySyncPacket(buffer.readLong());
    }

    public static void handle(MoneySyncPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientMoneyData.set(packet.balance)));
        context.setPacketHandled(true);
    }
}
