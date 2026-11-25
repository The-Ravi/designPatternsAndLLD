package sorting;

public class Custom <T>{
    
    public void accept(T t){
        System.out.println("value of t is : " + t);
    }

    public static void main(String[] args) {
        Custom c = new Custom<>();
        c.accept("ab");
    }
}
