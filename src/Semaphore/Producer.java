package Semaphore;

import java.util.Queue;

import java.util.concurrent.*;

public class Producer implements Runnable{

    private Queue<Shirt> queue;
    private Semaphore producerSemaphore;
    private Semaphore consumerSemaphore;

    public Producer(Queue<Shirt> queue, Semaphore producerSemaphore, Semaphore consumerSemaphore){
        this.queue = queue;
        this.producerSemaphore = producerSemaphore;
        this.consumerSemaphore = consumerSemaphore;
    }

    public Queue<Shirt> getQueue() {
        return queue;
    }

    public void setQueue(Queue<Shirt> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while(true){
            if(this.queue.size()<5){
                try {

                    producerSemaphore.acquire();
                    this.queue.add(new Shirt());
                    System.out.println("New Shirt Added: " + Thread.currentThread().getName() + ", Queue Size: " + this.queue.size());
                    consumerSemaphore.release();

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }
}
