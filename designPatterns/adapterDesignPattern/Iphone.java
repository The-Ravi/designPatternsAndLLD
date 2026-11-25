package adapterDesignPattern;

public class Iphone  {
    
    private IphoneCharger charger;

    public Iphone(IphoneCharger charger){
        this.charger = charger;
    }
    
    public void chargeIphone(){
        System.out.println("changing iphone with iphone charger");
        charger.chargerIphone();
    }

}
