package com.mzmiyazxakii.contr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MerchantTradeRegistry {
    private static final List<MerchantTrade> TRADES = new ArrayList<>();
    private MerchantTradeRegistry() {}

    // Добавление набора: register(new MerchantTrade(new ItemStack(Items.BREAD, 4), 125));
    public static void register(MerchantTrade trade) { TRADES.add(trade); }
    public static List<MerchantTrade> getTrades() { return Collections.unmodifiableList(TRADES); }
    public static MerchantTrade get(int index) {
        return index >= 0 && index < TRADES.size() ? TRADES.get(index) : null;
    }
}
