package abstractFactoryDesignPattern;

public class CardFactory implements PaymentFactory{

    @Override
    public Payment createPayment() {
        return new CardPayment();
    }

    @Override
    public Refund createRefund() {
       return new CardRefund();
    }
    
}
