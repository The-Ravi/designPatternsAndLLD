package sorting;

public class ProducerConsumer1 {
    int i;
    boolean flag ;
    public static void main(String[] args){
        ProducerConsumer1 obj = new ProducerConsumer1();
        Thread producer = new Thread(new Runnable() {
           public void run(){
            try {
                int i = 0;
                while(true){
                    obj.set(i ++);
                    Thread.sleep(500);
                }
            } catch (Exception e) {
                
            }
           } 
        });

        Thread consumer  = new Thread(new Runnable() {
           public void run(){
              try {
                while(true){
                    obj.get();
                    Thread.sleep(500);
                }
              } catch (Exception e) {
               
              }
           } 
        });
        
        producer.start();
        consumer.start();
    }

    public synchronized void set(int i){
        try {
            while(flag){
                wait();
            }
        } catch (Exception e) {
           
        }

        this.i = i;
        System.out.println("producer " + i);
        flag = true;
        notify();
    }

    public synchronized void get(){
        try {
            while(!flag){
                wait();
            }
        } catch (Exception e) {
           
        }
        System.out.println("consumer " + i);
        flag = false;
        notify();
    }
}
