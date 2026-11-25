package proxyDesignPattern;

public class Am implements Ac{
    @Override
    public void withdrawl(int amount) {
        Ba bankAccount = new Ba();
        bankAccount.withdrawl(amount);
    }

    @Override
    public void getAccountNumber(String name) {
        Ba bankAccount = new Ba();
        bankAccount.getAccountNumber(name);
    }
    
}
