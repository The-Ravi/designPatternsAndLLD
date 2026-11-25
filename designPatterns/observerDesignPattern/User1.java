package observerDesignPattern;

public class User1 implements Observer{

    @Override
    public void update(String msg) {
       System.out.println("user1 updated");
    }
    
}
