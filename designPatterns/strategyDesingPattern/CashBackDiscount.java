package strategyDesingPattern;

public class CashBackDiscount implements DiscountStrategy{

    @Override
    public void giveDiscount() {
       System.out.println("cashback discount applied");
    }
    
}
