package abstractFactoryDesignPattern;

public class WebDev implements Employee {

    @Override
    public int salary() {
       return 50000;
    }

    @Override
    public String name() {
       return "I am web dev";
    }
    
}
