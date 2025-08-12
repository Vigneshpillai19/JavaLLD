package ThreadingPractice;

public class Thread2 implements Runnable{

    @Override
    public void run() {
        for(int i=0; i<50; i++){
            System.out.println("From Thread 2: " + i);
        }
        System.out.println("Thread 2 executed Successfully");
    }
}
