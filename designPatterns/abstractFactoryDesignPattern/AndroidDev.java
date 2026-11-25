package abstractFactoryDesignPattern;

public class AndroidDev implements Employee {

    @Override
    public int salary() {
        return 40000;
    }

    @Override
    public String name() {
        return "I am android dev";
    }
    
}
