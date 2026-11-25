package templateDesignPattern;

public class Customer {
    public static void main(String[] args) {
        StoreOrder order = new StoreOrder();
        // order.processOrder();

        OnlineOrder o = new OnlineOrder();
        // o.processOrder();

        OnOrder obj = new OnOrder();
        obj.processOrder();
    }

    


}
