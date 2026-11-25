package deepConcepts;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

public class Deadlock {
    public String s = "res";
    public String s1 = "res1";

    public final Lock lock1 = new ReentrantLock();
    public final Lock lock2 = new ReentrantLock();


    public void method1(){
        
         // Thread-1 tries to acquire resource1 and then resource2
        synchronized(s){
            System.out.println("Thread :" + Thread.currentThread().getName());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized(s1){
                System.out.println("Thread : "+ Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }

        
    }

    public void method2(){
         // Thread-2 tries to acquire resource2 and then resource1
        synchronized(s1){
            System.out.println("Thread :" + Thread.currentThread().getName());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized(s){
                System.out.println("Thread : "+ Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }

    }

    public void method3(){
        while (true) {
            try{
                if(lock1.tryLock()){
                    try{
                        if(lock2.tryLock()){
                            System.out.println("Thread : "+  Thread.currentThread().getName() +" acquired both locks");
                            break;
                        }  
                    }finally{
                        lock2.unlock();
                    }
                    
                }
            
            }finally{
                lock1.unlock();
            } 
        }    
    }


    public void method4(){
        while (true) {
            try{
                if(lock1.tryLock()){
                    try{
                        if(lock2.tryLock()){
                            System.out.println("Thread : "+  Thread.currentThread().getName() +" acquired both locks");
                            break;
                        }  
                    }finally{
                        lock2.unlock();
                    }
                    
                }
            
            }finally{
                lock1.unlock();
            } 
        }        
    }


    public static void main(String[] args) {
        Deadlock l = new Deadlock();
        Thread t1 = new Thread(new Runnable() {
           @Override
           public void run() {
            l.method1();
               
           } 
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
             l.method2();
                
            } 
         });

         t1.start();
         t2.start();

        


         Thread t3 = new Thread(new Runnable() {
            @Override
            public void run() {
             
                
            }
         });

         Thread t4 = new Thread(new Runnable() {
            @Override
            public void run() {
             
                
            }
         });

         t3.start();
         t4.start();


    }

    //to overcome this we use Deadlocks happen when two threads lock resources in different orders.
    // To prevent deadlocks, ensure all threads always acquire locks in the same order.


    // second way is to use trylock() of locks not synchronized
}


