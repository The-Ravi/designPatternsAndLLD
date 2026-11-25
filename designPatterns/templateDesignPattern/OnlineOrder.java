package templateDesignPattern;

public class OnlineOrder extends OrderProcessTemplate{

    @Override
    protected void deleiverProduct() {
      System.out.println("deleviring online product");
    }

    @Override
    protected void makePayment() {
     System.out.println("making payment cod / paytm");
    }

    @Override
    protected void packProduct() {
       System.out.println("packing online product");
    }

    @Override
    protected void selectProduct() {
       System.out.println("selecting online product");
    }



}
