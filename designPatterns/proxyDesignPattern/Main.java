package proxyDesignPattern;

public class Main {

    public static void main(String[] args) {
        Account atm = new ATM(); // Using proxy instead of direct BankAccount
        atm.withdrawl(5000);
    }
}
// it is used when we want to create a wrapper to cover the main object's complexity from the client.