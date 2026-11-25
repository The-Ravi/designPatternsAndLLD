package sorting;

public class ProducerConsumer {
    
    int i;
    boolean flag = false;

    public static void main(String[] args) {
        ProducerConsumer obj = new ProducerConsumer();
        Thread prod = new Thread(new Runnable() {
            public void run(){
                int i =0;
                while(true){
                    obj.set(i ++);
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });


        Thread cons = new Thread(new Runnable() {
           public void run(){
            while(true){
                obj.get();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
           } 
        }
        });

        prod.start();
        cons.start();
    }

    public synchronized void set(int i){
        while(flag){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.i = i;
        flag = true;
        System.out.println("producer " + i);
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
        System.out.println("consumer "+ i);
        notify();
    }
}

