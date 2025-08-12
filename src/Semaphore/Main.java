package Semaphore;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        Queue<Shirt> queue = new ConcurrentLinkedDeque<>();

        Semaphore producerSemaphore = new Semaphore(5);
        Semaphore consumerSemaphore = new Semaphore(0);

        List<Producer> producerList = new ArrayList<>();
        List<Consumer> consumerList = new ArrayList<>();

        for(int i=1; i<=5; i++){
            producerList.add(new Producer(queue, producerSemaphore, consumerSemaphore));
            consumerList.add(new Consumer(queue, producerSemaphore, consumerSemaphore));
        }

        Executor executors = Executors.newFixedThreadPool(10);

        for(int i=0; i<5; i++){
            executors.execute(producerList.get(i));
            executors.execute(consumerList.get(i));
        }
    }
}