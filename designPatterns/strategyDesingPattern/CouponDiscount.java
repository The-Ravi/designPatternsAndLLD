package strategyDesingPattern;

public class CouponDiscount implements DiscountStrategy {

    @Override
    public void giveDiscount() {
       System.out.println("coupon discount applied");
    }
   
} 