package ExecutorThreading;

import java.util.concurrent.Callable;

public class MrpCalculator implements Callable<Integer> {
    private int price;

    public MrpCalculator(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public Integer call() throws Exception {
        return this.price;
    }
}