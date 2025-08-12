package ExecutorThreading;

import java.util.concurrent.Callable;

public class SimpleThread implements Callable<Integer> {

    private int value;

    public SimpleThread(int val){
        this.value = val;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public Integer call() {
        System.out.println("Number: " + this.value + ", Thread: " + Thread.currentThread().getName());
        return 1;
    }
}
