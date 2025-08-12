package ThreadingPractice;

public class Thread1 extends Thread{
    @Override
    public void run(){
        for(int i=0; i<100; i++){
            System.out.println("From Thread 1: " + i);
        }
        System.out.println("Thread 1 executed Successfully");
    }
}
