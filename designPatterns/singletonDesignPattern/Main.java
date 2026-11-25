package singletonDesignPattern;

import java.lang.reflect.Constructor;

public class Main {
    public static void main(String [] args) throws Exception{
      Samosa s = Samosa.getInstance();
      s.hashCode();
        // to break singleton pattern

        // using reflection api

        Constructor <Samosa> constructor = Samosa.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        Samosa s1 = constructor.newInstance();
        s1.hashCode();

        //to prevent 
        // if object is there throw exception in constructor
        // make samosa enum
        
        // public enum samosa{
        //INSTANCE
        //}

        //to break singlteon pattern
        Constructor<Samosa> constructor2 = Samosa.class.getDeclaredConstructor();
        constructor2.setAccessible(true);
        Samosa s2 = constructor2.newInstance();
        s2.hashCode();

        Lazy obj = Lazy.getInstance();
      
        Constructor<Lazy> constructor3 = Lazy.class.getDeclaredConstructor();
        constructor3.setAccessible(true);
        Lazy obj1 = constructor3.newInstance();
        obj1.hashCode();
    }
}
