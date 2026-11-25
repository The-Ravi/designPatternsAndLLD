package adapterDesignPattern;

public class Main {


    AdapterCharger adapterCharger = new AdapterCharger(new RedmiCharger());
    Iphone iphone = new Iphone(adapterCharger);
    
    // make the incomatible interfaces compatible with each other. It allows classes to work together that couldn't otherwise because of incompatible interfaces.
}
