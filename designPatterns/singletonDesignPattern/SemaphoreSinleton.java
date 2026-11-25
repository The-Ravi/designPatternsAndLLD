package singletonDesignPattern;

import java.util.concurrent.Semaphore;

public class SemaphoreSinleton {
    
    private static SemaphoreSinleton s;
    private static final Semaphore sm = new Semaphore(5);

    private SemaphoreSinleton(){

    }

    public static SemaphoreSinleton getInstance(){

        if(s == null){
            synchronized(SemaphoreSinleton.class){
                if(s == null){
                    s= new SemaphoreSinleton();
                }
            }
        }
        return s;

    }
    public void getCriticalSection(String threadName){
        try {
            sm.acquire();
            Thread.sleep(3000);
            System.out.println(threadName + Thread.currentThread().getName());
        } catch (Exception e) {
           
        }finally{
            sm.release();
        }

    }

    public static void main(String[] args) {

        SemaphoreSinleton instance = SemaphoreSinleton.getInstance();

        for(int i = 0 ; i < 10; i++){
            Thread t = new Thread (new Runnable() {

                @Override
                public void run() {
                    instance.getCriticalSection("semaphorecheck");
                }
                
            });
            t.start();
        }
       

        
    }
}
