package templateDesignPattern;

public abstract class Ot {

    boolean isGiftWrap;

    public void acceptOrder(){
    }

    public void payOrder(){

    }

    public void packOrder(){
      if(isGiftWrap){
        System.out.println("gift wrapping the product");
      }else
        System.out.println("simple packed product");
    }

    public void delieverOrder(){

    }


    public void processOrder(){
        acceptOrder();
        payOrder();
        packOrder();
        delieverOrder();
    }
}
