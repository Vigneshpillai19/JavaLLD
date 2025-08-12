package AtomicNumberThreading;

public class Subtractor implements Runnable{
    private Count count;

    public Subtractor(Count cnt){
        this.count = cnt;
    }

    @Override
    public void run() {
        for(int i=1; i<=500; i++){
            this.count.getCount().decrementAndGet();
        }
    }

    public Count getCount() {
        return count;
    }

    public void setCount(Count count) {
        this.count = count;
    }
}
