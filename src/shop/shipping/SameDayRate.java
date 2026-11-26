package shop.shipping;

public class SameDayRate implements ShippingRate {
    private static final long BASE = 25_000;
    private static final int BASE_KG = 3;
    private static final long EXTRA_PER_KG = 10_000;

    @Override
    public long costFor(int grams) {
        if (grams == 0) {
            return 0;
        }
        int kg = (grams + 999) / 1000;
        return BASE + Math.max(0, kg - BASE_KG) * EXTRA_PER_KG;
    }
}
