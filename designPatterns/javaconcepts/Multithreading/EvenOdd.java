package javaconcepts.Multithreading;

public class EvenOdd {
    static int count = 1;
    static int n = 20;

    public static void main(String[] args) {
        EvenOdd obj = new EvenOdd();
        Thread even = new Thread(new Runnable(){
            @Override
            public void run() {
                obj.printEven();
            }
        }, "even");


        Thread odd = new Thread(new Runnable(){
            @Override
            public void run() {
                obj.printOdd();
            }
        },"odd");


        even.start();
        odd.start();

    }


    public synchronized void printEven(){
        while(count < n){
            while(count % 2 != 0){
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println(Thread.currentThread().getName() +"  " + count ++);
            notify();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void printOdd(){
        while(count < n){
            while(count % 2 == 0){
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println(Thread.currentThread().getName() + "  "+ count ++);
            notify();

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
