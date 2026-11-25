package singletonDesignPattern;

public class Samosa {
    
    private static Samosa s;
    //constructor should be private
    private Samosa(){
        if(s != null){
            throw new RuntimeException("you are trying to break singleton");
        }
    }

    public static Samosa getInstance(){
        // create the object of this class;
         //lazy initailization
        if(s == null){
            synchronized(Samosa.class){
                if(s == null){
                    s =  new Samosa();
                }
            }
        }

        return s;
    }
}

class A{

    private static A obj;

    private A(){
        if(obj != null){
            throw new RuntimeException();
        }
    }

    public static A getInstance(){

        if(obj == null){
            synchronized(A.class){
                if(obj == null){
                    obj = new A();
                }
            }
        }
        // if(obj != null) return obj;

        // return obj;

        return obj;
    }
}