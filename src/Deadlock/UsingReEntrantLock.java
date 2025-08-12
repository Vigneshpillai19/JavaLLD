package Deadlock;

import java.util.concurrent.locks.ReentrantLock;

public class UsingReEntrantLock {
    public static void main(String[] args) throws InterruptedException {
        ReentrantLock lock_1 = new ReentrantLock();
        ReentrantLock lock_2 = new ReentrantLock();


        Thread t1 = new Thread(() -> {
            try {
                lock_1.lock();
                System.out.println(Thread.currentThread().getName() +  ": Acquired Lock1...");
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName() + ": Waiting to Acquire Lock2");
                lock_2.lock();

                lock_2.unlock();
                lock_1.unlock();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                lock_2.lock();
                System.out.println(Thread.currentThread().getName() +  ": Acquired Lock2...");
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName() + ": Waiting to Acquire Lock1");
                lock_1.lock();

                lock_1.unlock();
                lock_2.unlock();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Execution Finished Successfully...");
    }
}
