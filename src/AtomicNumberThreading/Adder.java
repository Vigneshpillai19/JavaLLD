package AtomicNumberThreading;

public class Adder implements Runnable{
    private Count count;

    public Adder(Count cnt){
        this.count = cnt;
    }

    @Override
    public void run() {
        for(int i=1; i<=1000; i++){
            this.count.getCount().incrementAndGet();
        }
    }

    public Count getCount() {
        return count;
    }

    public void setCount(Count count) {
        this.count = count;
    }
}
