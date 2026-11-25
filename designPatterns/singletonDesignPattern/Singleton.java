package singletonDesignPattern;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Singleton {
    private static volatile Singleton instance;

    private Singleton(){
        // throw new RuntimeException("Use getInstance() method to create");
    }

    public static Singleton getInstance(){
        if(instance == null){
            synchronized(Singleton.class){
                if(instance == null){
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
       Constructor<Singleton> s = Singleton.class.getDeclaredConstructor();
       s.setAccessible(true);
       Singleton s1 = s.newInstance();

       //using searlization and deserialization we can break this pattern but we can also save it
       //using enum we can also save this pattern
       
    }
}
