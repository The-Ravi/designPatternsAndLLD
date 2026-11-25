package commandDesignPattern;

public class TurnOffCommand  implements Command{
    private Lights lights;

    public TurnOffCommand(Lights lights){
        this.lights = lights;
    }

    public void execute() {
        lights.turnoff();
    }
}
