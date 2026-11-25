package templateDesignPattern;

public class OnOrder extends Ot{

    @Override
    public void acceptOrder() {
       System.out.println("accepting online order");
    }

    @Override
    public void delieverOrder() {
       System.out.println("deleviering online order");
    }

    @Override
    public void packOrder() {
       System.out.println("packing online order");
    }

    @Override
    public void payOrder() {
        System.out.println("paying online order");
    }
    
}
