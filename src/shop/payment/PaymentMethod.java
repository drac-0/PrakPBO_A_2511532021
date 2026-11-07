package shop.payment;

/** Contract for every payment method. */
public interface PaymentMethod {
    String getName();
    
    boolean pay(long amount);
    
    default long adminFee(long amount) { 
        return 0; 
    }
}
