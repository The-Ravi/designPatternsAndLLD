package facadeDesignPattern;

public class HomeAutomate {
    private Light light;
    private Ac ac;

    public HomeAutomate(){
        this.light = new Light();
        this.ac = new Ac();
    }

    public void activateHomeAutomate(){
        light.lightTurnOn();
        ac.turnOn();
    }

    public void deActivateHomeAutomate(){
        light.lightTurnOff();
        ac.turnOff();
    }
}
