package factoryDesignPattern;

public class AndroidDeveloper implements Employee{

    @Override
    public int salary() {
        System.out.println("Android dev");
        return 40000;
    }
    
}
