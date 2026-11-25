package strategyDesingPattern;

public class UpiPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Paid using UPI: " + amount);
    }
    
}
