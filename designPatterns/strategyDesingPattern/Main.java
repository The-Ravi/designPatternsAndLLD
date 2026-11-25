package strategyDesingPattern;

public class Main {
    
    public static void main(String [] args){
        ApplyDiscount discount = new ApplyDiscount(new CouponDiscount());
        discount.getDiscount();

        discount.setStrategy(new CashBackDiscount());
        discount.getDiscount();
    }

    // strategy discount is used when every class have different algorithm implemented
}
