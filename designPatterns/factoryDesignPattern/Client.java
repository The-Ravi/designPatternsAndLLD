package factoryDesignPattern;

public class Client {
    public static void main(String[] args) {
        EFactory ef = new EFactory();
        Emp e = ef.getDeveloper("Android");
    }
}
