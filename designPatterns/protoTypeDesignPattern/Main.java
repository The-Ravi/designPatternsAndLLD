package protoTypeDesignPattern;

public class Main {

    public static void main(String[] args) throws InterruptedException, CloneNotSupportedException {
        System.out.println("Creating network object");
        NetworkConnection n1 = new NetworkConnection();
        n1.setIp("171.2.222.33");
        n1.loadImportantData();
        System.out.println(n1);

        NetworkConnection n2 = (NetworkConnection) n1.clone();
        n2.setIp("123.12.111.22");
        n2.loadImportantData();

        System.out.println(n2);

        // prototype pattern is used to clone the existing object which is handling important data and taking too much to load it
    }
}
