package ExecutorThreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args){
        System.out.println("Hello World!!!");

        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<SimpleThread> list = new ArrayList<>();
        for(int i=1; i<=100; i++){
            SimpleThread st = new SimpleThread(i);
            // executor.execute(st);
            list.add(st);
        }

        try{
            executor.invokeAll(list);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        executor.shutdown();
        System.out.println("Main Thread Finished");
    }
}
