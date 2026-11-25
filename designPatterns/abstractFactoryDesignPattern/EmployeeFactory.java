package abstractFactoryDesignPattern;

public class EmployeeFactory {

   public static Employee getEmployee(EmployeeAbstractFactory e){
      return e.createEmployee();
   }
} 