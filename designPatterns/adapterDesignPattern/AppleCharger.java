package adapterDesignPattern;

public class AppleCharger implements IphoneCharger{

    @Override
    public void chargerIphone() {
       System.out.println("Iphone is charging");
    }
    
}
