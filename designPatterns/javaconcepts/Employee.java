package javaconcepts;

public class Employee implements Cloneable {
    private Employee employee;
    private Address address;

    Employee(Employee employee, Address address){
        this.employee = employee;
        this.address = address;
    }
    //shallow copy
//    @Override
//     protected  Object clone() throws CloneNotSupportedException{
//         return super.clone();
//     }

    //deep copy
    @Override
    protected Object clone() throws CloneNotSupportedException{
        Employee clonedEmployee = (Employee) super.clone();
        clonedEmployee.address = new Address(this.address.city);
        return clonedEmployee;
    }


    public static void main(String[] args) {
        Employee employee = new Employee("Nitin", new Address("123 Main St", "Cityville"));

        Employee shallowCopy = (Employee) employee.clone();

        shallowCopy.address.setStreet("456 Elm St");

        System.out.println("Original Employee Address: " + employee.getAddress().getStreet());
        System.out.println("Shallow Copy Employee Address: " + shallowCopy.getAddress().getStreet());



        //deep copy
        Employee deepCopy = (Employee) employee.clone();
        deepCopy.address.setCity("New City");

        System.out.println("Original Employee City: " + employee.getAddress().getCity() );
        System.out.println("Deep Copy Employee City: " + deepCopy.getAddress().getCity());

    }

}
