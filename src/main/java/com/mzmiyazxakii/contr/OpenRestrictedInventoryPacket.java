package com.mzmiyazxakii.contr;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class OpenRestrictedInventoryPacket {
    public OpenRestrictedInventoryPacket() {
    }

    public static void encode(OpenRestrictedInventoryPacket packet, FriendlyByteBuf buffer) {
    }

    public static OpenRestrictedInventoryPacket decode(FriendlyByteBuf buffer) {
        return new OpenRestrictedInventoryPacket();
    }

    public static void handle(OpenRestrictedInventoryPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null) {
                player.openMenu(new SimpleMenuProvider(
                        (containerId, inventory, opener) -> new RestrictedInventoryMenu(containerId, inventory),
                        Component.literal("Inventory")));
            }
        });
        context.setPacketHandled(true);
    }
}
