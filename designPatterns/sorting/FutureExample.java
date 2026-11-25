package sorting;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {
    public static void main(String [] args) throws InterruptedException, ExecutionException{
       ExecutorService ex = Executors.newFixedThreadPool(1);

       Future<Integer> fu = ex.submit(() -> {
        Thread.sleep(500);
        return 123;
        });

        System.out.println(fu.get());
        ex.shutdown();

        ExecutorService ex1 = Executors.newFixedThreadPool(1);

        Future<Integer> f = ex1.submit(() ->{
          return 123;
        });

        System.out.println(f.get());

    }

    
}
