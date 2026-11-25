package decoratorDesignPattern;

public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    public double cost(){
        return coffee.cost();
    }

    public void description(){
        coffee.description();
    }
}
