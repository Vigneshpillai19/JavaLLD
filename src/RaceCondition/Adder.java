package RaceCondition;

public class Adder implements Runnable{
    private Counter c;

    public Adder(Counter counter){
        this.c = counter;
    }

    @Override
    public void run() {
        for(int i=0; i<1000; i++){
            this.c.addCount();
        }
    }
}
