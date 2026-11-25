package adapterDesignPattern;

public class AdapterCharger implements IphoneCharger{
   
    private AndroidCharger androidCharger;

    public AdapterCharger(AndroidCharger charger){
        this.androidCharger = charger;
    }

    @Override
    public void chargerIphone() {
       androidCharger.chargeAndroid();
    }
}