package strategyDesingPattern;

public class CardPayment implements PaymentStrategy {
    
    @Override
    public void pay(int amount) {
        System.out.println("Paid using Card: " + amount);
    }
}
