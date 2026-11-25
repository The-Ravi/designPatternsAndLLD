package sorting;

public class Prodcon {
    static int i ;
    static boolean flag;
    public static void main(String[] args) {
        Prodcon obj = new Prodcon();
        Thread prod = new Thread(new Runnable() {
            @Override
            public void run() {
                int i = 0;
                while (true) {
                    obj.set(i++);
                }
            }
        });

        Thread con = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    obj.get();
                }
            }
        });

        prod.start();
        con.start();
    }

    public synchronized void set(int i){

        while (flag) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.i = i;
        flag = true;
        System.out.println(Thread.currentThread().getName() +" producer :" + i);
        notify();
    }

    public synchronized void get(){

        while (!flag) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        flag = false;
        System.out.println(Thread.currentThread().getName() +" consumer :" + i);
        notify();
    }
}
