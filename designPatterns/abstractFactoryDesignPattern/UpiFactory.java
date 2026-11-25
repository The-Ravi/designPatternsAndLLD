package abstractFactoryDesignPattern;

public class UpiFactory implements PaymentFactory {

    @Override
    public Payment createPayment() {
      return new UpiPayment();
    }

    @Override
    public Refund createRefund() {
       return new UpiRefund();
    }
    
}
