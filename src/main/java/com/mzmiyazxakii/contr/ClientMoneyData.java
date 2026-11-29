package com.mzmiyazxakii.contr;

public final class ClientMoneyData {
    private static long balance;

    private ClientMoneyData() {}

    public static long get() {
        return balance;
    }

    public static void set(long value) {
        balance = Math.max(0L, value);
    }
}
