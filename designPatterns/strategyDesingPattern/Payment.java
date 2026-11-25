package strategyDesingPattern;

public class Payment {
    PaymentStrategy strategy;

    public Payment(PaymentStrategy strategy){
        this.strategy = strategy;
    }

    public void pay(int amount){
        strategy.pay(amount);
    }

    public void setStrategy(PaymentStrategy strategy){
        this.strategy = strategy;
    }
}
