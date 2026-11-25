package singletonDesignPattern;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Single {
    private static volatile Single instance;

    private Single(){

    }

    private static Single getInstance(){

            if(instance == null) {
                synchronized(Single.class){
                    if(instance == null) 
                        instance = new Single();
                }
            }
            return instance;
    }

    public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, FileNotFoundException, IOException, ClassNotFoundException {
        
        //using reflection api we can break this pattern but we can also save it

        Constructor<Single> con = Single.class.getDeclaredConstructor();

        con.setAccessible(true);
        Single d = con.newInstance();
        d.hashCode();

        //to prevent throws runtimeexception at constructor

        Single p = Single.getInstance();

        //Serialization
        try(FileOutputStream of = new FileOutputStream("sib.txt");
        ObjectOutput os = new ObjectOutputStream(of)){
            os.writeObject(p);
        }

        Single p1 =null ;
        try(FileInputStream fi = new FileInputStream("singlefi");
        ObjectInputStream oi = new ObjectInputStream(fi)){
            p1=(Single)oi.readObject();
        }
        


    }
}
