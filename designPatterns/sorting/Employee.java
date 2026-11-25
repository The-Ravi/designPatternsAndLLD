package sorting;

public class Employee implements Comparable<Employee>{
    
    private int age;
    private String name;

    Employee(int age, String name){
        this.age = age;
        this.name = name;
    }

    public int getAge(){
        return this.age;
    }

    public String getName(){
        return this.name;
    }

    public int compareTo(Employee e){
        return Integer.compare(this.age, e.age);
    }
}
