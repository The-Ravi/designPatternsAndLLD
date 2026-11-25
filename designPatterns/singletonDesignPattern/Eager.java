package singletonDesignPattern;

public class Eager {
    
    private static Eager obj = new Eager();

    // private Eager(){}
    
    //Eager initialization

    public static Eager getInstance(){
        return obj;
    }
}
