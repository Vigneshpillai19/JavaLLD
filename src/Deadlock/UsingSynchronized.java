package Deadlock;

public class UsingSynchronized {
    public static void main(String[] args) throws InterruptedException {
        Object lock_1 = new Object();
        Object lock_2 = new Object();


        Thread t1 = new Thread(() -> {
            synchronized (lock_1) {
                try {
                    System.out.println(Thread.currentThread().getName() + ": Acquired Lock1...");
                    Thread.sleep(1000);

                    System.out.println(Thread.currentThread().getName() + ": Attempting to acquire Lock2...");
                    synchronized (lock_2) {
                        System.out.println(Thread.currentThread().getName() + ": Acquired Lock2...");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }


        });

        Thread t2 = new Thread(() -> {
            synchronized (lock_2) {
                try {
                    System.out.println(Thread.currentThread().getName() + ": Acquired Lock2...");
                    Thread.sleep(1000);

                    System.out.println(Thread.currentThread().getName() + ": Attempting to acquire Lock1...");
                    synchronized (lock_1) {
                        System.out.println(Thread.currentThread().getName() + ": Acquired Lock1...");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }


        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Execution Finished Successfully...");
    }
}
