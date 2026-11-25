package sorting;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Callableclass  implements Callable<String>{
    
    public String call() throws Exception{
        return "";
    }

    public static void main(String [] args) throws InterruptedException, ExecutionException{
        ExecutorService ex = Executors.newFixedThreadPool(1);

        Callableclass c = new Callableclass();
        Future<String> future = ex.submit(c);
        future.get().toString();
    }

}
