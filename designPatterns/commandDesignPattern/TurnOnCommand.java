package commandDesignPattern;

public class TurnOnCommand implements Command{
    private Lights lights;

    public  TurnOnCommand(Lights lights){
        this.lights = lights;
    }

    @Override
    public void execute() {
        lights.turnon();
    }
}
