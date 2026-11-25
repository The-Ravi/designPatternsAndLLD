package templateDesignPattern;

public abstract class OrderProcessTemplate {
    
    boolean isGiftWrap;

    protected void selectProduct(){}
    protected void makePayment(){}
    protected void packProduct(){
        if(isGiftWrap){
            System.out.println("delevering gifted producted");
        }else{
            System.out.println("packing simply");
        }
    }

    protected void deleiverProduct(){}

    protected void processOrder(){
        selectProduct();
        makePayment();
        packProduct();
        deleiverProduct();
    }
}
