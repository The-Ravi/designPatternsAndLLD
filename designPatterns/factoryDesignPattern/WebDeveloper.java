package factoryDesignPattern;

public class WebDeveloper implements Employee{

    @Override
    public int salary() {
        System.out.println("Web developer");
        return 50000;
    }

  
    
}
