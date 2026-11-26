package shop.util;

import java.util.Locale;

public final class Rupiah {
    private Rupiah() {
    }

    public static String format(long amount) {
        return "Rp" + String.format(Locale.ROOT, "%,d", amount).replace(',', '.');
    }
}
