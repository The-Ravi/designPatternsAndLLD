package decoratorDesignPattern;

public class MilkDecorator extends CoffeeDecorator{
    
    public MilkDecorator(Coffee coffee){
        super(coffee);
    }

    @Override
    public double cost() {
        return super.cost() + 20.0;
    }

    @Override
    public void description() {
        super.description();
        System.out.println("Adding Milk");
    }
    
}
