package sorting;

import java.io.Serializable;

public class Person implements Serializable {
    private static final Long size = 1L;

    private String name ;
    private String age;

    Person(String name, String age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public String getAge(){
        return age;
    }
}
