package factoryDesignPattern;

public class EmployeeFactory {
   
    public static Employee getEmployee(String employeeType){
        if(employeeType.trim().equalsIgnoreCase("Android")){
            return new AndroidDeveloper();
        }else if(employeeType.trim().equalsIgnoreCase("WebDeveloper")){
            return new WebDeveloper();
        }else return null;
    }
}
