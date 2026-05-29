package com.diellabs.cuanin.util;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyFormatter {
    private static final Locale ID = new Locale("in", "ID");

    public static String format(long amount) {
        NumberFormat nf = NumberFormat.getNumberInstance(ID);
        return "Rp " + nf.format(amount);
    }

    public static String formatShort(long amount) {
        if (amount >= 1_000_000_000L) {
            return String.format(ID, "Rp %.1fM", amount / 1_000_000_000.0);
        }
        if (amount >= 1_000_000L) {
            return String.format(ID, "Rp %.1fjt", amount / 1_000_000.0);
        }
        if (amount >= 1_000L) {
            return String.format(ID, "Rp %.0frb", amount / 1_000.0);
        }
        return format(amount);
    }

    public static String formatWithSign(long amount, boolean isIncome) {
        return (isIncome ? "+" : "-") + format(Math.abs(amount));
    }
}
