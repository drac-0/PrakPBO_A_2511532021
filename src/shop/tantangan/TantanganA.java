package shop.tantangan;

import shop.discount.NoDiscount;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.service.Bill;
import shop.service.OrderCalculator;
import shop.shipping.RegularRate;
import shop.shipping.SameDayRate;

public class TantanganA {
    public static void main(String[] args) {
        Order small = new Order("ORD-A1", new Address("Sari", "Medan"))
                .add(new PhysicalProduct("TAS", "Tas Anyaman Pandan", 150_000, 800), 1);
        Order heavy = new Order("ORD-A2", new Address("Budi", "Padang"))
                .add(new PhysicalProduct("RDG", "Rendang Kemasan 500g", 120_000, 500), 9);

        OrderCalculator regular = new OrderCalculator(new RegularRate(8_000));
        OrderCalculator sameDay = new OrderCalculator(new SameDayRate());
        for (Order o : new Order[] { small, heavy }) {
            Bill r = regular.calculate(o, new NoDiscount());
            Bill s = sameDay.calculate(o, new NoDiscount());
            System.out.println(o.getOrderId() + " | Reguler: ongkir " + r.shipping()
                    + " | Same Day: ongkir " + s.shipping());
        }
    }
}
