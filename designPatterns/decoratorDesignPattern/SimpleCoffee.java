package decoratorDesignPattern;

public class SimpleCoffee implements Coffee {
    @Override
    public double cost() {
        return 5.0;
    }

    @Override
    public void description() {
        System.out.println("Simple Coffee");
    }
    
}
