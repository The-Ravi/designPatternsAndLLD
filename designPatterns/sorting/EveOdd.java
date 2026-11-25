package sorting;

public class EveOdd {
    static int count = 1;
    static int n = 20;
    public static void main(String[] args) {
        EveOdd obj = new EveOdd();
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                obj.printEven();
            }
        }, "even");

        Thread od = new Thread(new Runnable() {
            @Override
            public void run() {
                obj.printOdd();
            }
        }, "odd");

        t.start();
        od.start();
        
        
    }

    public synchronized void printEven(){

        while(count < n){
            while(count %2 != 0){
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(Thread.currentThread().getName() + " " + count++);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            notify();
        }
        
    }

    public synchronized void printOdd(){

        while(count < n){
            while(count %2 == 0){
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(Thread.currentThread().getName() + " " + count++);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            notify();
        }
        
    }
}
