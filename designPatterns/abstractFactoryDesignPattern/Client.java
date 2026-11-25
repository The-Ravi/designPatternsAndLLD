package abstractFactoryDesignPattern;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Client {
   public static void main(String[] args) {

     // for android dev
      Employee e1 = EmployeeFactory.getEmployee(new AndroidDevFactory());
      System.out.println(e1.salary());
      System.out.println(e1.name());

      Comparator<String> comparator = (a,b) -> (a +b).compareTo(b +a);

      

   } 
   //The Abstract Factory pattern provides an interface for creating families of related or dependent objects
   // without specifying their concrete classes. This promotes loose coupling and enhances scalability and maintainability in software design.
}
