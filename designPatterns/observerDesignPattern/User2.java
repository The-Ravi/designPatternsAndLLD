package observerDesignPattern;

public class User2 implements Observer{

    @Override
    public void update(String msg) {
        System.out.println("user2 updated");
    }
    
}
