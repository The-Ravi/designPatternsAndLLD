package proxyDesignPattern;

public class ATM implements Account{
 //proxy of bank account
    private BankAccount account;
    @Override
    public void withdrawl(int amount) {
       if(account == null){
            account = new BankAccount();
       }
       account.withdrawl(amount);
    }

    @Override
    public void getAccountNumber(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAccountNumber'");
    }
    
}
