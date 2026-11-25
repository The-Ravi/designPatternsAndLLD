package proxyDesignPattern;

public class ProxyAtm  implements ProxyAccount {

    private ProxyBankAccount proxyBankAccount;
    @Override
    public void withdrwal(int amount) {
       if(proxyBankAccount == null){
            proxyBankAccount = new ProxyBankAccount();
       }
         proxyBankAccount.withdrwal(amount);
    }

    @Override
    public int getAccountNumber(String number) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAccountNumber'");
    }
    
}
