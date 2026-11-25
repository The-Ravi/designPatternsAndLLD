package proxyDesignPattern;

public class Ba implements Ac{

    @Override
    public void withdrawl(int amount) {
        System.out.println("withdrawal amount is : " + amount);
    }

    @Override
    public void getAccountNumber(String name) {
        System.out.println("Account number is : " + name);
    }
    
}
