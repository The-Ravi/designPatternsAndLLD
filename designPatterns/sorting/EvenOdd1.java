package sorting;

public class EvenOdd1 {
    int count =1;
    static int n= 10;
    public static void main(String[] args) {
        EvenOdd1 obj = new EvenOdd1();
        Thread even = new Thread(new Runnable() {
            public void run(){
                obj.printEven();
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        },"even");
        

        Thread odd = new Thread(new Runnable() {
            public void run(){
                obj.printOdd();
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        },"odd");
    }

    public synchronized void printEven(){
        while(count < n){
            while(count %2 == 0){
                try {
                    wait();
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
            System.out.println(Thread.currentThread().getName()  + count++);
            notify();
        }
       
        
    }

    public synchronized void printOdd(){
        while(count <n){
            while(count %2 !=0){
                try {
                    wait();
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
            System.out.println("odd" + count++);
            notify();
        }
    }
}
