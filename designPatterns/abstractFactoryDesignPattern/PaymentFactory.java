package abstractFactoryDesignPattern;

//abstract factory
public interface PaymentFactory {
    Payment createPayment();
    Refund createRefund();
}
