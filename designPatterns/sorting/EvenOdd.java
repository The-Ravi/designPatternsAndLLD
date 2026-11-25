package sorting;

public class EvenOdd {

    int count = 1;
    static int n;
    public static void main(String[] args) {
        n = 10;
        EvenOdd obj = new EvenOdd();
        Thread even = new Thread(new Runnable() {
            public void run(){
                obj.printeven();
            } 
        },"even thread");
       

        Thread odd = new Thread(new Runnable() {
           public void run(){
              obj.printOdd();
           } 
        },"odd thread");

        odd.start();
        even.start();
    }

    public void printeven(){
        synchronized(this){
            while(count < n){
                while(count %2 == 0){
                   try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                }
                System.out.println(Thread.currentThread().getName() + " " + count ++);
                notify();
            }
            
        }
       
    }

    public void printOdd(){
        synchronized(this){
            while(count < n){
                while(count %2 != 0){
                   try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                }
                System.out.println(Thread.currentThread().getName() + " " + count ++);
                notify();
            }
            
        }
        
    }
}



