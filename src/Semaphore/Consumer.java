package Semaphore;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable{
    private Queue<Shirt> queue;
    private Semaphore producerSemaphore;
    private Semaphore consumerSemaphore;

    public Consumer(Queue<Shirt> queue, Semaphore producerSemaphore, Semaphore consumerSemaphore){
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
            if(!this.queue.isEmpty()){
                try {

                    consumerSemaphore.acquire();
                    this.queue.poll();
                    System.out.println("Shirt Removed: " + Thread.currentThread().getName() + ", Queue Size: " + this.queue.size());
                    producerSemaphore.release();

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }else{
                System.out.println("Queue is Empty...");
            }
        }
    }
}
