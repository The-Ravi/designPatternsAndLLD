package commandDesignPattern;



public class Main {
    public static void main(String[] args) {
        RemoteControl remoteControl = new RemoteControl();

        Lights lights = new Lights();

        Command turnOnCommand = new TurnOnCommand(lights);
        Command turnOffCommand = new TurnOffCommand(lights);

        remoteControl.setCommand(turnOnCommand);

        remoteControl.pressButton();


        remoteControl.setCommand(turnOffCommand);   
        remoteControl.pressButton();

    }

   //Command is a behavioral design pattern that wraps/encapsulates a request as an object. 
   // It decouples the object that invokes an operation from the object that performs it. 
   // Because commands are objects, they can be queued, logged, stored, and support undo/redo.
}
