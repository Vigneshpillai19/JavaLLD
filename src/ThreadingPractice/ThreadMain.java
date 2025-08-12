package ThreadingPractice;

import ThreadingPractice.Thread1;
import ThreadingPractice.Thread2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadMain {
    public static void main(String[] args) throws InterruptedException {
        /*
        Thread1 t1 = new Thread1();
        Thread t2 = new Thread(new Thread2());
        Thread t3 = new Thread(() -> {
            System.out.println("Thread 3 using Lambda executed successfully");
        });
        t1.setDaemon(true);
        t1.start();
        t2.start();
        t3.start();
         */

        /*
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
         */

        final ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i=1; i<=1000; i++) {

            if(i == 50 || i == 110 || i == 900) {
                System.out.println("Debug......");
            }
            if (i%100 == 0) {
                Thread.sleep(3000);
            }
            NumberPrinter printer = new NumberPrinter(i);
            executorService.execute(printer); // Fires and forgets the thread
            // executorService.submit(printer); // Can access the result using get
        }

        executorService.shutdown();
        System.out.println("Main Thread finished Successfully");
    }
}
