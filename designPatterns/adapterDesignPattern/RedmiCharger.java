package adapterDesignPattern;

public class RedmiCharger implements AndroidCharger{

    @Override
    public void chargeAndroid() {
        System.out.println("Android is charging");
    }
    
}
