package strategyDesingPattern;

public class ApplyDiscount {
    DiscountStrategy strategy;
    public ApplyDiscount(DiscountStrategy discount){
        this.strategy = discount;
    }

    public void getDiscount(){
        strategy.giveDiscount();
    }

    public void setStrategy(DiscountStrategy strategy){
        this.strategy = strategy;
    }
}
