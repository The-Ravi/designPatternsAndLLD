package sorting;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Threadclass extends Thread{
    
    public void run(){
        System.out.println("");
    }

public static void main(String [] args){
    Threadclass t = new Threadclass();
    t.start();
    Thread th = new Thread(new Threadclass());
    th.start();

    ExecutorService ex = Executors.newFixedThreadPool(1);
    
    CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() ->{
        System.out.println("complete");
        try {
            
        } catch (Exception e) {
            // TODO: handle exception
        }
        return 5;
    },ex);

    future.thenAccept(res -> {
        System.out.println("rak completed in " + res);
    });
}

}
//  class Threadclass implements Runnable{
//     public void run(){

//     }
// }



// ThreadPoolExecutor executorService = new ThreadPool(min, max);

// ThreadPoolExecutor executorSer = new FixedThreacPool(1);
// ThreadPoolExecutor exe = new 

// executorSer.submit(() -> process());


