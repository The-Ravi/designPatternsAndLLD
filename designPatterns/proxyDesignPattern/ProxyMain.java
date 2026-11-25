package proxyDesignPattern;

public class ProxyMain {
    public static void main(String[] args) {
        ProxyAccount proxyAccount = new ProxyBankAccount();
        proxyAccount.withdrwal(1000);
        int accountNumber = proxyAccount.getAccountNumber("123456789");
        System.out.println("Account Number: " + accountNumber);
    }
}
