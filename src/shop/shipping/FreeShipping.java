//Keperluan lapra saya

package shop.shipping;

public class FreeShipping extends ShippingService{
    @Override 
    public final long calculateCost(int weightGrams){
        return 0;
    }
    public static void main(String[] args) {
        System.out.println("hi");
    }
}
