package shop.tantangan;

import java.util.List;
import shop.model.Address;
import shop.model.Order;
import shop.notify.SmsChannel;
import shop.notify.WhatsAppChannel;
import shop.service.Notifier;

public class TantanganB {
    public static void main(String[] args) {
        Notifier notifier = new Notifier(List.of(new SmsChannel(), new WhatsAppChannel()));
        notifier.notifyPaid(new Order("ORD-B1", new Address("Wati", "Bandung")), 93_000);
    }
}
