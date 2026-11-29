package com.mzmiyazxakii.contr;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public class SharedMoneyData extends SavedData {
    private static final String DATA_NAME = "contr_shared_money";
    private long balance;

    private static final SavedData.Factory<SharedMoneyData> FACTORY =
            new SavedData.Factory<>(SharedMoneyData::new, SharedMoneyData::load);

    public SharedMoneyData() {}

    public static SharedMoneyData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);
    }

    public long getBalance() {
        return balance;
    }

    public void add(long amount) {
        if (amount <= 0) return;
        balance = balance > Long.MAX_VALUE - amount ? Long.MAX_VALUE : balance + amount;
        setDirty();
    }

    public boolean trySpend(long amount) {
        if (amount < 0 || balance < amount) return false;
        balance -= amount;
        setDirty();
        return true;
    }

    public void setBalance(long amount) {
        balance = Math.max(0L, amount);
        setDirty();
    }

    public static SharedMoneyData load(CompoundTag tag) {
        SharedMoneyData data = new SharedMoneyData();
        data.balance = Math.max(0L, tag.getLong("Balance"));
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putLong("Balance", balance);
        return tag;
    }
}
