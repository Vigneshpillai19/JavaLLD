package ThreadingPractice;

public class NumberPrinter implements Runnable{
    private int num;
    public NumberPrinter(int x) {
        this.num = x;
    }

    @Override
    public void run() {
        System.out.println(String.format("The Number: %s, Thread-Name: %s", this.num, Thread.currentThread().getName()));
    }
}
