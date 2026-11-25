package javaconcepts.Multithreading;

public class ProducerConsumer {
    int value;
    boolean flag = false;

    public static void main(String[] args) {

       ProducerConsumer obj = new ProducerConsumer();
        
       Thread prod = new Thread(new Runnable(){
            public void run(){
                int value = 0;
                while(true){
                    obj.set(value ++);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
       });


       Thread cons = new Thread(new Runnable(){
            public void run(){
                while(true){
                    obj.get();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                    
                        e.printStackTrace();
                    }
                }
                
            }
       });

       prod.start();
       cons.start();

    }

    public synchronized void set(int val){
        while(flag){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.value = val;
        flag = true;
        System.out.println("producer : " + val);
        notify();

    }

    public synchronized void get(){
        while(!flag){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        flag = false;
        System.out.println("consumer : " + value);
        notify();
    }

}
