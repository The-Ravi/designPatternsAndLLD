package strategyDesingPattern;

public class Main1 {
    public static void main(String[] args) {
        Payment payment = new Payment(new UpiPayment());
        payment.pay(1000);

        payment.setStrategy(new CardPayment());
        payment.pay(2000);
        

    }
}
