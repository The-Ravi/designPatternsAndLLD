package builderDesignPattern;

public class Student {
    private final int age;
    private final String name;
    private final String department;

    

    private Student(StudentBuilder s){
        this.age = s.age;
        this.name = s.name;
        this.department = s.department;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }





    static class StudentBuilder{
        private int age;
        private String name;
        private String department;
    
        public StudentBuilder(){
    
        }
    
        public StudentBuilder setAge(int age) {
            this.age = age;
            return this;
        }
    
    
        public StudentBuilder setName(String name) {
            this.name = name;
            return this;
        }
    
    
        public StudentBuilder setDepartment(String department) {
            this.department = department;
            return this;
        }

        public Student build(){
            Student s = new Student(this);
            return s;
        }
        
    
    }
    
}


