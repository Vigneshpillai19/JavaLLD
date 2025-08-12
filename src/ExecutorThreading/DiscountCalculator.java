package ExecutorThreading;

import java.util.concurrent.Callable;

public class DiscountCalculator implements Callable<Double> {
    int percent;

    public DiscountCalculator(int percent) {
        this.percent = percent;
    }

    public int getPercent() {
        return percent;
    }

    public void setPercent(int percent) {
        this.percent = percent;
    }

    @Override
    public Double call() throws Exception {
        return (double)this.percent/100;
    }
}
