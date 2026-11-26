package shop.testdouble;

import shop.discount.NoDiscount;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.service.CheckoutService;
import shop.service.InvoicePrinter;
import shop.service.Notifier;
import shop.service.OrderCalculator;

public class FakeCheckoutDemo {
    public static void main(String[] args) throws Exception {
        FakePaymentMethod fake = new FakePaymentMethod();
        CheckoutService checkout = new CheckoutService(
                new OrderCalculator(10_000), new InvoicePrinter(), new Notifier());
        Order order = new Order("ORD-T1", new Address("Tester", "Padang"))
                .add(new PhysicalProduct("KOPI", "Kopi Gayo 250g", 85_000, 300), 1);

        long total = checkout.checkout(order, new NoDiscount(), fake);

        System.out.println("Total dibayar : " + total);
        System.out.println("Jumlah tercatat: " + fake.getLastAmount());
        System.out.println("Dipanggil      : " + fake.getCallCount() + " kali");
        System.out.println("Sesuai harapan (95000, 1 kali)? "
                + (fake.getLastAmount() == 95_000 && fake.getCallCount() == 1));
    }
}
