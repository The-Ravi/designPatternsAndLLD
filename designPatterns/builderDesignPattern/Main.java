package builderDesignPattern;

import builderDesignPattern.User.UserBuilder;

public class Main {
    public static void main(String[] args) {
       User user = new User.UserBuilder()
            .setEmailId("ravi@gmail.com")
            .setName("Ravi")
            .setUserId(999)
            .build();

            System.out.println(user.toString());

        
        Student st = new Student.StudentBuilder().setAge(12).setDepartment("Stu").setName("Ab").build();

            // to maintain the immutablity , and where
    }


}
/*The Builder Pattern is a creational design pattern used to construct complex objects 
step-by-step while keeping the creation process separate from the actual representation.

 */
//Builder pattern solves the issue with large number of optional parameters 
//and inconsistent state by providing a way to build the object step-by-step.
