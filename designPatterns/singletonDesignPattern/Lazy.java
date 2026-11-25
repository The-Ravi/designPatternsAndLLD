package singletonDesignPattern;

public class Lazy {
    private static Lazy obj;

    private Lazy(){
        //making it break free
        if(obj != null) throw new RuntimeException("you are trying to break singleton");
    }

    //make it thread safe

    public static Lazy getInstance(){

        //lazy initailization
        if(obj == null) {
            synchronized(Lazy.class){
                if(obj == null) return new Lazy();
            }
        }
        return obj;
    }
 // how can we break singleTon ?

 //using reflection api


}
