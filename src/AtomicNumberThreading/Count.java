package AtomicNumberThreading;

import java.util.concurrent.atomic.AtomicInteger;

public class Count {
    private AtomicInteger count;

    public Count(int num){
        this.count = new AtomicInteger(num);
    }

    public AtomicInteger getCount() {
        return count;
    }

    public void setCount(AtomicInteger count) {
        this.count = count;
    }
}
