package RaceCondition;

public class Subtractor implements Runnable{
    private Counter c;

    public Subtractor(Counter counter){
        this.c = counter;
    }

    @Override
    public void run() {
        for(int i=0; i<1000; i++){
            this.c.subtractCount();
        }
    }
}
