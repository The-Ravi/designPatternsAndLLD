package sorting;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.*;

public class CompletableFuture {
    public static void main(String[] args) {
        
        // ExecutorService ex = Executors.newFixedThreadPool(1);

        // CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
        //     try {
        //         Thread.sleep(2000);
        //     } catch (InterruptedException e) {
        //         e.printStackTrace();
        //     }
        //    return 123;
        // }, ex);

        // CompletableFuture<Integer> resFurtur = future.thenApply(res ->{
        //     return res *2;
        // });
        
        // System.out.println(resFurtur);
        // ex.shutdown();

        // ExecutorSerivce ex  =  Executors.newFixedThreadPool();
        // CompletableFuture<Integer> f =  CompletableFuture.applyAsync(() -> {
        //     Thread.sleep(2000);
        //     return 123;
        // },ex);

        // CompletableFuture<Integer> res = f.thenApply(res ->{
        //     return res *2;
        // });

        // ex.shutdown();

        // ExecutorService ex = Executors.newFixedThreadPool(1);

        // CompletableFuture<Integer> cf = CompletableFuture.SupplyAsync(()->{
        //     return 123;
        // },ex);

        // CompletabeFuture<Integer> r = CompletableFuture.theApply(res ->{
        //     return res * 2;
        // });

        


    }
}
