package templateDesignPattern;

public class StoreOrder extends OrderProcessTemplate {

    @Override
    protected void deleiverProduct() {
       System.out.println("deleivered store order");
    }

    @Override
    protected void makePayment() {
    
       System.out.println("make payment store cash/online");
    }

    @Override
    protected void packProduct() {
      System.out.println("packed stored order");
    }

    @Override
    protected void selectProduct() {
       System.out.println("selected store order");
    }
    
}
