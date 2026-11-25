package decoratorDesignPattern;

public class SugarDecorator extends CoffeeDecorator {
    
    public SugarDecorator(Coffee coffee){
        super(coffee);  
    }

    @Override
    public double cost() {
        return super.cost() + 10.0; 
    }

    @Override
    public void description() {

        super.description();
        System.out.println("Adding Sugar");
    }
}
