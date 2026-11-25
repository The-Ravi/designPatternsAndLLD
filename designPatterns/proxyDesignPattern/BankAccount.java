package proxyDesignPattern;

public class BankAccount implements Account{

    @Override
    public void withdrawl(int amount) {
       System.out.println("withdrawl amount from bank Acoount : -> " + amount);
    }

    @Override
    public void getAccountNumber(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAccountNumber'");
    }
    
}
