package factoryDesignPattern;

public class DeveloperClient {
    public static void main(String[] args) {
        EmployeeFactory employeeFactory = new EmployeeFactory();
        Employee e = employeeFactory.getEmployee("Android");
        System.out.println("salary :{} " + e.salary());
    }
}
// The Factory design pattern is used in Java to create objects in a flexible, extensible, and decoupled manner