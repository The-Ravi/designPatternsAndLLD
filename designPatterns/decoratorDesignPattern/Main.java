package decoratorDesignPattern;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();


        coffee = new SugarDecorator(coffee);
        coffee = new MilkDecorator(coffee);
    }

    // decorator pattern is used to add new functionality to an existing object without altering its structure. 
    // It is a structural design pattern that allows behavior to be added to an individual object, either statically or dynamically,
    //  without affecting the behavior of other objects from the same class.
}
