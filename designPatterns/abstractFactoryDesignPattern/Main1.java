package abstractFactoryDesignPattern;

public class Main1 {
    public static void main(String[] args) {
        PaymentFactory paymentFactory = new UpiFactory();
        Payment payment = paymentFactory.createPayment();
        Refund refund = paymentFactory.createRefund();

        payment.pay();
        refund.refund();


    }
}
