package singletonDesignPattern;

public class Jalebi {
    private static Jalebi j = new Jalebi();

    //eager way of singleton
    public static Jalebi getInstance(){
        return j;
    }

}
